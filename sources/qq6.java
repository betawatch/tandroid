// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qq6 extends rq6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qq6(c71 c71Var, rq6 rq6Var, String str, byte b) {
        super(c71Var, rq6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, rq6 rq6Var) {
        rq6 rq6Var2 = (rq6) rq6Var.c;
        if (rq6Var2 != null) {
            h(stringBuffer, rq6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) rq6Var.d);
    }

    public final long i() {
        return ((uc9) ((c71) this.b)).f();
    }

    public final boolean j() {
        qq6 qq6Var = (qq6) this.f;
        return (qq6Var != null ? qq6Var.i() : 0L) < i();
    }

    public final qq6 k(String str) {
        while (i() > 0) {
            qq6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        ej6.n("atom type mismatch, not found: ".concat(str));
        return null;
    }

    public final short l() {
        return ((DataInputStream) this.e).readShort();
    }

    public final String m() {
        byte[] bArr = new byte[(int) i()];
        ((DataInputStream) this.e).readFully(bArr);
        String str = new String(bArr, "UTF-8");
        int indexOf = str.indexOf(0);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final void n(int i) {
        int i2 = 0;
        while (i2 < i) {
            int skipBytes = ((DataInputStream) this.e).skipBytes(i - i2);
            if (skipBytes <= 0) {
                throw new EOFException();
            }
            i2 += skipBytes;
        }
    }

    @Override // rq6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((c71) ((rq6) this.c).b).b;
                c71 c71Var = (c71) this.b;
                stringBuffer.append(j - c71Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(c71Var.b);
                stringBuffer.append(",len=");
                uc9 uc9Var = (uc9) c71Var;
                stringBuffer.append(uc9Var.f() + uc9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return zt6.r(new StringBuilder("mp4[pos="), ((c71) this.b).b, "]");
        }
    }
}

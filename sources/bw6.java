// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bw6 extends cw6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw6(e81 e81Var, cw6 cw6Var, String str, byte b) {
        super(e81Var, cw6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, cw6 cw6Var) {
        cw6 cw6Var2 = (cw6) cw6Var.c;
        if (cw6Var2 != null) {
            h(stringBuffer, cw6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) cw6Var.d);
    }

    public final long i() {
        return ((cj9) ((e81) this.b)).f();
    }

    public final boolean j() {
        bw6 bw6Var = (bw6) this.f;
        return (bw6Var != null ? bw6Var.i() : 0L) < i();
    }

    public final bw6 k(String str) {
        while (i() > 0) {
            bw6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        av3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // cw6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((e81) ((cw6) this.c).b).b;
                e81 e81Var = (e81) this.b;
                stringBuffer.append(j - e81Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(e81Var.b);
                stringBuffer.append(",len=");
                cj9 cj9Var = (cj9) e81Var;
                stringBuffer.append(cj9Var.f() + cj9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return cz6.q(new StringBuilder("mp4[pos="), ((e81) this.b).b, "]");
        }
    }
}

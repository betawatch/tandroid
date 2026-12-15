// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qp6 extends rp6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp6(u61 u61Var, rp6 rp6Var, String str, byte b) {
        super(u61Var, rp6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, rp6 rp6Var) {
        rp6 rp6Var2 = (rp6) rp6Var.c;
        if (rp6Var2 != null) {
            h(stringBuffer, rp6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) rp6Var.d);
    }

    public final long i() {
        return ((ob9) ((u61) this.b)).e();
    }

    public final boolean j() {
        qp6 qp6Var = (qp6) this.f;
        return (qp6Var != null ? qp6Var.i() : 0L) < i();
    }

    public final qp6 k(String str) {
        while (i() > 0) {
            qp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        vu3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // rp6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((u61) ((rp6) this.c).b).b;
                u61 u61Var = (u61) this.b;
                stringBuffer.append(j - u61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u61Var.b);
                stringBuffer.append(",len=");
                ob9 ob9Var = (ob9) u61Var;
                stringBuffer.append(ob9Var.e() + ob9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return d37.p(new StringBuilder("mp4[pos="), ((u61) this.b).b, "]");
        }
    }
}

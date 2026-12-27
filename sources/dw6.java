// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dw6 extends ew6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dw6(f81 f81Var, ew6 ew6Var, String str, byte b) {
        super(f81Var, ew6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, ew6 ew6Var) {
        ew6 ew6Var2 = (ew6) ew6Var.c;
        if (ew6Var2 != null) {
            h(stringBuffer, ew6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) ew6Var.d);
    }

    public final long i() {
        return ((ck9) ((f81) this.b)).f();
    }

    public final boolean j() {
        dw6 dw6Var = (dw6) this.f;
        return (dw6Var != null ? dw6Var.i() : 0L) < i();
    }

    public final dw6 k(String str) {
        while (i() > 0) {
            dw6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        po6.o("atom type mismatch, not found: ".concat(str));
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

    @Override // ew6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((f81) ((ew6) this.c).b).b;
                f81 f81Var = (f81) this.b;
                stringBuffer.append(j - f81Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(f81Var.b);
                stringBuffer.append(",len=");
                ck9 ck9Var = (ck9) f81Var;
                stringBuffer.append(ck9Var.f() + ck9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return qz6.q(new StringBuilder("mp4[pos="), ((f81) this.b).b, "]");
        }
    }
}

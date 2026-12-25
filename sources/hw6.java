// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hw6 extends iw6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw6(j81 j81Var, iw6 iw6Var, String str, byte b) {
        super(j81Var, iw6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, iw6 iw6Var) {
        iw6 iw6Var2 = (iw6) iw6Var.c;
        if (iw6Var2 != null) {
            h(stringBuffer, iw6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) iw6Var.d);
    }

    public final long i() {
        return ((hj9) ((j81) this.b)).f();
    }

    public final boolean j() {
        hw6 hw6Var = (hw6) this.f;
        return (hw6Var != null ? hw6Var.i() : 0L) < i();
    }

    public final hw6 k(String str) {
        while (i() > 0) {
            hw6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        fv3.e("atom type mismatch, not found: ".concat(str));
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

    @Override // iw6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((j81) ((iw6) this.c).b).b;
                j81 j81Var = (j81) this.b;
                stringBuffer.append(j - j81Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(j81Var.b);
                stringBuffer.append(",len=");
                hj9 hj9Var = (hj9) j81Var;
                stringBuffer.append(hj9Var.f() + hj9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return jz6.q(new StringBuilder("mp4[pos="), ((j81) this.b).b, "]");
        }
    }
}

// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gl6 extends hl6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl6(j51 j51Var, hl6 hl6Var, String str, byte b) {
        super(j51Var, hl6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, hl6 hl6Var) {
        hl6 hl6Var2 = (hl6) hl6Var.c;
        if (hl6Var2 != null) {
            h(stringBuffer, hl6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) hl6Var.d);
    }

    public final long i() {
        return ((a69) ((j51) this.b)).e();
    }

    public final boolean j() {
        gl6 gl6Var = (gl6) this.f;
        return (gl6Var != null ? gl6Var.i() : 0L) < i();
    }

    public final gl6 k(String str) {
        while (i() > 0) {
            gl6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        js3.e("atom type mismatch, not found: ".concat(str));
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

    @Override // hl6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((j51) ((hl6) this.c).b).b;
                j51 j51Var = (j51) this.b;
                stringBuffer.append(j - j51Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(j51Var.b);
                stringBuffer.append(",len=");
                a69 a69Var = (a69) j51Var;
                stringBuffer.append(a69Var.e() + a69Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return uv6.q(new StringBuilder("mp4[pos="), ((j51) this.b).b, "]");
        }
    }
}

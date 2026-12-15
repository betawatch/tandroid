// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tp6 extends up6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tp6(u61 u61Var, up6 up6Var, String str, byte b) {
        super(u61Var, up6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, up6 up6Var) {
        up6 up6Var2 = (up6) up6Var.c;
        if (up6Var2 != null) {
            h(stringBuffer, up6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) up6Var.d);
    }

    public final long i() {
        return ((rb9) ((u61) this.b)).e();
    }

    public final boolean j() {
        tp6 tp6Var = (tp6) this.f;
        return (tp6Var != null ? tp6Var.i() : 0L) < i();
    }

    public final tp6 k(String str) {
        while (i() > 0) {
            tp6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        wu3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // up6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((u61) ((up6) this.c).b).b;
                u61 u61Var = (u61) this.b;
                stringBuffer.append(j - u61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u61Var.b);
                stringBuffer.append(",len=");
                rb9 rb9Var = (rb9) u61Var;
                stringBuffer.append(rb9Var.e() + rb9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return g37.p(new StringBuilder("mp4[pos="), ((u61) this.b).b, "]");
        }
    }
}

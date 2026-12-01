// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class em6 extends fm6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em6(u51 u51Var, fm6 fm6Var, String str, byte b) {
        super(u51Var, fm6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, fm6 fm6Var) {
        fm6 fm6Var2 = (fm6) fm6Var.c;
        if (fm6Var2 != null) {
            h(stringBuffer, fm6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) fm6Var.d);
    }

    public final long i() {
        return ((c79) ((u51) this.b)).e();
    }

    public final boolean j() {
        em6 em6Var = (em6) this.f;
        return (em6Var != null ? em6Var.i() : 0L) < i();
    }

    public final em6 k(String str) {
        while (i() > 0) {
            em6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        et3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // fm6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((u51) ((fm6) this.c).b).b;
                u51 u51Var = (u51) this.b;
                stringBuffer.append(j - u51Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(u51Var.b);
                stringBuffer.append(",len=");
                c79 c79Var = (c79) u51Var;
                stringBuffer.append(c79Var.e() + c79Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return sw6.q(new StringBuilder("mp4[pos="), ((u51) this.b).b, "]");
        }
    }
}

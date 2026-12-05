// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class in6 extends jn6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ in6(h61 h61Var, jn6 jn6Var, String str, byte b) {
        super(h61Var, jn6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, jn6 jn6Var) {
        jn6 jn6Var2 = (jn6) jn6Var.c;
        if (jn6Var2 != null) {
            h(stringBuffer, jn6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) jn6Var.d);
    }

    public final long i() {
        return ((f99) ((h61) this.b)).e();
    }

    public final boolean j() {
        in6 in6Var = (in6) this.f;
        return (in6Var != null ? in6Var.i() : 0L) < i();
    }

    public final in6 k(String str) {
        while (i() > 0) {
            in6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        zt3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // jn6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((h61) ((jn6) this.c).b).b;
                h61 h61Var = (h61) this.b;
                stringBuffer.append(j - h61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(h61Var.b);
                stringBuffer.append(",len=");
                f99 f99Var = (f99) h61Var;
                stringBuffer.append(f99Var.e() + f99Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return wx6.q(new StringBuilder("mp4[pos="), ((h61) this.b).b, "]");
        }
    }
}

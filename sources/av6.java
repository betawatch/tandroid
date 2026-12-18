// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class av6 extends bv6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av6(l71 l71Var, bv6 bv6Var, String str, byte b) {
        super(l71Var, bv6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, bv6 bv6Var) {
        bv6 bv6Var2 = (bv6) bv6Var.c;
        if (bv6Var2 != null) {
            h(stringBuffer, bv6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) bv6Var.d);
    }

    public final long i() {
        return ((ni9) ((l71) this.b)).e();
    }

    public final boolean j() {
        av6 av6Var = (av6) this.f;
        return (av6Var != null ? av6Var.i() : 0L) < i();
    }

    public final av6 k(String str) {
        while (i() > 0) {
            av6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        nn6.o("atom type mismatch, not found: ".concat(str));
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

    @Override // bv6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((l71) ((bv6) this.c).b).b;
                l71 l71Var = (l71) this.b;
                stringBuffer.append(j - l71Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(l71Var.b);
                stringBuffer.append(",len=");
                ni9 ni9Var = (ni9) l71Var;
                stringBuffer.append(ni9Var.e() + ni9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ny6.p(new StringBuilder("mp4[pos="), ((l71) this.b).b, "]");
        }
    }
}

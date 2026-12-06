// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class on6 extends pn6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on6(m61 m61Var, pn6 pn6Var, String str, byte b) {
        super(m61Var, pn6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, pn6 pn6Var) {
        pn6 pn6Var2 = (pn6) pn6Var.c;
        if (pn6Var2 != null) {
            h(stringBuffer, pn6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) pn6Var.d);
    }

    public final long i() {
        return ((o99) ((m61) this.b)).e();
    }

    public final boolean j() {
        on6 on6Var = (on6) this.f;
        return (on6Var != null ? on6Var.i() : 0L) < i();
    }

    public final on6 k(String str) {
        while (i() > 0) {
            on6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        du3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // pn6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((m61) ((pn6) this.c).b).b;
                m61 m61Var = (m61) this.b;
                stringBuffer.append(j - m61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(m61Var.b);
                stringBuffer.append(",len=");
                o99 o99Var = (o99) m61Var;
                stringBuffer.append(o99Var.e() + o99Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return ez6.p(new StringBuilder("mp4[pos="), ((m61) this.b).b, "]");
        }
    }
}

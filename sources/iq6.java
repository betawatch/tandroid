// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class iq6 extends jq6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq6(r61 r61Var, jq6 jq6Var, String str, byte b) {
        super(r61Var, jq6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, jq6 jq6Var) {
        jq6 jq6Var2 = (jq6) jq6Var.c;
        if (jq6Var2 != null) {
            h(stringBuffer, jq6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) jq6Var.d);
    }

    public final long i() {
        return ((nd9) ((r61) this.b)).f();
    }

    public final boolean j() {
        iq6 iq6Var = (iq6) this.f;
        return (iq6Var != null ? iq6Var.i() : 0L) < i();
    }

    public final iq6 k(String str) {
        while (i() > 0) {
            iq6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        vi6.l("atom type mismatch, not found: ".concat(str));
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

    @Override // jq6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((r61) ((jq6) this.c).b).b;
                r61 r61Var = (r61) this.b;
                stringBuffer.append(j - r61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(r61Var.b);
                stringBuffer.append(",len=");
                nd9 nd9Var = (nd9) r61Var;
                stringBuffer.append(nd9Var.f() + nd9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return j47.p(new StringBuilder("mp4[pos="), ((r61) this.b).b, "]");
        }
    }
}

// default package

import java.io.DataInputStream;
import java.io.EOFException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uo6 extends vo6 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uo6(r61 r61Var, vo6 vo6Var, String str, byte b) {
        super(r61Var, vo6Var, str);
        this.g = b;
    }

    public static void h(StringBuffer stringBuffer, vo6 vo6Var) {
        vo6 vo6Var2 = (vo6) vo6Var.c;
        if (vo6Var2 != null) {
            h(stringBuffer, vo6Var2);
            stringBuffer.append("/");
        }
        stringBuffer.append((String) vo6Var.d);
    }

    public final long i() {
        return ((ta9) ((r61) this.b)).e();
    }

    public final boolean j() {
        uo6 uo6Var = (uo6) this.f;
        return (uo6Var != null ? uo6Var.i() : 0L) < i();
    }

    public final uo6 k(String str) {
        while (i() > 0) {
            uo6 c = c();
            if (((String) c.d).matches(str)) {
                return c;
            }
        }
        hu3.d("atom type mismatch, not found: ".concat(str));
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

    @Override // vo6
    public final String toString() {
        switch (this.g) {
            case 0:
                StringBuffer stringBuffer = new StringBuffer();
                h(stringBuffer, this);
                stringBuffer.append("[off=");
                long j = ((r61) ((vo6) this.c).b).b;
                r61 r61Var = (r61) this.b;
                stringBuffer.append(j - r61Var.b);
                stringBuffer.append(",pos=");
                stringBuffer.append(r61Var.b);
                stringBuffer.append(",len=");
                ta9 ta9Var = (ta9) r61Var;
                stringBuffer.append(ta9Var.e() + ta9Var.b);
                stringBuffer.append("]");
                return stringBuffer.toString();
            default:
                return j07.p(new StringBuilder("mp4[pos="), ((r61) this.b).b, "]");
        }
    }
}

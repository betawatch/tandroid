// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final hea b;
    public volatile byte c = 0;

    public uz3(hea heaVar, int i) {
        this.b = heaVar;
        this.a = i;
    }

    public final int a(int i) {
        dk7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final dk7 b() {
        ThreadLocal threadLocal = d;
        dk7 dk7Var = (dk7) threadLocal.get();
        if (dk7Var == null) {
            dk7Var = new dk7();
            threadLocal.set(dk7Var);
        }
        ek7 ek7Var = (ek7) this.b.a;
        int a = ek7Var.a(6);
        if (a != 0) {
            int i = a + ek7Var.a;
            int i2 = ek7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ek7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ek7Var.b;
            dk7Var.b = byteBuffer;
            if (byteBuffer != null) {
                dk7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                dk7Var.c = i4;
                dk7Var.d = dk7Var.b.getShort(i4);
                return dk7Var;
            }
            dk7Var.a = 0;
            dk7Var.c = 0;
            dk7Var.d = 0;
        }
        return dk7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        dk7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        dk7 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i2 = a2 + b2.a;
            i = b2.b.getInt(b2.b.getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}

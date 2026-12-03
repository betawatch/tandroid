// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final gea b;
    public volatile byte c = 0;

    public tz3(gea geaVar, int i) {
        this.b = geaVar;
        this.a = i;
    }

    public final int a(int i) {
        ck7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final ck7 b() {
        ThreadLocal threadLocal = d;
        ck7 ck7Var = (ck7) threadLocal.get();
        if (ck7Var == null) {
            ck7Var = new ck7();
            threadLocal.set(ck7Var);
        }
        dk7 dk7Var = (dk7) this.b.a;
        int a = dk7Var.a(6);
        if (a != 0) {
            int i = a + dk7Var.a;
            int i2 = dk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = dk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = dk7Var.b;
            ck7Var.b = byteBuffer;
            if (byteBuffer != null) {
                ck7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ck7Var.c = i4;
                ck7Var.d = ck7Var.b.getShort(i4);
                return ck7Var;
            }
            ck7Var.a = 0;
            ck7Var.c = 0;
            ck7Var.d = 0;
        }
        return ck7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ck7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        ck7 b2 = b();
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

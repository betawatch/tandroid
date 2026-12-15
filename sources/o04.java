// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final f9d b;
    public volatile byte c = 0;

    public o04(f9d f9dVar, int i) {
        this.b = f9dVar;
        this.a = i;
    }

    public final int a(int i) {
        km7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final km7 b() {
        ThreadLocal threadLocal = d;
        km7 km7Var = (km7) threadLocal.get();
        if (km7Var == null) {
            km7Var = new km7();
            threadLocal.set(km7Var);
        }
        lm7 lm7Var = (lm7) this.b.a;
        int a = lm7Var.a(6);
        if (a != 0) {
            int i = a + lm7Var.a;
            int i2 = lm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = lm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = lm7Var.b;
            km7Var.b = byteBuffer;
            if (byteBuffer != null) {
                km7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                km7Var.c = i4;
                km7Var.d = km7Var.b.getShort(i4);
                return km7Var;
            }
            km7Var.a = 0;
            km7Var.c = 0;
            km7Var.d = 0;
        }
        return km7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        km7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        km7 b2 = b();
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

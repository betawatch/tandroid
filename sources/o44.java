// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final t5f b;
    public volatile byte c = 0;

    public o44(t5f t5fVar, int i) {
        this.b = t5fVar;
        this.a = i;
    }

    public final int a(int i) {
        pt7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final pt7 b() {
        ThreadLocal threadLocal = d;
        pt7 pt7Var = (pt7) threadLocal.get();
        if (pt7Var == null) {
            pt7Var = new pt7();
            threadLocal.set(pt7Var);
        }
        qt7 qt7Var = (qt7) this.b.b;
        int a = qt7Var.a(6);
        if (a != 0) {
            int i = a + qt7Var.a;
            int i2 = qt7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = qt7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = qt7Var.b;
            pt7Var.b = byteBuffer;
            if (byteBuffer != null) {
                pt7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                pt7Var.c = i4;
                pt7Var.d = pt7Var.b.getShort(i4);
                return pt7Var;
            }
            pt7Var.a = 0;
            pt7Var.c = 0;
            pt7Var.d = 0;
        }
        return pt7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        pt7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        pt7 b2 = b();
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

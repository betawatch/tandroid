// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final o9d b;
    public volatile byte c = 0;

    public q04(o9d o9dVar, int i) {
        this.b = o9dVar;
        this.a = i;
    }

    public final int a(int i) {
        nm7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final nm7 b() {
        ThreadLocal threadLocal = d;
        nm7 nm7Var = (nm7) threadLocal.get();
        if (nm7Var == null) {
            nm7Var = new nm7();
            threadLocal.set(nm7Var);
        }
        om7 om7Var = (om7) this.b.a;
        int a = om7Var.a(6);
        if (a != 0) {
            int i = a + om7Var.a;
            int i2 = om7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = om7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = om7Var.b;
            nm7Var.b = byteBuffer;
            if (byteBuffer != null) {
                nm7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nm7Var.c = i4;
                nm7Var.d = nm7Var.b.getShort(i4);
                return nm7Var;
            }
            nm7Var.a = 0;
            nm7Var.c = 0;
            nm7Var.d = 0;
        }
        return nm7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        nm7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        nm7 b2 = b();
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

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final t7d b;
    public volatile byte c = 0;

    public c04(t7d t7dVar, int i) {
        this.b = t7dVar;
        this.a = i;
    }

    public final int a(int i) {
        am7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final am7 b() {
        ThreadLocal threadLocal = d;
        am7 am7Var = (am7) threadLocal.get();
        if (am7Var == null) {
            am7Var = new am7();
            threadLocal.set(am7Var);
        }
        bm7 bm7Var = (bm7) this.b.a;
        int a = bm7Var.a(6);
        if (a != 0) {
            int i = a + bm7Var.a;
            int i2 = bm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = bm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = bm7Var.b;
            am7Var.b = byteBuffer;
            if (byteBuffer != null) {
                am7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                am7Var.c = i4;
                am7Var.d = am7Var.b.getShort(i4);
                return am7Var;
            }
            am7Var.a = 0;
            am7Var.c = 0;
            am7Var.d = 0;
        }
        return am7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        am7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        am7 b2 = b();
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

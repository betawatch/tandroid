// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final e4f b;
    public volatile byte c = 0;

    public n44(e4f e4fVar, int i) {
        this.b = e4fVar;
        this.a = i;
    }

    public final int a(int i) {
        bt7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final bt7 b() {
        ThreadLocal threadLocal = d;
        bt7 bt7Var = (bt7) threadLocal.get();
        if (bt7Var == null) {
            bt7Var = new bt7();
            threadLocal.set(bt7Var);
        }
        ct7 ct7Var = (ct7) this.b.b;
        int a = ct7Var.a(6);
        if (a != 0) {
            int i = a + ct7Var.a;
            int i2 = ct7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ct7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ct7Var.b;
            bt7Var.b = byteBuffer;
            if (byteBuffer != null) {
                bt7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                bt7Var.c = i4;
                bt7Var.d = bt7Var.b.getShort(i4);
                return bt7Var;
            }
            bt7Var.a = 0;
            bt7Var.c = 0;
            bt7Var.d = 0;
        }
        return bt7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        bt7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        bt7 b2 = b();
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

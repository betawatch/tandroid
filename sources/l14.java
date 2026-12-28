// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l14 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final fha b;
    public volatile byte c = 0;

    public l14(fha fhaVar, int i) {
        this.b = fhaVar;
        this.a = i;
    }

    public final int a(int i) {
        mm7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final mm7 b() {
        ThreadLocal threadLocal = d;
        mm7 mm7Var = (mm7) threadLocal.get();
        if (mm7Var == null) {
            mm7Var = new mm7();
            threadLocal.set(mm7Var);
        }
        nm7 nm7Var = (nm7) this.b.b;
        int a = nm7Var.a(6);
        if (a != 0) {
            int i = a + nm7Var.a;
            int i2 = nm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = nm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = nm7Var.b;
            mm7Var.b = byteBuffer;
            if (byteBuffer != null) {
                mm7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                mm7Var.c = i4;
                mm7Var.d = mm7Var.b.getShort(i4);
                return mm7Var;
            }
            mm7Var.a = 0;
            mm7Var.c = 0;
            mm7Var.d = 0;
        }
        return mm7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        mm7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        mm7 b2 = b();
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

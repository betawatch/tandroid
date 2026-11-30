// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class by3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final nca b;
    public volatile byte c = 0;

    public by3(nca ncaVar, int i) {
        this.b = ncaVar;
        this.a = i;
    }

    public final int a(int i) {
        ii7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final ii7 b() {
        ThreadLocal threadLocal = d;
        ii7 ii7Var = (ii7) threadLocal.get();
        if (ii7Var == null) {
            ii7Var = new ii7();
            threadLocal.set(ii7Var);
        }
        ji7 ji7Var = (ji7) this.b.a;
        int a = ji7Var.a(6);
        if (a != 0) {
            int i = a + ji7Var.a;
            int i2 = ji7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ji7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ji7Var.b;
            ii7Var.b = byteBuffer;
            if (byteBuffer != null) {
                ii7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ii7Var.c = i4;
                ii7Var.d = ii7Var.b.getShort(i4);
                return ii7Var;
            }
            ii7Var.a = 0;
            ii7Var.c = 0;
            ii7Var.d = 0;
        }
        return ii7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ii7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        ii7 b2 = b();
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

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final qqa b;
    public volatile byte c = 0;

    public r44(qqa qqaVar, int i) {
        this.b = qqaVar;
        this.a = i;
    }

    public final int a(int i) {
        ft7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final ft7 b() {
        ThreadLocal threadLocal = d;
        ft7 ft7Var = (ft7) threadLocal.get();
        if (ft7Var == null) {
            ft7Var = new ft7();
            threadLocal.set(ft7Var);
        }
        gt7 gt7Var = (gt7) this.b.b;
        int a = gt7Var.a(6);
        if (a != 0) {
            int i = a + gt7Var.a;
            int i2 = gt7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = gt7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = gt7Var.b;
            ft7Var.b = byteBuffer;
            if (byteBuffer != null) {
                ft7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ft7Var.c = i4;
                ft7Var.d = ft7Var.b.getShort(i4);
                return ft7Var;
            }
            ft7Var.a = 0;
            ft7Var.c = 0;
            ft7Var.d = 0;
        }
        return ft7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ft7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        ft7 b2 = b();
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

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m14 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final zia b;
    public volatile byte c = 0;

    public m14(zia ziaVar, int i) {
        this.b = ziaVar;
        this.a = i;
    }

    public final int a(int i) {
        rn7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final rn7 b() {
        ThreadLocal threadLocal = d;
        rn7 rn7Var = (rn7) threadLocal.get();
        if (rn7Var == null) {
            rn7Var = new rn7();
            threadLocal.set(rn7Var);
        }
        sn7 sn7Var = (sn7) this.b.b;
        int a = sn7Var.a(6);
        if (a != 0) {
            int i = a + sn7Var.a;
            int i2 = sn7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = sn7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = sn7Var.b;
            rn7Var.b = byteBuffer;
            if (byteBuffer != null) {
                rn7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                rn7Var.c = i4;
                rn7Var.d = rn7Var.b.getShort(i4);
                return rn7Var;
            }
            rn7Var.a = 0;
            rn7Var.c = 0;
            rn7Var.d = 0;
        }
        return rn7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        rn7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        rn7 b2 = b();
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

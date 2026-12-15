// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final q9d b;
    public volatile byte c = 0;

    public r04(q9d q9dVar, int i) {
        this.b = q9dVar;
        this.a = i;
    }

    public final int a(int i) {
        om7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final om7 b() {
        ThreadLocal threadLocal = d;
        om7 om7Var = (om7) threadLocal.get();
        if (om7Var == null) {
            om7Var = new om7();
            threadLocal.set(om7Var);
        }
        pm7 pm7Var = (pm7) this.b.a;
        int a = pm7Var.a(6);
        if (a != 0) {
            int i = a + pm7Var.a;
            int i2 = pm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = pm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = pm7Var.b;
            om7Var.b = byteBuffer;
            if (byteBuffer != null) {
                om7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                om7Var.c = i4;
                om7Var.d = om7Var.b.getShort(i4);
                return om7Var;
            }
            om7Var.a = 0;
            om7Var.c = 0;
            om7Var.d = 0;
        }
        return om7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        om7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        om7 b2 = b();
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

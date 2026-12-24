// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final xcd b;
    public volatile byte c = 0;

    public r04(xcd xcdVar, int i) {
        this.b = xcdVar;
        this.a = i;
    }

    public final int a(int i) {
        sn7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final sn7 b() {
        ThreadLocal threadLocal = d;
        sn7 sn7Var = (sn7) threadLocal.get();
        if (sn7Var == null) {
            sn7Var = new sn7();
            threadLocal.set(sn7Var);
        }
        tn7 tn7Var = (tn7) this.b.a;
        int a = tn7Var.a(6);
        if (a != 0) {
            int i = a + tn7Var.a;
            int i2 = tn7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = tn7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = tn7Var.b;
            sn7Var.b = byteBuffer;
            if (byteBuffer != null) {
                sn7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                sn7Var.c = i4;
                sn7Var.d = sn7Var.b.getShort(i4);
                return sn7Var;
            }
            sn7Var.a = 0;
            sn7Var.c = 0;
            sn7Var.d = 0;
        }
        return sn7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sn7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        sn7 b2 = b();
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

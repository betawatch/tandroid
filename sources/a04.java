// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final k7d b;
    public volatile byte c = 0;

    public a04(k7d k7dVar, int i) {
        this.b = k7dVar;
        this.a = i;
    }

    public final int a(int i) {
        nl7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final nl7 b() {
        ThreadLocal threadLocal = d;
        nl7 nl7Var = (nl7) threadLocal.get();
        if (nl7Var == null) {
            nl7Var = new nl7();
            threadLocal.set(nl7Var);
        }
        ol7 ol7Var = (ol7) this.b.a;
        int a = ol7Var.a(6);
        if (a != 0) {
            int i = a + ol7Var.a;
            int i2 = ol7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ol7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ol7Var.b;
            nl7Var.b = byteBuffer;
            if (byteBuffer != null) {
                nl7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                nl7Var.c = i4;
                nl7Var.d = nl7Var.b.getShort(i4);
                return nl7Var;
            }
            nl7Var.a = 0;
            nl7Var.c = 0;
            nl7Var.d = 0;
        }
        return nl7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        nl7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        nl7 b2 = b();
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

// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t44 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final qra b;
    public volatile byte c = 0;

    public t44(qra qraVar, int i) {
        this.b = qraVar;
        this.a = i;
    }

    public final int a(int i) {
        tt7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final tt7 b() {
        ThreadLocal threadLocal = d;
        tt7 tt7Var = (tt7) threadLocal.get();
        if (tt7Var == null) {
            tt7Var = new tt7();
            threadLocal.set(tt7Var);
        }
        ut7 ut7Var = (ut7) this.b.b;
        int a = ut7Var.a(6);
        if (a != 0) {
            int i = a + ut7Var.a;
            int i2 = ut7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = ut7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = ut7Var.b;
            tt7Var.b = byteBuffer;
            if (byteBuffer != null) {
                tt7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                tt7Var.c = i4;
                tt7Var.d = tt7Var.b.getShort(i4);
                return tt7Var;
            }
            tt7Var.a = 0;
            tt7Var.c = 0;
            tt7Var.d = 0;
        }
        return tt7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        tt7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        tt7 b2 = b();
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

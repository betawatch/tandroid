// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iy3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final m7g b;
    public volatile byte c = 0;

    public iy3(m7g m7gVar, int i) {
        this.b = m7gVar;
        this.a = i;
    }

    public final int a(int i) {
        wg7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final wg7 b() {
        ThreadLocal threadLocal = d;
        wg7 wg7Var = (wg7) threadLocal.get();
        if (wg7Var == null) {
            wg7Var = new wg7();
            threadLocal.set(wg7Var);
        }
        xg7 xg7Var = (xg7) this.b.b;
        int a = xg7Var.a(6);
        if (a != 0) {
            int i = a + xg7Var.a;
            int i2 = xg7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = xg7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = xg7Var.b;
            wg7Var.b = byteBuffer;
            if (byteBuffer != null) {
                wg7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                wg7Var.c = i4;
                wg7Var.d = wg7Var.b.getShort(i4);
                return wg7Var;
            }
            wg7Var.a = 0;
            wg7Var.c = 0;
            wg7Var.d = 0;
        }
        return wg7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        wg7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        wg7 b2 = b();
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

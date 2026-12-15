// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r04 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final s9d b;
    public volatile byte c = 0;

    public r04(s9d s9dVar, int i) {
        this.b = s9dVar;
        this.a = i;
    }

    public final int a(int i) {
        qm7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final qm7 b() {
        ThreadLocal threadLocal = d;
        qm7 qm7Var = (qm7) threadLocal.get();
        if (qm7Var == null) {
            qm7Var = new qm7();
            threadLocal.set(qm7Var);
        }
        rm7 rm7Var = (rm7) this.b.a;
        int a = rm7Var.a(6);
        if (a != 0) {
            int i = a + rm7Var.a;
            int i2 = rm7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = rm7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = rm7Var.b;
            qm7Var.b = byteBuffer;
            if (byteBuffer != null) {
                qm7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                qm7Var.c = i4;
                qm7Var.d = qm7Var.b.getShort(i4);
                return qm7Var;
            }
            qm7Var.a = 0;
            qm7Var.c = 0;
            qm7Var.d = 0;
        }
        return qm7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        qm7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        qm7 b2 = b();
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

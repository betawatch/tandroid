// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uz3 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final ofa b;
    public volatile byte c = 0;

    public uz3(ofa ofaVar, int i) {
        this.b = ofaVar;
        this.a = i;
    }

    public final int a(int i) {
        ok7 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final ok7 b() {
        ThreadLocal threadLocal = d;
        ok7 ok7Var = (ok7) threadLocal.get();
        if (ok7Var == null) {
            ok7Var = new ok7();
            threadLocal.set(ok7Var);
        }
        pk7 pk7Var = (pk7) this.b.a;
        int a = pk7Var.a(6);
        if (a != 0) {
            int i = a + pk7Var.a;
            int i2 = pk7Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = pk7Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = pk7Var.b;
            ok7Var.b = byteBuffer;
            if (byteBuffer != null) {
                ok7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ok7Var.c = i4;
                ok7Var.d = ok7Var.b.getShort(i4);
                return ok7Var;
            }
            ok7Var.a = 0;
            ok7Var.c = 0;
            ok7Var.d = 0;
        }
        return ok7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ok7 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        ok7 b2 = b();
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

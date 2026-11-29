// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s32 {
    public final int a;
    public final long b;

    public s32(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static s32 a(Object obj) {
        if (obj instanceof ow2) {
            return new s32(2, ((ow2) obj).a);
        }
        if (obj instanceof TLRPC.User) {
            return new s32(1, ((TLRPC.User) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s32.class != obj.getClass()) {
            return false;
        }
        s32 s32Var = (s32) obj;
        return this.b == s32Var.b && this.a == s32Var.a;
    }

    public final int hashCode() {
        return Objects.hash(um8.b(this.a), Long.valueOf(this.b));
    }
}

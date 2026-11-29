// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ce2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public ce2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, be2 be2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (db5.u5 || be2Var.f.size() % 2 != 1) {
                return;
            }
            be2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ce2.class == obj.getClass()) {
            ce2 ce2Var = (ce2) obj;
            if (this.b == ce2Var.b && s67.B1(this.a.peer) == s67.B1(ce2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

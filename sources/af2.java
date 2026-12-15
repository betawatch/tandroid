// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class af2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public af2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, ze2 ze2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (uf5.q5 || ze2Var.f.size() % 2 != 1) {
                return;
            }
            ze2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && af2.class == obj.getClass()) {
            af2 af2Var = (af2) obj;
            if (this.b == af2Var.b && ab7.C1(this.a.peer) == ab7.C1(af2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class me2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public me2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, le2 le2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (nd5.q5 || le2Var.f.size() % 2 != 1) {
                return;
            }
            le2Var.D();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && me2.class == obj.getClass()) {
            me2 me2Var = (me2) obj;
            if (this.b == me2Var.b && e97.C1(this.a.peer) == e97.C1(me2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

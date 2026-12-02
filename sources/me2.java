// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
            if (ed5.q5 || le2Var.f.size() % 2 != 1) {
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
            if (this.b == me2Var.b && t87.B1(this.a.peer) == t87.B1(me2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

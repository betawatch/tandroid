// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
            if (vf5.q5 || ze2Var.f.size() % 2 != 1) {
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
            if (this.b == af2Var.b && bb7.C1(this.a.peer) == bb7.C1(af2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

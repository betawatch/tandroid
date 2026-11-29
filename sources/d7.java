// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d7 extends zk2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(h34 h34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = h34Var;
        this.f = hm.L(7.0f);
    }

    @Override // zk2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return brb.v0(brb.Bf, (wqb) obj);
            case 2:
                return brb.v0(brb.Bf, ((h34) obj).H.a2);
            case 3:
                return brb.v0(brb.Q5, ((uy9) obj).e);
            default:
                return brb.v0(brb.Bf, ((x2a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(wqb wqbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = wqbVar;
        this.f = hm.L(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(x2a x2aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = x2aVar;
        this.f = hm.L(7.0f);
    }
}

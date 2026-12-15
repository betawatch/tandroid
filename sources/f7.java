// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f7 extends cm2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(d54 d54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = d54Var;
        this.f = bm.M(7.0f);
    }

    @Override // cm2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.s0;
            case 1:
                return gyb.u0(gyb.vf, (cyb) obj);
            case 2:
                return gyb.u0(gyb.vf, ((d54) obj).H.a2);
            case 3:
                return ((l15) obj).q;
            case 4:
                return gyb.u0(gyb.K5, ((c5a) obj).e);
            default:
                return gyb.u0(gyb.vf, ((f9a) obj).G.a1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(l15 l15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = l15Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(cyb cybVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = cybVar;
        this.f = bm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(f9a f9aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = f9aVar;
        this.f = bm.M(7.0f);
    }
}

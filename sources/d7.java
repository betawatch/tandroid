// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d7 extends hl2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(f44 f44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = f44Var;
        this.f = ol.M(7.0f);
    }

    @Override // hl2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return wtb.v0(wtb.Bf, (rtb) obj);
            case 2:
                return wtb.v0(wtb.Bf, ((f44) obj).H.a2);
            case 3:
                return wtb.v0(wtb.Q5, ((m1a) obj).e);
            default:
                return wtb.v0(wtb.Bf, ((o5a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(rtb rtbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = rtbVar;
        this.f = ol.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(o5a o5aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = o5aVar;
        this.f = ol.M(7.0f);
    }
}

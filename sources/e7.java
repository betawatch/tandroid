// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e7 extends hl2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(g44 g44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = g44Var;
        this.f = pl.M(7.0f);
    }

    @Override // hl2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((s7) obj).c.b.s0;
            case 1:
                return lvb.v0(lvb.Bf, (hvb) obj);
            case 2:
                return lvb.v0(lvb.Bf, ((g44) obj).H.a2);
            case 3:
                return lvb.v0(lvb.Q5, ((t2a) obj).e);
            default:
                return lvb.v0(lvb.Bf, ((x6a) obj).G.a1);
        }
    }

    public /* synthetic */ e7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(hvb hvbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = hvbVar;
        this.f = pl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(x6a x6aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = x6aVar;
        this.f = pl.M(7.0f);
    }
}

// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                return eyb.u0(eyb.vf, (ayb) obj);
            case 2:
                return eyb.u0(eyb.vf, ((d54) obj).H.a2);
            case 3:
                return ((j15) obj).q;
            case 4:
                return eyb.u0(eyb.K5, ((a5a) obj).e);
            default:
                return eyb.u0(eyb.vf, ((d9a) obj).G.a1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(j15 j15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = j15Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(ayb aybVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = aybVar;
        this.f = bm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(d9a d9aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = d9aVar;
        this.f = bm.M(7.0f);
    }
}

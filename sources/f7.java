// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f7 extends cm2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(b54 b54Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = b54Var;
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
                return p0c.u0(p0c.vf, (k0c) obj);
            case 2:
                return p0c.u0(p0c.vf, ((b54) obj).H.a2);
            case 3:
                return ((s15) obj).q;
            case 4:
                return p0c.u0(p0c.K5, ((y6a) obj).e);
            default:
                return p0c.u0(p0c.vf, ((aba) obj).G.a1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(s15 s15Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = s15Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(k0c k0cVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = k0cVar;
        this.f = bm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(aba abaVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = abaVar;
        this.f = bm.M(7.0f);
    }
}

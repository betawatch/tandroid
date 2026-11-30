// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d7 extends ak2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(l24 l24Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = l24Var;
        this.f = gl.M(7.0f);
    }

    @Override // ak2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return pqb.v0(pqb.Bf, (kqb) obj);
            case 2:
                return pqb.v0(pqb.Bf, ((l24) obj).H.a2);
            case 3:
                return pqb.v0(pqb.Q5, ((my9) obj).e);
            default:
                return pqb.v0(pqb.Bf, ((p2a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(kqb kqbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = kqbVar;
        this.f = gl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(p2a p2aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = p2aVar;
        this.f = gl.M(7.0f);
    }
}

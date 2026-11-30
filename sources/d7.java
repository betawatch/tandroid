// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d7 extends bk2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(o24 o24Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = o24Var;
        this.f = hl.M(7.0f);
    }

    @Override // bk2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return xrb.v0(xrb.Bf, (trb) obj);
            case 2:
                return xrb.v0(xrb.Bf, ((o24) obj).H.a2);
            case 3:
                return xrb.v0(xrb.Q5, ((tz9) obj).e);
            default:
                return xrb.v0(xrb.Bf, ((w3a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(trb trbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = trbVar;
        this.f = hl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(w3a w3aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = w3aVar;
        this.f = hl.M(7.0f);
    }
}

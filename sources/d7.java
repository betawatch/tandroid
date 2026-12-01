// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d7 extends uk2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(k34 k34Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = k34Var;
        this.f = gl.M(7.0f);
    }

    @Override // uk2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((r7) obj).c.b.s0;
            case 1:
                return etb.v0(etb.Bf, (atb) obj);
            case 2:
                return etb.v0(etb.Bf, ((k34) obj).H.a2);
            case 3:
                return etb.v0(etb.Q5, ((x0a) obj).e);
            default:
                return etb.v0(etb.Bf, ((z4a) obj).G.a1);
        }
    }

    public /* synthetic */ d7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(atb atbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = atbVar;
        this.f = gl.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(z4a z4aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = z4aVar;
        this.f = gl.M(7.0f);
    }
}

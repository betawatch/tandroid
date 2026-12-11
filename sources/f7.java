// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f7 extends ql2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(m44 m44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = m44Var;
        this.f = am.M(7.0f);
    }

    @Override // ql2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.s0;
            case 1:
                return jwb.w0(jwb.Bf, (ewb) obj);
            case 2:
                return jwb.w0(jwb.Bf, ((m44) obj).H.a2);
            case 3:
                return ((q05) obj).q;
            case 4:
                return jwb.w0(jwb.Q5, ((r3a) obj).e);
            default:
                return jwb.w0(jwb.Bf, ((v7a) obj).G.a1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(q05 q05Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = q05Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(ewb ewbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = ewbVar;
        this.f = am.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(v7a v7aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = v7aVar;
        this.f = am.M(7.0f);
    }
}

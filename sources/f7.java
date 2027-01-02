// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f7 extends dj2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(yz3 yz3Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = yz3Var;
        this.f = pm.M(7.0f);
    }

    @Override // dj2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return eve.u0(eve.vf, (ave) obj);
            case 2:
                return eve.u0(eve.vf, ((yz3) obj).K.d2);
            case 3:
                return ((cy4) obj).q;
            case 4:
                return eve.u0(eve.K5, ((tv9) obj).e);
            default:
                return eve.u0(eve.vf, ((wz9) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(cy4 cy4Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = cy4Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(ave aveVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = aveVar;
        this.f = pm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(wz9 wz9Var) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = wz9Var;
        this.f = pm.M(7.0f);
    }
}

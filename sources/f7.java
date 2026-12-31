// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f7 extends zj2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(o14 o14Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = o14Var;
        this.f = pm.M(7.0f);
    }

    @Override // zj2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.v0;
            case 1:
                return ave.u0(ave.vf, (wue) obj);
            case 2:
                return ave.u0(ave.vf, ((o14) obj).K.d2);
            case 3:
                return ((xz4) obj).q;
            case 4:
                return ave.u0(ave.K5, ((d0a) obj).e);
            default:
                return ave.u0(ave.vf, ((h4a) obj).J.d1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(xz4 xz4Var) {
        super(1.5f);
        this.h = (byte) 3;
        this.i = xz4Var;
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(wue wueVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = wueVar;
        this.f = pm.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(h4a h4aVar) {
        super(1.25f);
        this.h = (byte) 5;
        this.i = h4aVar;
        this.f = pm.M(7.0f);
    }
}

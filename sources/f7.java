// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f7 extends ml2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(k44 k44Var) {
        super(1.25f);
        this.h = (byte) 2;
        this.i = k44Var;
        this.f = ul.M(7.0f);
    }

    @Override // ml2
    public final int a() {
        byte b = this.h;
        Object obj = this.i;
        switch (b) {
            case 0:
                return ((t7) obj).c.b.s0;
            case 1:
                return svb.w0(svb.Bf, (nvb) obj);
            case 2:
                return svb.w0(svb.Bf, ((k44) obj).H.a2);
            case 3:
                return svb.w0(svb.Q5, ((e3a) obj).e);
            default:
                return svb.w0(svb.Bf, ((i7a) obj).G.a1);
        }
    }

    public /* synthetic */ f7(FrameLayout frameLayout, byte b) {
        this.h = b;
        this.i = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(nvb nvbVar) {
        super(1.25f);
        this.h = (byte) 1;
        this.i = nvbVar;
        this.f = ul.M(7.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(i7a i7aVar) {
        super(1.25f);
        this.h = (byte) 4;
        this.i = i7aVar;
        this.f = ul.M(7.0f);
    }
}

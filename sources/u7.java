// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u7 extends np4 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override // y6a
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return axa.a(((v7) viewGroup).getSpeed()) + "x  " + ki6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                z6a z6aVar = ((a7a) viewGroup).y;
                if (z6aVar != null) {
                    return z6aVar.getContentDescription();
                }
                return null;
        }
    }

    @Override // np4
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int g0 = ((a7a) this.f).y.g0();
                if (g0 > 0) {
                    return 1.0f / g0;
                }
                return 0.05f;
        }
    }

    @Override // np4
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override // np4
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override // np4
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((v7) viewGroup).getSpeed();
            case 1:
                od2 od2Var = (od2) viewGroup;
                dd2 dd2Var = od2Var.J4;
                if (od2Var.W5.V3()) {
                    f = dd2Var.b;
                    i = dd2Var.f;
                    i2 = x6a.E;
                } else {
                    if (!xa7.e5(od2Var.W5.k)) {
                        if (od2Var.W5.t4()) {
                            return od2Var.W5.b0;
                        }
                        return 0.0f;
                    }
                    if (od2Var.I4) {
                        d7a d7aVar = od2Var.K4;
                        return d7aVar.a / d7aVar.g;
                    }
                    f = dd2Var.b;
                    i = dd2Var.f;
                    i2 = x6a.E;
                }
                return f / (i - i2);
            default:
                return ((a7a) viewGroup).getProgress();
        }
    }

    @Override // np4
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((v7) viewGroup).e(true, f);
                break;
            case 1:
                od2 od2Var = (od2) viewGroup;
                d7a d7aVar = od2Var.K4;
                dd2 dd2Var = od2Var.J4;
                if (od2Var.W5.V3()) {
                    dd2Var.g(f);
                } else if (xa7.e5(od2Var.W5.k)) {
                    if (od2Var.I4) {
                        d7aVar.g(false, f);
                    } else {
                        dd2Var.g(f);
                    }
                } else if (od2Var.W5.t4()) {
                    if (od2Var.I4) {
                        if (d7aVar != null) {
                            d7aVar.g(false, f);
                        }
                    } else if (dd2Var != null) {
                        dd2Var.g(f);
                    }
                    od2Var.W5.b0 = f;
                }
                od2Var.g(f);
                od2Var.invalidate();
                break;
            default:
                a7a a7aVar = (a7a) viewGroup;
                a7aVar.x = true;
                a7aVar.setProgress(f);
                a7aVar.f(true, f);
                a7aVar.x = false;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(a7a a7aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = a7aVar;
    }
}

// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gm extends ImageReceiver {
    public final /* synthetic */ byte K1;
    public final /* synthetic */ Object L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm(Object obj, byte b) {
        super(null);
        this.K1 = b;
        this.L1 = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                pm pmVar = (pm) obj;
                pmVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (pmVar.m && C()) {
                    pmVar.m = false;
                    am.f3(new c1(pmVar, (byte) 15));
                }
                return h0;
            case 1:
                boolean h02 = super.h0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new g0(this, (byte) 20));
                duration.start();
                return h02;
            case 2:
            case 3:
            default:
                return super.h0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    zr8.t(((oi6) ((uc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), r63.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                zd8 zd8Var = (zd8) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = zd8Var.I0) != null) {
                    runnable.run();
                    zd8Var.I0 = null;
                }
                return h03;
            case 6:
                boolean h04 = super.h0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).u1();
                return h04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, xm
    public final void invalidate() {
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                ((pm) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((ba2) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.invalidate();
                k1d k1dVar = ((j1d) obj).d0;
                int i = k1d.J1;
                k1dVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void s0(int[] iArr) {
        dp8 dp8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                td2 td2Var = (td2) this.L1;
                int[] iArr2 = td2Var.S0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = am.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                zd2 zd2Var = td2Var.w2;
                if (zd2Var != null && (dp8Var = zd2Var.m) != null) {
                    dp8Var.b.s0(iArr2);
                    break;
                }
                break;
            default:
                super.s0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}

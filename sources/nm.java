// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nm extends ImageReceiver {
    public final /* synthetic */ byte K1;
    public final /* synthetic */ Object L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm(Object obj, byte b) {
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
                wm wmVar = (wm) obj;
                wmVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (wmVar.m && C()) {
                    wmVar.m = false;
                    hm.c3(new c1(wmVar, (byte) 15));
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
                    um8.t(((se6) ((mc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), r53.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                x88 x88Var = (x88) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = x88Var.Y0) != null) {
                    runnable.run();
                    x88Var.Y0 = null;
                }
                return h03;
            case 6:
                boolean h04 = super.h0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).u1();
                return h04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, en
    public final void invalidate() {
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                ((wm) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((j92) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.invalidate();
                cwc cwcVar = ((bwc) obj).d0;
                int i = cwc.J1;
                cwcVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void s0(int[] iArr) {
        yj8 yj8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                bd2 bd2Var = (bd2) this.L1;
                int[] iArr2 = bd2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int L = hm.L(6.0f);
                iArr2[3] = L;
                iArr2[2] = L;
                hd2 hd2Var = bd2Var.x2;
                if (hd2Var != null && (yj8Var = hd2Var.m) != null) {
                    yj8Var.b.s0(iArr2);
                    break;
                }
                break;
            default:
                super.s0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}

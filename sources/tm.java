// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tm extends ImageReceiver {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm(Object obj, byte b) {
        super(null);
        this.Q1 = b;
        this.R1 = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                cn cnVar = (cn) obj;
                cnVar.j();
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (cnVar.m && B()) {
                    cnVar.m = false;
                    nm.h3(new b1(cnVar, (byte) 17));
                }
                return f0;
            case 1:
                boolean f02 = super.f0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 21));
                duration.start();
                return f02;
            case 2:
            default:
                return super.f0(drawable, str, i, z, i2);
            case 3:
                if (drawable != null && i != 1) {
                    vs8.u(((pj6) ((od0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), h63.k, 250L);
                }
                return super.f0(drawable, str, i, z, i2);
            case 4:
                bf8 bf8Var = (bf8) obj;
                boolean f03 = super.f0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = bf8Var.M0) != null) {
                    runnable.run();
                    bf8Var.M0 = null;
                }
                return f03;
            case 5:
                boolean f04 = super.f0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                return f04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, kn
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((cn) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((v92) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 6:
                super.invalidate();
                hqf hqfVar = ((gqf) obj).d0;
                int i = hqf.M1;
                hqfVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}

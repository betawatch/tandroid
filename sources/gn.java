// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gn extends ImageReceiver {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn(Object obj, byte b) {
        super(null);
        this.Q1 = b;
        this.R1 = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                pn pnVar = (pn) obj;
                pnVar.j();
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (pnVar.m && B()) {
                    pnVar.m = false;
                    an.h3(new b1(pnVar, (byte) 17));
                }
                return g0;
            case 1:
                boolean g02 = super.g0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 21));
                duration.start();
                return g02;
            case 2:
            default:
                return super.g0(drawable, str, i, z, i2);
            case 3:
                if (drawable != null && i != 1) {
                    g19.u(((wp6) ((ee0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), d93.k, 250L);
                }
                return super.g0(drawable, str, i, z, i2);
            case 4:
                fn8 fn8Var = (fn8) obj;
                boolean g03 = super.g0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = fn8Var.M0) != null) {
                    runnable.run();
                    fn8Var.M0 = null;
                }
                return g03;
            case 5:
                boolean g04 = super.g0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                return g04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, xn
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((pn) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((xb2) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 6:
                super.invalidate();
                uze uzeVar = ((tze) obj).d0;
                int i = uze.M1;
                uzeVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}

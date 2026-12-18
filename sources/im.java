// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class im extends ImageReceiver {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im(Object obj, byte b) {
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
                rm rmVar = (rm) obj;
                rmVar.j();
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (rmVar.m && B()) {
                    rmVar.m = false;
                    cm.f3(new b1(rmVar, (byte) 15));
                }
                return g0;
            case 1:
                boolean g02 = super.g0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 20));
                duration.start();
                return g02;
            case 2:
            case 3:
            default:
                return super.g0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    wz8.u(((uo6) ((gd0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), i83.k, 250L);
                }
                return super.g0(drawable, str, i, z, i2);
            case 5:
                xl8 xl8Var = (xl8) obj;
                boolean g03 = super.g0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = xl8Var.M0) != null) {
                    runnable.run();
                    xl8Var.M0 = null;
                }
                return g03;
            case 6:
                boolean g04 = super.g0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).u1();
                return g04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, zm
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((rm) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((eb2) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.invalidate();
                zdd zddVar = ((ydd) obj).d0;
                int i = zdd.M1;
                zddVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void r0(int[] iArr) {
        ax8 ax8Var;
        switch (this.Q1) {
            case 3:
                super.r0(iArr);
                bf2 bf2Var = (bf2) this.R1;
                int[] iArr2 = bf2Var.W0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = cm.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                hf2 hf2Var = bf2Var.A2;
                if (hf2Var != null && (ax8Var = hf2Var.m) != null) {
                    ax8Var.b.r0(iArr2);
                    break;
                }
                break;
            default:
                super.r0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}

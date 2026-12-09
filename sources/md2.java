// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class md2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ md2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        gp4 gp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd2 vd2Var = (vd2) obj;
                vd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                vd2Var.dc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                nm8 nm8Var = photoViewer.W8;
                if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
                    gp4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        gp4 gp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd2 vd2Var = (vd2) obj;
                knc kncVar = vd2Var.dc;
                kncVar.n = new oo6(this);
                kncVar.c(false);
                vd2Var.dc.b(!z);
                vd2Var.dc.d(true);
                vd2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                nm8 nm8Var = photoViewer.W8;
                if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
                    knc kncVar2 = gp4Var.I;
                    kncVar2.c(false);
                    kncVar2.b(z2);
                    kncVar2.d(true);
                    ep4 ep4Var = gp4Var.q;
                    if (ep4Var != null) {
                        ep4Var.invalidate();
                    }
                    yo4 yo4Var = gp4Var.o;
                    if (yo4Var != null) {
                        yo4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        gp4 gp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd2 vd2Var = (vd2) obj;
                vd2Var.dc.e(Math.abs(j));
                if (z) {
                    vd2Var.S5.b0 = f;
                    vd2Var.U3();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.e(Math.abs(j));
                if (z) {
                    photoViewer.q3.h(false, f);
                    photoViewer.r3.invalidate();
                }
                nm8 nm8Var = photoViewer.W8;
                if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
                    gp4Var.I.e(0L);
                    if (z) {
                        gp4Var.L = f;
                        ep4 ep4Var = gp4Var.q;
                        if (ep4Var != null) {
                            ep4Var.invalidate();
                        }
                        yo4 yo4Var = gp4Var.o;
                        if (yo4Var != null) {
                            yo4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}

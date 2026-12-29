// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gd2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        pq4 pq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd2 pd2Var = (pd2) obj;
                pd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                pd2Var.Bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                po8 po8Var = photoViewer.d9;
                if (po8Var != null && (pq4Var = po8Var.e) != null) {
                    pq4Var.J.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        pq4 pq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd2 pd2Var = (pd2) obj;
                fef fefVar = pd2Var.Bc;
                fefVar.n = new oag(this);
                fefVar.c(false);
                pd2Var.Bc.b(!z);
                pd2Var.Bc.d(true);
                pd2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                po8 po8Var = photoViewer.d9;
                if (po8Var != null && (pq4Var = po8Var.e) != null) {
                    fef fefVar2 = pq4Var.J;
                    fefVar2.c(false);
                    fefVar2.b(z2);
                    fefVar2.d(true);
                    zc zcVar = pq4Var.r;
                    if (zcVar != null) {
                        zcVar.invalidate();
                    }
                    hq4 hq4Var = pq4Var.p;
                    if (hq4Var != null) {
                        hq4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        pq4 pq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pd2 pd2Var = (pd2) obj;
                pd2Var.Bc.e(Math.abs(j));
                if (z) {
                    pd2Var.W5.b0 = f;
                    pd2Var.s4();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.e(Math.abs(j));
                if (z) {
                    photoViewer.t3.h(false, f);
                    photoViewer.u3.invalidate();
                }
                po8 po8Var = photoViewer.d9;
                if (po8Var != null && (pq4Var = po8Var.e) != null) {
                    pq4Var.J.e(0L);
                    if (z) {
                        pq4Var.M = f;
                        zc zcVar = pq4Var.r;
                        if (zcVar != null) {
                            zcVar.invalidate();
                        }
                        hq4 hq4Var = pq4Var.p;
                        if (hq4Var != null) {
                            hq4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}

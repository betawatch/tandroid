// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mf2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        lu4 lu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vf2 vf2Var = (vf2) obj;
                vf2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                vf2Var.nc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                hu8 hu8Var = photoViewer.Z8;
                if (hu8Var != null && (lu4Var = hu8Var.e) != null) {
                    lu4Var.J.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        lu4 lu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vf2 vf2Var = (vf2) obj;
                jie jieVar = vf2Var.nc;
                jieVar.n = new vv6(this);
                jieVar.c(false);
                vf2Var.nc.b(!z);
                vf2Var.nc.d(true);
                vf2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                hu8 hu8Var = photoViewer.Z8;
                if (hu8Var != null && (lu4Var = hu8Var.e) != null) {
                    jie jieVar2 = lu4Var.J;
                    jieVar2.c(false);
                    jieVar2.b(z2);
                    jieVar2.d(true);
                    dd ddVar = lu4Var.r;
                    if (ddVar != null) {
                        ddVar.invalidate();
                    }
                    du4 du4Var = lu4Var.p;
                    if (du4Var != null) {
                        du4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        lu4 lu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vf2 vf2Var = (vf2) obj;
                vf2Var.nc.e(Math.abs(j));
                if (z) {
                    vf2Var.W5.b0 = f;
                    vf2Var.o4();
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
                hu8 hu8Var = photoViewer.Z8;
                if (hu8Var != null && (lu4Var = hu8Var.e) != null) {
                    lu4Var.J.e(0L);
                    if (z) {
                        lu4Var.M = f;
                        dd ddVar = lu4Var.r;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                        du4 du4Var = lu4Var.p;
                        if (du4Var != null) {
                            du4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}

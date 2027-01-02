// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eb2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        jm4 jm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) obj;
                nb2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                nb2Var.Bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                bh8 bh8Var = photoViewer.d9;
                if (bh8Var != null && (jm4Var = bh8Var.e) != null) {
                    jm4Var.J.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        jm4 jm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) obj;
                imf imfVar = nb2Var.Bc;
                imfVar.n = new yhg(this, (byte) 20);
                imfVar.c(false);
                nb2Var.Bc.b(!z);
                nb2Var.Bc.d(true);
                nb2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                bh8 bh8Var = photoViewer.d9;
                if (bh8Var != null && (jm4Var = bh8Var.e) != null) {
                    imf imfVar2 = jm4Var.J;
                    imfVar2.c(false);
                    imfVar2.b(z2);
                    imfVar2.d(true);
                    bd bdVar = jm4Var.r;
                    if (bdVar != null) {
                        bdVar.invalidate();
                    }
                    bm4 bm4Var = jm4Var.p;
                    if (bm4Var != null) {
                        bm4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        jm4 jm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) obj;
                nb2Var.Bc.e(Math.abs(j));
                if (z) {
                    nb2Var.W5.b0 = f;
                    nb2Var.s4();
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
                bh8 bh8Var = photoViewer.d9;
                if (bh8Var != null && (jm4Var = bh8Var.e) != null) {
                    jm4Var.J.e(0L);
                    if (z) {
                        jm4Var.M = f;
                        bd bdVar = jm4Var.r;
                        if (bdVar != null) {
                            bdVar.invalidate();
                        }
                        bm4 bm4Var = jm4Var.p;
                        if (bm4Var != null) {
                            bm4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}

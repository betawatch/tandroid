// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cd2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        qo4 qo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                ld2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ld2Var.ec.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                sj8 sj8Var = photoViewer.V8;
                if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
                    qo4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        qo4 qo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                tkc tkcVar = ld2Var.ec;
                tkcVar.n = new sfd(this);
                tkcVar.c(false);
                ld2Var.ec.b(!z);
                ld2Var.ec.d(true);
                ld2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                sj8 sj8Var = photoViewer.V8;
                if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
                    tkc tkcVar2 = qo4Var.I;
                    tkcVar2.c(false);
                    tkcVar2.b(z2);
                    tkcVar2.d(true);
                    oo4 oo4Var = qo4Var.q;
                    if (oo4Var != null) {
                        oo4Var.invalidate();
                    }
                    io4 io4Var = qo4Var.o;
                    if (io4Var != null) {
                        io4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        qo4 qo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                ld2Var.ec.e(Math.abs(j));
                if (z) {
                    ld2Var.T5.b0 = f;
                    ld2Var.X3();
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
                sj8 sj8Var = photoViewer.V8;
                if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
                    qo4Var.I.e(0L);
                    if (z) {
                        qo4Var.L = f;
                        oo4 oo4Var = qo4Var.q;
                        if (oo4Var != null) {
                            oo4Var.invalidate();
                        }
                        io4 io4Var = qo4Var.o;
                        if (io4Var != null) {
                            io4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}

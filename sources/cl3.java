// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cl3 implements as5 {
    public final /* synthetic */ rl3 a;

    public cl3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override // as5
    public final void I(float f) {
        u31 u31Var = this.a.k4;
        if (u31Var != null) {
            ((l31) u31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        hvb hvbVar;
        hvb hvbVar2;
        rl3 rl3Var = this.a;
        u31 u31Var = rl3Var.k4;
        if (u31Var != null) {
            u31Var.b();
            rl3Var.k4 = null;
        }
        Activity parentActivity = rl3Var.getParentActivity();
        hvbVar = ((e) rl3Var).resourceProvider;
        l31 l31Var = new l31(parentActivity, hvbVar);
        k31 k31Var = new k31(l31Var, parentActivity);
        l31Var.b = k31Var;
        k31Var.setWillNotDraw(false);
        l31Var.addView(k31Var, j0f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        bf0 bf0Var = new bf0(parentActivity);
        l31Var.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        k31Var.addView(bf0Var, j0f.e(28, 28, 17));
        vn vnVar = new vn(parentActivity, false, false, false);
        l31Var.d = vnVar;
        vnVar.setTypeface(Typeface.SANS_SERIF);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        l31Var.addView(vnVar, j0f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        l31Var.setTextColor(l31Var.getThemedColor(lvb.yj));
        l31Var.setBackground(l31Var.getThemedColor(lvb.wj));
        if (z) {
            bf0Var.setImageBitmap(rl3Var.h4.r);
        } else {
            bf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = rl3Var.getParentActivity();
        hvbVar2 = ((e) rl3Var).resourceProvider;
        s31 s31Var = new s31(hvbVar2, parentActivity2, true);
        s31Var.e(ag6.M0(2131743156, null));
        s31Var.b = new bf3(this, (byte) 8);
        l31Var.setButton(s31Var);
        l31Var.getButton().setVisibility(8);
        vnVar.c(ag6.M0(z2 ? 2131742291 : 2131742293, null), true, true);
        u31 b = c41.b0(rl3Var).b(l31Var, -1);
        rl3Var.k4 = b;
        b.s = false;
        b.i(false);
        u31 u31Var2 = rl3Var.k4;
        u31Var2.t = true;
        u31Var2.j();
    }

    @Override // as5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        pl.e3(new Runnable() { // from class: bl3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                cl3 cl3Var = cl3.this;
                rl3 rl3Var = cl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    rl3Var.i4 = photoSize2.location;
                    rl3Var.j4 = photoSize.location;
                } else {
                    if (rl3Var.i4 == null) {
                        return;
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d;
                        tL_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    rl3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new wj1(cl3Var, str, z, (byte) 2));
                }
                aVar = ((e) rl3Var).actionBar;
                aVar.w().requestLayout();
            }
        });
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        rl3 rl3Var = this.a;
        u31 u31Var = rl3Var.k4;
        if (u31Var == null) {
            return null;
        }
        l31 l31Var = (l31) u31Var.e;
        pj8 pj8Var = new pj8();
        int[] iArr = new int[2];
        bf0 bf0Var = l31Var.c;
        bf0 bf0Var2 = l31Var.c;
        bf0Var.getLocationInWindow(iArr);
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = rl3Var.fragmentView;
        ImageReceiver imageReceiver = bf0Var2.getImageReceiver();
        pj8Var.a = imageReceiver;
        pj8Var.e = imageReceiver.p();
        pj8Var.i = 0;
        pj8Var.h = pj8Var.a.X0;
        pj8Var.k = bf0Var2.getScaleX();
        return pj8Var;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // as5
    public final boolean x() {
        return true;
    }

    @Override // as5
    public final void U() {
    }
}

// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cl3 implements rr5 {
    public final /* synthetic */ rl3 a;

    public cl3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override // rr5
    public final void J(float f) {
        t31 t31Var = this.a.k4;
        if (t31Var != null) {
            ((k31) t31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // rr5
    public final void P(boolean z, boolean z2) {
        rtb rtbVar;
        rtb rtbVar2;
        rl3 rl3Var = this.a;
        t31 t31Var = rl3Var.k4;
        if (t31Var != null) {
            t31Var.b();
            rl3Var.k4 = null;
        }
        Activity parentActivity = rl3Var.getParentActivity();
        rtbVar = ((e) rl3Var).resourceProvider;
        k31 k31Var = new k31(parentActivity, rtbVar);
        j31 j31Var = new j31(k31Var, parentActivity);
        k31Var.b = j31Var;
        j31Var.setWillNotDraw(false);
        k31Var.addView(j31Var, sye.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        af0 af0Var = new af0(parentActivity);
        k31Var.c = af0Var;
        af0Var.setRoundRadius(ol.M(14.0f));
        j31Var.addView(af0Var, sye.e(28, 28, 17));
        un unVar = new un(parentActivity, false, false, false);
        k31Var.d = unVar;
        unVar.setTypeface(Typeface.SANS_SERIF);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        k31Var.addView(unVar, sye.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        k31Var.setTextColor(k31Var.getThemedColor(wtb.yj));
        k31Var.setBackground(k31Var.getThemedColor(wtb.wj));
        if (z) {
            af0Var.setImageBitmap(rl3Var.h4.r);
        } else {
            af0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = rl3Var.getParentActivity();
        rtbVar2 = ((e) rl3Var).resourceProvider;
        r31 r31Var = new r31(rtbVar2, parentActivity2, true);
        r31Var.e(of6.M0(2131743201, null));
        r31Var.b = new bf3(this, (byte) 8);
        k31Var.setButton(r31Var);
        k31Var.getButton().setVisibility(8);
        unVar.c(of6.M0(z2 ? 2131742336 : 2131742338, null), true, true);
        t31 b = b41.b0(rl3Var).b(k31Var, -1);
        rl3Var.k4 = b;
        b.s = false;
        b.i(false);
        t31 t31Var2 = rl3Var.k4;
        t31Var2.t = true;
        t31Var2.j();
    }

    @Override // rr5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        ol.d3(new Runnable() { // from class: bl3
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

    @Override // rr5
    public final boolean d() {
        return true;
    }

    @Override // rr5
    public final hi8 getCloseIntoObject() {
        rl3 rl3Var = this.a;
        t31 t31Var = rl3Var.k4;
        if (t31Var == null) {
            return null;
        }
        k31 k31Var = (k31) t31Var.e;
        hi8 hi8Var = new hi8();
        int[] iArr = new int[2];
        af0 af0Var = k31Var.c;
        af0 af0Var2 = k31Var.c;
        af0Var.getLocationInWindow(iArr);
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = rl3Var.fragmentView;
        ImageReceiver imageReceiver = af0Var2.getImageReceiver();
        hi8Var.a = imageReceiver;
        hi8Var.e = imageReceiver.p();
        hi8Var.i = 0;
        hi8Var.h = hi8Var.a.X0;
        hi8Var.k = af0Var2.getScaleX();
        return hi8Var;
    }

    @Override // rr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // rr5
    public final boolean x() {
        return true;
    }

    @Override // rr5
    public final void U() {
    }
}

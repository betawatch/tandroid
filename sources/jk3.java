// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jk3 implements yq5 {
    public final /* synthetic */ yk3 a;

    public jk3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override // yq5
    public final void H(float f) {
        h31 h31Var = this.a.k4;
        if (h31Var != null) {
            ((y21) h31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // yq5
    public final void O(boolean z, boolean z2) {
        ysb ysbVar;
        ysb ysbVar2;
        yk3 yk3Var = this.a;
        h31 h31Var = yk3Var.k4;
        if (h31Var != null) {
            h31Var.b();
            yk3Var.k4 = null;
        }
        Activity parentActivity = yk3Var.getParentActivity();
        ysbVar = ((e) yk3Var).resourceProvider;
        y21 y21Var = new y21(parentActivity, ysbVar);
        x21 x21Var = new x21(y21Var, parentActivity);
        y21Var.b = x21Var;
        x21Var.setWillNotDraw(false);
        y21Var.addView(x21Var, uxe.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        ne0 ne0Var = new ne0(parentActivity);
        y21Var.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        x21Var.addView(ne0Var, uxe.e(28, 28, 17));
        hn hnVar = new hn(parentActivity, false, false, false);
        y21Var.d = hnVar;
        hnVar.setTypeface(Typeface.SANS_SERIF);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        y21Var.addView(hnVar, uxe.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        y21Var.setTextColor(y21Var.getThemedColor(ctb.yj));
        y21Var.setBackground(y21Var.getThemedColor(ctb.wj));
        if (z) {
            ne0Var.setImageBitmap(yk3Var.h4.r);
        } else {
            ne0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = yk3Var.getParentActivity();
        ysbVar2 = ((e) yk3Var).resourceProvider;
        f31 f31Var = new f31(ysbVar2, parentActivity2, true);
        f31Var.e(ve6.M0(2131743207, null));
        f31Var.b = new ie3(this, (byte) 8);
        y21Var.setButton(f31Var);
        y21Var.getButton().setVisibility(8);
        hnVar.c(ve6.M0(z2 ? 2131742342 : 2131742344, null), true, true);
        h31 b = p31.b0(yk3Var).b(y21Var, -1);
        yk3Var.k4 = b;
        b.s = false;
        b.i(false);
        h31 h31Var2 = yk3Var.k4;
        h31Var2.t = true;
        h31Var2.j();
    }

    @Override // yq5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        gl.d3(new Runnable() { // from class: ik3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                jk3 jk3Var = jk3.this;
                yk3 yk3Var = jk3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    yk3Var.i4 = photoSize2.location;
                    yk3Var.j4 = photoSize.location;
                } else {
                    if (yk3Var.i4 == null) {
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
                    yk3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new jj1(jk3Var, str, z, (byte) 2));
                }
                aVar = ((e) yk3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override // yq5
    public final boolean d() {
        return true;
    }

    @Override // yq5
    public final rh8 getCloseIntoObject() {
        yk3 yk3Var = this.a;
        h31 h31Var = yk3Var.k4;
        if (h31Var == null) {
            return null;
        }
        y21 y21Var = (y21) h31Var.e;
        rh8 rh8Var = new rh8();
        int[] iArr = new int[2];
        ne0 ne0Var = y21Var.c;
        ne0 ne0Var2 = y21Var.c;
        ne0Var.getLocationInWindow(iArr);
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = yk3Var.fragmentView;
        ImageReceiver imageReceiver = ne0Var2.getImageReceiver();
        rh8Var.a = imageReceiver;
        rh8Var.e = imageReceiver.p();
        rh8Var.i = 0;
        rh8Var.h = rh8Var.a.X0;
        rh8Var.k = ne0Var2.getScaleX();
        return rh8Var;
    }

    @Override // yq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // yq5
    public final boolean x() {
        return true;
    }

    @Override // yq5
    public final void T() {
    }
}

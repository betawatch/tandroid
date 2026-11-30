// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oj3 implements xo5 {
    public final /* synthetic */ dk3 a;

    public oj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // xo5
    public final void G(float f) {
        w21 w21Var = this.a.k4;
        if (w21Var != null) {
            ((n21) w21Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        kqb kqbVar;
        kqb kqbVar2;
        dk3 dk3Var = this.a;
        w21 w21Var = dk3Var.k4;
        if (w21Var != null) {
            w21Var.b();
            dk3Var.k4 = null;
        }
        Activity parentActivity = dk3Var.getParentActivity();
        kqbVar = ((e) dk3Var).resourceProvider;
        n21 n21Var = new n21(parentActivity, kqbVar);
        m21 m21Var = new m21(n21Var, parentActivity);
        n21Var.b = m21Var;
        m21Var.setWillNotDraw(false);
        n21Var.addView(m21Var, que.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        de0 de0Var = new de0(parentActivity);
        n21Var.c = de0Var;
        de0Var.setRoundRadius(gl.M(14.0f));
        m21Var.addView(de0Var, que.e(28, 28, 17));
        hn hnVar = new hn(parentActivity, false, false, false);
        n21Var.d = hnVar;
        hnVar.setTypeface(Typeface.SANS_SERIF);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        n21Var.addView(hnVar, que.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        n21Var.setTextColor(n21Var.getThemedColor(pqb.yj));
        n21Var.setBackground(n21Var.getThemedColor(pqb.wj));
        if (z) {
            de0Var.setImageBitmap(dk3Var.h4.r);
        } else {
            de0Var.setImageBitmap(PhotoViewer.q0().B4.n());
        }
        Activity parentActivity2 = dk3Var.getParentActivity();
        kqbVar2 = ((e) dk3Var).resourceProvider;
        u21 u21Var = new u21(kqbVar2, parentActivity2, true);
        u21Var.e(sc6.M0(2131743207, null));
        u21Var.b = new ih3(this, (byte) 6);
        n21Var.setButton(u21Var);
        n21Var.getButton().setVisibility(8);
        hnVar.c(sc6.M0(z2 ? 2131742415 : 2131742417, null), true, true);
        w21 b = e31.b0(dk3Var).b(n21Var, -1);
        dk3Var.k4 = b;
        b.s = false;
        b.i(false);
        w21 w21Var2 = dk3Var.k4;
        w21Var2.t = true;
        w21Var2.j();
    }

    @Override // xo5
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        gl.d3(new Runnable() { // from class: nj3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                oj3 oj3Var = oj3.this;
                dk3 dk3Var = oj3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    dk3Var.i4 = photoSize2.location;
                    dk3Var.j4 = photoSize.location;
                } else {
                    if (dk3Var.i4 == null) {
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
                    dk3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xi1(oj3Var, str, z, (byte) 2));
                }
                aVar = ((e) dk3Var).actionBar;
                aVar.u().requestLayout();
            }
        });
    }

    @Override // xo5
    public final boolean f() {
        return true;
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        dk3 dk3Var = this.a;
        w21 w21Var = dk3Var.k4;
        if (w21Var == null) {
            return null;
        }
        n21 n21Var = (n21) w21Var.e;
        ff8 ff8Var = new ff8();
        int[] iArr = new int[2];
        de0 de0Var = n21Var.c;
        de0 de0Var2 = n21Var.c;
        de0Var.getLocationInWindow(iArr);
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = dk3Var.fragmentView;
        ImageReceiver imageReceiver = de0Var2.getImageReceiver();
        ff8Var.a = imageReceiver;
        ff8Var.e = imageReceiver.p();
        ff8Var.i = 0;
        ff8Var.h = ff8Var.a.X0;
        ff8Var.k = de0Var2.getScaleX();
        return ff8Var;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // xo5
    public final boolean x() {
        return true;
    }

    @Override // xo5
    public final void S() {
    }
}

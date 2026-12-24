// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rp3 implements l06 {
    public final /* synthetic */ gq3 a;

    public rp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override // l06
    public final boolean C() {
        return true;
    }

    @Override // l06
    public final void M(float f) {
        w51 w51Var = this.a.n4;
        if (w51Var != null) {
            ((n51) w51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        h8c h8cVar;
        h8c h8cVar2;
        gq3 gq3Var = this.a;
        w51 w51Var = gq3Var.n4;
        if (w51Var != null) {
            w51Var.b();
            gq3Var.n4 = null;
        }
        Activity parentActivity = gq3Var.getParentActivity();
        h8cVar = ((e) gq3Var).resourceProvider;
        n51 n51Var = new n51(parentActivity, h8cVar);
        m51 m51Var = new m51(n51Var, parentActivity);
        n51Var.b = m51Var;
        m51Var.setWillNotDraw(false);
        n51Var.addView(m51Var, mgf.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        yg0 yg0Var = new yg0(parentActivity);
        n51Var.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        m51Var.addView(yg0Var, mgf.e(28, 28, 17));
        kp kpVar = new kp(parentActivity, false, false, false);
        n51Var.d = kpVar;
        kpVar.setTypeface(Typeface.SANS_SERIF);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        n51Var.addView(kpVar, mgf.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        n51Var.setTextColor(n51Var.getThemedColor(l8c.qj));
        n51Var.setBackground(n51Var.getThemedColor(l8c.oj));
        if (z) {
            yg0Var.setImageBitmap(gq3Var.k4.r);
        } else {
            yg0Var.setImageBitmap(PhotoViewer.r0().E4.m());
        }
        Activity parentActivity2 = gq3Var.getParentActivity();
        h8cVar2 = ((e) gq3Var).resourceProvider;
        u51 u51Var = new u51(h8cVar2, parentActivity2, true);
        u51Var.e(xo6.M0(2131743006, null));
        u51Var.b = new kg3(this, (byte) 11);
        n51Var.setButton(u51Var);
        n51Var.getButton().setVisibility(8);
        kpVar.c(xo6.M0(z2 ? 2131742135 : 2131742137, null), true, true);
        w51 b = d61.b0(gq3Var).b(n51Var, -1);
        gq3Var.n4 = b;
        b.s = false;
        b.i(false);
        w51 w51Var2 = gq3Var.n4;
        w51Var2.t = true;
        w51Var2.j();
    }

    @Override // l06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() { // from class: qp3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                rp3 rp3Var = rp3.this;
                gq3 gq3Var = rp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    gq3Var.l4 = photoSize2.location;
                    gq3Var.m4 = photoSize.location;
                } else {
                    if (gq3Var.l4 == null) {
                        return;
                    }
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                        tLMethod_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    gq3Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new cm1(rp3Var, str, z, (byte) 2));
                }
                aVar = ((e) gq3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // l06
    public final boolean f() {
        return true;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        gq3 gq3Var = this.a;
        w51 w51Var = gq3Var.n4;
        if (w51Var == null) {
            return null;
        }
        n51 n51Var = (n51) w51Var.e;
        du8 du8Var = new du8();
        int[] iArr = new int[2];
        yg0 yg0Var = n51Var.c;
        yg0 yg0Var2 = n51Var.c;
        yg0Var.getLocationInWindow(iArr);
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = gq3Var.fragmentView;
        ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
        du8Var.a = imageReceiver;
        du8Var.e = imageReceiver.o();
        du8Var.i = 0;
        du8Var.h = du8Var.a.a1;
        du8Var.k = yg0Var2.getScaleX();
        return du8Var;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // l06
    public final void a0() {
    }
}

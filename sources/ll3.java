// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ll3 implements kt5 {
    public final /* synthetic */ am3 a;

    public ll3(am3 am3Var) {
        this.a = am3Var;
    }

    @Override // kt5
    public final void J(float f) {
        e41 e41Var = this.a.k4;
        if (e41Var != null) {
            ((v31) e41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // kt5
    public final void P(boolean z, boolean z2) {
        ewb ewbVar;
        ewb ewbVar2;
        am3 am3Var = this.a;
        e41 e41Var = am3Var.k4;
        if (e41Var != null) {
            e41Var.b();
            am3Var.k4 = null;
        }
        Activity parentActivity = am3Var.getParentActivity();
        ewbVar = ((e) am3Var).resourceProvider;
        v31 v31Var = new v31(parentActivity, ewbVar);
        u31 u31Var = new u31(v31Var, parentActivity);
        v31Var.b = u31Var;
        u31Var.setWillNotDraw(false);
        v31Var.addView(u31Var, b1f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        lf0 lf0Var = new lf0(parentActivity);
        v31Var.c = lf0Var;
        lf0Var.setRoundRadius(am.M(14.0f));
        u31Var.addView(lf0Var, b1f.e(28, 28, 17));
        io ioVar = new io(parentActivity, false, false, false);
        v31Var.d = ioVar;
        ioVar.setTypeface(Typeface.SANS_SERIF);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        v31Var.addView(ioVar, b1f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        v31Var.setTextColor(v31Var.getThemedColor(jwb.wj));
        v31Var.setBackground(v31Var.getThemedColor(jwb.uj));
        if (z) {
            lf0Var.setImageBitmap(am3Var.h4.r);
        } else {
            lf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = am3Var.getParentActivity();
        ewbVar2 = ((e) am3Var).resourceProvider;
        c41 c41Var = new c41(ewbVar2, parentActivity2, true);
        c41Var.e(jh6.M0(2131743134, null));
        c41Var.b = new kf3(this, (byte) 8);
        v31Var.setButton(c41Var);
        v31Var.getButton().setVisibility(8);
        ioVar.c(jh6.M0(z2 ? 2131742269 : 2131742271, null), true, true);
        e41 b = m41.b0(am3Var).b(v31Var, -1);
        am3Var.k4 = b;
        b.s = false;
        b.i(false);
        e41 e41Var2 = am3Var.k4;
        e41Var2.t = true;
        e41Var2.j();
    }

    @Override // kt5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        am.f3(new Runnable() { // from class: kl3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                ll3 ll3Var = ll3.this;
                am3 am3Var = ll3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    am3Var.i4 = photoSize2.location;
                    am3Var.j4 = photoSize.location;
                } else {
                    if (am3Var.i4 == null) {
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
                    am3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new fk1(ll3Var, str, z, (byte) 2));
                }
                aVar = ((e) am3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override // kt5
    public final boolean e() {
        return true;
    }

    @Override // kt5
    public final vk8 getCloseIntoObject() {
        am3 am3Var = this.a;
        e41 e41Var = am3Var.k4;
        if (e41Var == null) {
            return null;
        }
        v31 v31Var = (v31) e41Var.e;
        vk8 vk8Var = new vk8();
        int[] iArr = new int[2];
        lf0 lf0Var = v31Var.c;
        lf0 lf0Var2 = v31Var.c;
        lf0Var.getLocationInWindow(iArr);
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = am3Var.fragmentView;
        ImageReceiver imageReceiver = lf0Var2.getImageReceiver();
        vk8Var.a = imageReceiver;
        vk8Var.e = imageReceiver.p();
        vk8Var.i = 0;
        vk8Var.h = vk8Var.a.X0;
        vk8Var.k = lf0Var2.getScaleX();
        return vk8Var;
    }

    @Override // kt5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // kt5
    public final boolean y() {
        return true;
    }

    @Override // kt5
    public final void U() {
    }
}

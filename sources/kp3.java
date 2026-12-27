// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kp3 implements d06 {
    public final /* synthetic */ zp3 a;

    public kp3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override // d06
    public final boolean A() {
        return true;
    }

    @Override // d06
    public final void L(float f) {
        q51 q51Var = this.a.n4;
        if (q51Var != null) {
            ((h51) q51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
        krd krdVar;
        krd krdVar2;
        zp3 zp3Var = this.a;
        q51 q51Var = zp3Var.n4;
        if (q51Var != null) {
            q51Var.b();
            zp3Var.n4 = null;
        }
        Activity parentActivity = zp3Var.getParentActivity();
        krdVar = ((e) zp3Var).resourceProvider;
        h51 h51Var = new h51(parentActivity, krdVar);
        g51 g51Var = new g51(h51Var, parentActivity);
        h51Var.b = g51Var;
        g51Var.setWillNotDraw(false);
        h51Var.addView(g51Var, tzg.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        vg0 vg0Var = new vg0(parentActivity);
        h51Var.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        g51Var.addView(vg0Var, tzg.e(28, 28, 17));
        ip ipVar = new ip(parentActivity, false, false, false);
        h51Var.d = ipVar;
        ipVar.setTypeface(Typeface.SANS_SERIF);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        h51Var.addView(ipVar, tzg.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        h51Var.setTextColor(h51Var.getThemedColor(ord.qj));
        h51Var.setBackground(h51Var.getThemedColor(ord.oj));
        if (z) {
            vg0Var.setImageBitmap(zp3Var.k4.r);
        } else {
            vg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = zp3Var.getParentActivity();
        krdVar2 = ((e) zp3Var).resourceProvider;
        o51 o51Var = new o51(krdVar2, parentActivity2, true);
        o51Var.e(qo6.M0(2131743009, null));
        o51Var.b = new bg3(this, (byte) 12);
        h51Var.setButton(o51Var);
        h51Var.getButton().setVisibility(8);
        ipVar.c(qo6.M0(z2 ? 2131742138 : 2131742140, null), true, true);
        q51 b = x51.b0(zp3Var).b(h51Var, -1);
        zp3Var.n4 = b;
        b.s = false;
        b.i(false);
        q51 q51Var2 = zp3Var.n4;
        q51Var2.t = true;
        q51Var2.j();
    }

    @Override // d06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        an.h3(new Runnable() { // from class: jp3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                kp3 kp3Var = kp3.this;
                zp3 zp3Var = kp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    zp3Var.l4 = photoSize2.location;
                    zp3Var.m4 = photoSize.location;
                } else {
                    if (zp3Var.l4 == null) {
                        return;
                    }
                    ghd ghdVar = new ghd();
                    if (inputFile3 != null) {
                        ghdVar.file = inputFile3;
                        ghdVar.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        ghdVar.video = inputFile4;
                        int i = ghdVar.flags;
                        ghdVar.video_start_ts = d;
                        ghdVar.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        ghdVar.video_emoji_markup = videoSize2;
                        ghdVar.flags |= 16;
                    }
                    zp3Var.getConnectionsManager().sendRequest(ghdVar, new wl1(kp3Var, str, z, (byte) 2));
                }
                aVar = ((e) zp3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // d06
    public final boolean g() {
        return true;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        zp3 zp3Var = this.a;
        q51 q51Var = zp3Var.n4;
        if (q51Var == null) {
            return null;
        }
        h51 h51Var = (h51) q51Var.e;
        zt8 zt8Var = new zt8();
        int[] iArr = new int[2];
        vg0 vg0Var = h51Var.c;
        vg0 vg0Var2 = h51Var.c;
        vg0Var.getLocationInWindow(iArr);
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = zp3Var.fragmentView;
        ImageReceiver imageReceiver = vg0Var2.getImageReceiver();
        zt8Var.a = imageReceiver;
        zt8Var.e = imageReceiver.o();
        zt8Var.i = 0;
        zt8Var.h = zt8Var.a.a1;
        zt8Var.k = vg0Var2.getScaleX();
        return zt8Var;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // d06
    public final void a0() {
    }
}

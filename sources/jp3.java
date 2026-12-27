// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp3 implements b06 {
    public final /* synthetic */ yp3 a;

    public jp3(yp3 yp3Var) {
        this.a = yp3Var;
    }

    @Override // b06
    public final boolean A() {
        return true;
    }

    @Override // b06
    public final void L(float f) {
        p51 p51Var = this.a.n4;
        if (p51Var != null) {
            ((g51) p51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        bqd bqdVar;
        bqd bqdVar2;
        yp3 yp3Var = this.a;
        p51 p51Var = yp3Var.n4;
        if (p51Var != null) {
            p51Var.b();
            yp3Var.n4 = null;
        }
        Activity parentActivity = yp3Var.getParentActivity();
        bqdVar = ((e) yp3Var).resourceProvider;
        g51 g51Var = new g51(parentActivity, bqdVar);
        f51 f51Var = new f51(g51Var, parentActivity);
        g51Var.b = f51Var;
        f51Var.setWillNotDraw(false);
        g51Var.addView(f51Var, hyg.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        vg0 vg0Var = new vg0(parentActivity);
        g51Var.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        f51Var.addView(vg0Var, hyg.e(28, 28, 17));
        ip ipVar = new ip(parentActivity, false, false, false);
        g51Var.d = ipVar;
        ipVar.setTypeface(Typeface.SANS_SERIF);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        g51Var.addView(ipVar, hyg.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        g51Var.setTextColor(g51Var.getThemedColor(fqd.qj));
        g51Var.setBackground(g51Var.getThemedColor(fqd.oj));
        if (z) {
            vg0Var.setImageBitmap(yp3Var.k4.r);
        } else {
            vg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = yp3Var.getParentActivity();
        bqdVar2 = ((e) yp3Var).resourceProvider;
        n51 n51Var = new n51(bqdVar2, parentActivity2, true);
        n51Var.e(oo6.M0(2131743009, null));
        n51Var.b = new ag3(this, (byte) 12);
        g51Var.setButton(n51Var);
        g51Var.getButton().setVisibility(8);
        ipVar.c(oo6.M0(z2 ? 2131742138 : 2131742140, null), true, true);
        p51 b = w51.b0(yp3Var).b(g51Var, -1);
        yp3Var.n4 = b;
        b.s = false;
        b.i(false);
        p51 p51Var2 = yp3Var.n4;
        p51Var2.t = true;
        p51Var2.j();
    }

    @Override // b06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        an.h3(new Runnable() { // from class: ip3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                jp3 jp3Var = jp3.this;
                yp3 yp3Var = jp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    yp3Var.l4 = photoSize2.location;
                    yp3Var.m4 = photoSize.location;
                } else {
                    if (yp3Var.l4 == null) {
                        return;
                    }
                    wfd wfdVar = new wfd();
                    if (inputFile3 != null) {
                        wfdVar.file = inputFile3;
                        wfdVar.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        wfdVar.video = inputFile4;
                        int i = wfdVar.flags;
                        wfdVar.video_start_ts = d;
                        wfdVar.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        wfdVar.video_emoji_markup = videoSize2;
                        wfdVar.flags |= 16;
                    }
                    yp3Var.getConnectionsManager().sendRequest(wfdVar, new vl1(jp3Var, str, z, (byte) 2));
                }
                aVar = ((e) yp3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        yp3 yp3Var = this.a;
        p51 p51Var = yp3Var.n4;
        if (p51Var == null) {
            return null;
        }
        g51 g51Var = (g51) p51Var.e;
        zs8 zs8Var = new zs8();
        int[] iArr = new int[2];
        vg0 vg0Var = g51Var.c;
        vg0 vg0Var2 = g51Var.c;
        vg0Var.getLocationInWindow(iArr);
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = yp3Var.fragmentView;
        ImageReceiver imageReceiver = vg0Var2.getImageReceiver();
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        zs8Var.i = 0;
        zs8Var.h = zs8Var.a.a1;
        zs8Var.k = vg0Var2.getScaleX();
        return zs8Var;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // b06
    public final void a0() {
    }
}

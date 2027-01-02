// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pj3 implements ip5 {
    public final /* synthetic */ dk3 a;

    public pj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    @Override // ip5
    public final boolean A() {
        return true;
    }

    @Override // ip5
    public final void M(float f) {
        w31 w31Var = this.a.n4;
        if (w31Var != null) {
            ((n31) w31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // ip5
    public final void N(final qzb qzbVar, final qzb qzbVar2, final double d, final String str, final qnc qncVar, final qnc qncVar2, final boolean z, final hbd hbdVar) {
        pm.h3(new Runnable() { // from class: oj3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                pj3 pj3Var = pj3.this;
                dk3 dk3Var = pj3Var.a;
                qzb qzbVar3 = qzbVar;
                qzb qzbVar4 = qzbVar2;
                hbd hbdVar2 = hbdVar;
                if (qzbVar3 == null && qzbVar4 == null && hbdVar2 == null) {
                    dk3Var.l4 = qncVar2.location;
                    dk3Var.m4 = qncVar.location;
                } else {
                    if (dk3Var.l4 == null) {
                        return;
                    }
                    kle kleVar = new kle();
                    if (qzbVar3 != null) {
                        kleVar.file = qzbVar3;
                    }
                    if (qzbVar4 != null) {
                        kleVar.video = qzbVar4;
                        kleVar.video_start_ts = d;
                        kleVar.flags |= 4;
                    }
                    if (hbdVar2 != null) {
                        kleVar.video_emoji_markup = hbdVar2;
                    }
                    dk3Var.getConnectionsManager().sendRequest(kleVar, new oj1(pj3Var, str, z, (byte) 2));
                }
                aVar = ((e) dk3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        ave aveVar;
        ave aveVar2;
        dk3 dk3Var = this.a;
        w31 w31Var = dk3Var.n4;
        if (w31Var != null) {
            w31Var.b();
            dk3Var.n4 = null;
        }
        Activity parentActivity = dk3Var.getParentActivity();
        aveVar = ((e) dk3Var).resourceProvider;
        n31 n31Var = new n31(parentActivity, aveVar);
        m31 m31Var = new m31(n31Var, parentActivity);
        n31Var.b = m31Var;
        m31Var.setWillNotDraw(false);
        n31Var.addView(m31Var, f2i.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        vf0 vf0Var = new vf0(parentActivity);
        n31Var.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(14.0f));
        m31Var.addView(vf0Var, f2i.e(28, 28, 17));
        xo xoVar = new xo(parentActivity, false, false, false);
        n31Var.d = xoVar;
        xoVar.setTypeface(Typeface.SANS_SERIF);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        n31Var.addView(xoVar, f2i.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        n31Var.setTextColor(n31Var.getThemedColor(eve.qj));
        n31Var.setBackground(n31Var.getThemedColor(eve.oj));
        if (z) {
            vf0Var.setImageBitmap(dk3Var.k4.r);
        } else {
            vf0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = dk3Var.getParentActivity();
        aveVar2 = ((e) dk3Var).resourceProvider;
        u31 u31Var = new u31(aveVar2, parentActivity2, true);
        u31Var.e(md6.M0(2131742910, null));
        u31Var.b = new la3(this, (byte) 12);
        n31Var.setButton(u31Var);
        n31Var.getButton().setVisibility(8);
        xoVar.c(md6.M0(z2 ? 2131742039 : 2131742041, null), true, true);
        w31 b = d41.b0(dk3Var).b(n31Var, -1);
        dk3Var.n4 = b;
        b.s = false;
        b.i(false);
        w31 w31Var2 = dk3Var.n4;
        w31Var2.t = true;
        w31Var2.j();
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        dk3 dk3Var = this.a;
        w31 w31Var = dk3Var.n4;
        if (w31Var == null) {
            return null;
        }
        n31 n31Var = (n31) w31Var.e;
        rf8 rf8Var = new rf8();
        int[] iArr = new int[2];
        vf0 vf0Var = n31Var.c;
        vf0 vf0Var2 = n31Var.c;
        vf0Var.getLocationInWindow(iArr);
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = dk3Var.fragmentView;
        ImageReceiver imageReceiver = vf0Var2.getImageReceiver();
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        rf8Var.i = 0;
        rf8Var.h = rf8Var.a.a1;
        rf8Var.k = vf0Var2.getScaleX();
        return rf8Var;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // ip5
    public final void b0() {
    }
}

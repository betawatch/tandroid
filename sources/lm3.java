// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lm3 implements pu5 {
    public final /* synthetic */ an3 a;

    public lm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override // pu5
    public final boolean B() {
        return true;
    }

    @Override // pu5
    public final void N(float f) {
        o41 o41Var = this.a.n4;
        if (o41Var != null) {
            ((f41) o41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        ule uleVar;
        ule uleVar2;
        an3 an3Var = this.a;
        o41 o41Var = an3Var.n4;
        if (o41Var != null) {
            o41Var.b();
            an3Var.n4 = null;
        }
        Activity parentActivity = an3Var.getParentActivity();
        uleVar = ((e) an3Var).resourceProvider;
        f41 f41Var = new f41(parentActivity, uleVar);
        e41 e41Var = new e41(f41Var, parentActivity);
        f41Var.b = e41Var;
        e41Var.setWillNotDraw(false);
        f41Var.addView(e41Var, euh.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        cg0 cg0Var = new cg0(parentActivity);
        f41Var.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        e41Var.addView(cg0Var, euh.e(28, 28, 17));
        vo voVar = new vo(parentActivity, false, false, false);
        f41Var.d = voVar;
        voVar.setTypeface(Typeface.SANS_SERIF);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        f41Var.addView(voVar, euh.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        f41Var.setTextColor(f41Var.getThemedColor(yle.qj));
        f41Var.setBackground(f41Var.getThemedColor(yle.oj));
        if (z) {
            cg0Var.setImageBitmap(an3Var.k4.r);
        } else {
            cg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = an3Var.getParentActivity();
        uleVar2 = ((e) an3Var).resourceProvider;
        m41 m41Var = new m41(uleVar2, parentActivity2, true);
        m41Var.e(fj6.M0(2131742974, null));
        m41Var.b = new fd3(this, (byte) 12);
        f41Var.setButton(m41Var);
        f41Var.getButton().setVisibility(8);
        voVar.c(fj6.M0(z2 ? 2131742103 : 2131742105, null), true, true);
        o41 b = v41.b0(an3Var).b(f41Var, -1);
        an3Var.n4 = b;
        b.s = false;
        b.i(false);
        o41 o41Var2 = an3Var.n4;
        o41Var2.t = true;
        o41Var2.j();
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        an3 an3Var = this.a;
        o41 o41Var = an3Var.n4;
        if (o41Var == null) {
            return null;
        }
        f41 f41Var = (f41) o41Var.e;
        gn8 gn8Var = new gn8();
        int[] iArr = new int[2];
        cg0 cg0Var = f41Var.c;
        cg0 cg0Var2 = f41Var.c;
        cg0Var.getLocationInWindow(iArr);
        gn8Var.b = iArr[0];
        gn8Var.c = iArr[1];
        gn8Var.d = an3Var.fragmentView;
        ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
        gn8Var.a = imageReceiver;
        gn8Var.e = imageReceiver.o();
        gn8Var.i = 0;
        gn8Var.h = gn8Var.a.a1;
        gn8Var.k = cg0Var2.getScaleX();
        return gn8Var;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // pu5
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() { // from class: km3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                lm3 lm3Var = lm3.this;
                an3 an3Var = lm3Var.a;
                g6c g6cVar3 = g6cVar;
                g6c g6cVar4 = g6cVar2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (g6cVar3 == null && g6cVar4 == null && videoSize2 == null) {
                    an3Var.l4 = photoSize2.location;
                    an3Var.m4 = photoSize.location;
                } else {
                    if (an3Var.l4 == null) {
                        return;
                    }
                    bce bceVar = new bce();
                    if (g6cVar3 != null) {
                        bceVar.file = g6cVar3;
                        bceVar.flags |= 1;
                    }
                    if (g6cVar4 != null) {
                        bceVar.video = g6cVar4;
                        int i = bceVar.flags;
                        bceVar.video_start_ts = d;
                        bceVar.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        bceVar.video_emoji_markup = videoSize2;
                        bceVar.flags |= 16;
                    }
                    an3Var.getConnectionsManager().sendRequest(bceVar, new mk1(lm3Var, str, z, (byte) 2));
                }
                aVar = ((e) an3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // pu5
    public final void c0() {
    }
}

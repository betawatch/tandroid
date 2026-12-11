// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class su extends a6d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // a6d
    public final n6d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            uw0 webView = mVar.getWebView();
            n6d n6dVar = mVar.F;
            if (webView != null) {
                if (n6dVar != null && (n6dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                n6d n6dVar2 = mVar.F;
                if (n6dVar2 != null) {
                    n6dVar2.a();
                    n6d n6dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = n6dVar3.j;
                    if (tL_webPage != null) {
                        p6d.o(tL_webPage);
                        n6dVar3.j = null;
                    }
                    mVar.F = null;
                }
                n6d n6dVar4 = new n6d(mVar.M.Y);
                mVar.F = n6dVar4;
                uw0 webView2 = mVar.getWebView();
                if (!n6dVar4.b) {
                    n6dVar4.b = true;
                    n6dVar4.d = webView2.getUrl();
                    n6dVar4.e = webView2.getProgress();
                    n6dVar4.f = webView2.b;
                    n6dVar4.l = p6d.e(webView2, new l6d(n6dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = n6dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    n6dVar4.k = ConnectionsManager.getInstance(n6dVar4.a).sendRequest(tL_messages_getWebPage, new lu9(n6dVar4, (byte) 28));
                }
                return mVar.F;
            }
            if (n6dVar != null) {
                n6dVar.a();
                n6d n6dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = n6dVar5.j;
                if (tL_webPage2 != null) {
                    p6d.o(tL_webPage2);
                    n6dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            n6d n6dVar6 = mVar.F;
            if (n6dVar6 != null) {
                n6dVar6.a();
                n6d n6dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = n6dVar7.j;
                if (tL_webPage3 != null) {
                    p6d.o(tL_webPage3);
                    n6dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = vo2.f(this.b0, this.x, this.E);
        oe0 oe0Var = this.N;
        oe0Var.a(f2);
        oe0Var.b(vo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        hb hbVar = oVar.j0;
        if (hbVar != null) {
            hbVar.setOpenProgress(f);
        }
        ox oxVar = oVar.L;
        if (oxVar != null) {
            oxVar.s();
        }
    }

    public final void k(boolean z) {
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.x0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            byte b = 0;
            gu0 gu0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = uma.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(jh6.a0(null, null, 2131754344, q3a.a().a));
                }
            }
            gu0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new z2d(this, (byte) 2));
            this.x0.addListener(new z8a((byte) 17, this, z));
            this.x0.setInterpolator(r63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            am.r(new u5d(this, b));
            am.g3(new u5d(this, b), this.a0 ? 100L : 0L);
        }
        hb hbVar = this.C0.j0;
        if (hbVar != null) {
            hbVar.setOpened(z);
        }
    }

    @Override // a6d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tv extends l4f {
    public final /* synthetic */ o F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override // l4f
    public final x4f getInstantViewLoader() {
        byte b = 0;
        m mVar = this.F0.y0[0];
        if (mVar.e()) {
            cy0 webView = mVar.getWebView();
            x4f x4fVar = mVar.I;
            if (webView != null) {
                if (x4fVar != null && (x4fVar.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                    mVar.I.d(mVar.getWebView());
                    return mVar.I;
                }
                if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                    return mVar.I;
                }
                x4f x4fVar2 = mVar.I;
                if (x4fVar2 != null) {
                    x4fVar2.a();
                    x4f x4fVar3 = mVar.I;
                    TLRPC.TL_webPage tL_webPage = x4fVar3.j;
                    if (tL_webPage != null) {
                        z4f.o(tL_webPage);
                        x4fVar3.j = null;
                    }
                    mVar.I = null;
                }
                x4f x4fVar4 = new x4f(mVar.P.b0);
                mVar.I = x4fVar4;
                cy0 webView2 = mVar.getWebView();
                if (!x4fVar4.b) {
                    x4fVar4.b = true;
                    x4fVar4.d = webView2.getUrl();
                    x4fVar4.e = webView2.getProgress();
                    x4fVar4.f = webView2.b;
                    x4fVar4.l = z4f.e(webView2, new w4f(x4fVar4, b));
                    s8d s8dVar = new s8d();
                    s8dVar.url = x4fVar4.d;
                    s8dVar.hash = 0;
                    x4fVar4.k = ConnectionsManager.getInstance(x4fVar4.a).sendRequest(s8dVar, new sja(x4fVar4, (byte) 27));
                }
                return mVar.I;
            }
            if (x4fVar != null) {
                x4fVar.a();
                x4f x4fVar5 = mVar.I;
                TLRPC.TL_webPage tL_webPage2 = x4fVar5.j;
                if (tL_webPage2 != null) {
                    z4f.o(tL_webPage2);
                    x4fVar5.j = null;
                }
                mVar.I = null;
            }
        } else {
            x4f x4fVar6 = mVar.I;
            if (x4fVar6 != null) {
                x4fVar6.a();
                x4f x4fVar7 = mVar.I;
                TLRPC.TL_webPage tL_webPage3 = x4fVar7.j;
                if (tL_webPage3 != null) {
                    z4f.o(tL_webPage3);
                    x4fVar7.j = null;
                }
                mVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = gr2.f(this.e0, this.x, this.H);
        yf0 yf0Var = this.Q;
        yf0Var.a(f2);
        yf0Var.b(gr2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        o oVar = this.F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        qy qyVar = oVar.O;
        if (qyVar != null) {
            qyVar.u();
        }
    }

    public final void k(boolean z) {
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.A0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            byte b = 0;
            ad adVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = pxa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(qo6.a0(null, null, 2131754344, zda.a().a));
                }
            }
            adVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new gze(this, (byte) 7));
            this.A0.addListener(new sza((byte) 15, this, z));
            this.A0.setInterpolator(d93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            an.r(new e4f(this, b));
            an.i3(new e4f(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // l4f, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

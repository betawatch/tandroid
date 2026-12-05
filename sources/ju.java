// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ju extends k5d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // k5d
    public final w5d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            lw0 webView = mVar.getWebView();
            w5d w5dVar = mVar.F;
            if (webView != null) {
                if (w5dVar != null && (w5dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                w5d w5dVar2 = mVar.F;
                if (w5dVar2 != null) {
                    w5dVar2.a();
                    w5d w5dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = w5dVar3.j;
                    if (tL_webPage != null) {
                        y5d.o(tL_webPage);
                        w5dVar3.j = null;
                    }
                    mVar.F = null;
                }
                w5d w5dVar4 = new w5d(mVar.M.Y);
                mVar.F = w5dVar4;
                lw0 webView2 = mVar.getWebView();
                if (!w5dVar4.b) {
                    w5dVar4.b = true;
                    w5dVar4.d = webView2.getUrl();
                    w5dVar4.e = webView2.getProgress();
                    w5dVar4.f = webView2.b;
                    w5dVar4.l = y5d.e(webView2, new v5d(w5dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = w5dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    w5dVar4.k = ConnectionsManager.getInstance(w5dVar4.a).sendRequest(tL_messages_getWebPage, new lt9(w5dVar4, (byte) 29));
                }
                return mVar.F;
            }
            if (w5dVar != null) {
                w5dVar.a();
                w5d w5dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = w5dVar5.j;
                if (tL_webPage2 != null) {
                    y5d.o(tL_webPage2);
                    w5dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            w5d w5dVar6 = mVar.F;
            if (w5dVar6 != null) {
                w5dVar6.a();
                w5d w5dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = w5dVar7.j;
                if (tL_webPage3 != null) {
                    y5d.o(tL_webPage3);
                    w5dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = mo2.f(this.b0, this.x, this.E);
        ee0 ee0Var = this.N;
        ee0Var.a(f2);
        ee0Var.b(mo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        fx fxVar = oVar.L;
        if (fxVar != null) {
            fxVar.u();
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
            wt0 wt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = tla.l0;
                if (i != i2) {
                    this.d0 = i2;
                    wt0Var.setHint(ag6.a0(null, null, 2131754344, s2a.a().a));
                }
            }
            wt0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new wwb(this, (byte) 29));
            this.x0.addListener(new b8a((byte) 18, this, z));
            this.x0.setInterpolator(j63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            pl.r(new c5d(this, b));
            pl.f3(new c5d(this, b), this.a0 ? 100L : 0L);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override // k5d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

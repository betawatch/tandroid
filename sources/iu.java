// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class iu extends t3d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // t3d
    public final g4d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            kw0 webView = mVar.getWebView();
            g4d g4dVar = mVar.F;
            if (webView != null) {
                if (g4dVar != null && (g4dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                g4d g4dVar2 = mVar.F;
                if (g4dVar2 != null) {
                    g4dVar2.a();
                    g4d g4dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = g4dVar3.j;
                    if (tL_webPage != null) {
                        i4d.o(tL_webPage);
                        g4dVar3.j = null;
                    }
                    mVar.F = null;
                }
                g4d g4dVar4 = new g4d(mVar.M.Y);
                mVar.F = g4dVar4;
                kw0 webView2 = mVar.getWebView();
                if (!g4dVar4.b) {
                    g4dVar4.b = true;
                    g4dVar4.d = webView2.getUrl();
                    g4dVar4.e = webView2.getProgress();
                    g4dVar4.f = webView2.b;
                    g4dVar4.l = i4d.e(webView2, new f4d(g4dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = g4dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    g4dVar4.k = ConnectionsManager.getInstance(g4dVar4.a).sendRequest(tL_messages_getWebPage, new hv9(g4dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (g4dVar != null) {
                g4dVar.a();
                g4d g4dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = g4dVar5.j;
                if (tL_webPage2 != null) {
                    i4d.o(tL_webPage2);
                    g4dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            g4d g4dVar6 = mVar.F;
            if (g4dVar6 != null) {
                g4dVar6.a();
                g4d g4dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = g4dVar7.j;
                if (tL_webPage3 != null) {
                    i4d.o(tL_webPage3);
                    g4dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = lo2.f(this.b0, this.x, this.E);
        de0 de0Var = this.N;
        de0Var.a(f2);
        de0Var.b(lo2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.setOpenProgress(f);
        }
        ex exVar = oVar.L;
        if (exVar != null) {
            exVar.u();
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
            vt0 vt0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = lka.l0;
                if (i != i2) {
                    this.d0 = i2;
                    vt0Var.setHint(of6.a0(null, null, 2131754344, l1a.a().a));
                }
            }
            vt0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new s2c(this, (byte) 25));
            this.x0.addListener(new s6a((byte) 18, this, z));
            this.x0.setInterpolator(j63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            ol.r(new m3d(this, b));
            ol.e3(new m3d(this, b), this.a0 ? 100L : 0L);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override // t3d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

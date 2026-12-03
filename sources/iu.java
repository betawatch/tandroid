// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class iu extends u3d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // u3d
    public final h4d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            kw0 webView = mVar.getWebView();
            h4d h4dVar = mVar.F;
            if (webView != null) {
                if (h4dVar != null && (h4dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                h4d h4dVar2 = mVar.F;
                if (h4dVar2 != null) {
                    h4dVar2.a();
                    h4d h4dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = h4dVar3.j;
                    if (tL_webPage != null) {
                        j4d.o(tL_webPage);
                        h4dVar3.j = null;
                    }
                    mVar.F = null;
                }
                h4d h4dVar4 = new h4d(mVar.M.Y);
                mVar.F = h4dVar4;
                kw0 webView2 = mVar.getWebView();
                if (!h4dVar4.b) {
                    h4dVar4.b = true;
                    h4dVar4.d = webView2.getUrl();
                    h4dVar4.e = webView2.getProgress();
                    h4dVar4.f = webView2.b;
                    h4dVar4.l = j4d.e(webView2, new g4d(h4dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = h4dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    h4dVar4.k = ConnectionsManager.getInstance(h4dVar4.a).sendRequest(tL_messages_getWebPage, new iv9(h4dVar4, (byte) 27));
                }
                return mVar.F;
            }
            if (h4dVar != null) {
                h4dVar.a();
                h4d h4dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = h4dVar5.j;
                if (tL_webPage2 != null) {
                    j4d.o(tL_webPage2);
                    h4dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            h4d h4dVar6 = mVar.F;
            if (h4dVar6 != null) {
                h4dVar6.a();
                h4d h4dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = h4dVar7.j;
                if (tL_webPage3 != null) {
                    j4d.o(tL_webPage3);
                    h4dVar7.j = null;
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
                int i2 = mka.l0;
                if (i != i2) {
                    this.d0 = i2;
                    vt0Var.setHint(pf6.a0(null, null, 2131754344, m1a.a().a));
                }
            }
            vt0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new t2c(this, (byte) 25));
            this.x0.addListener(new t6a((byte) 18, this, z));
            this.x0.setInterpolator(j63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            ol.r(new n3d(this, b));
            ol.e3(new n3d(this, b), this.a0 ? 100L : 0L);
        }
        fb fbVar = this.C0.j0;
        if (fbVar != null) {
            fbVar.setOpened(z);
        }
    }

    @Override // u3d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

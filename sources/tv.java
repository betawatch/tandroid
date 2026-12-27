// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tv extends v2f {
    public final /* synthetic */ o F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(o oVar, Activity activity) {
        super(activity);
        this.F0 = oVar;
    }

    @Override // v2f
    public final i3f getInstantViewLoader() {
        byte b = 0;
        m mVar = this.F0.y0[0];
        if (mVar.e()) {
            cy0 webView = mVar.getWebView();
            i3f i3fVar = mVar.I;
            if (webView != null) {
                if (i3fVar != null && (i3fVar.f != mVar.getWebView().b || mVar.I.e != mVar.getWebView().getProgress())) {
                    mVar.I.d(mVar.getWebView());
                    return mVar.I;
                }
                if (mVar.I != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.I.d)) {
                    return mVar.I;
                }
                i3f i3fVar2 = mVar.I;
                if (i3fVar2 != null) {
                    i3fVar2.a();
                    i3f i3fVar3 = mVar.I;
                    TLRPC.TL_webPage tL_webPage = i3fVar3.j;
                    if (tL_webPage != null) {
                        k3f.o(tL_webPage);
                        i3fVar3.j = null;
                    }
                    mVar.I = null;
                }
                i3f i3fVar4 = new i3f(mVar.P.b0);
                mVar.I = i3fVar4;
                cy0 webView2 = mVar.getWebView();
                if (!i3fVar4.b) {
                    i3fVar4.b = true;
                    i3fVar4.d = webView2.getUrl();
                    i3fVar4.e = webView2.getProgress();
                    i3fVar4.f = webView2.b;
                    i3fVar4.l = k3f.e(webView2, new g3f(i3fVar4, b));
                    i7d i7dVar = new i7d();
                    i7dVar.url = i3fVar4.d;
                    i7dVar.hash = 0;
                    i3fVar4.k = ConnectionsManager.getInstance(i3fVar4.a).sendRequest(i7dVar, new sia(i3fVar4, (byte) 27));
                }
                return mVar.I;
            }
            if (i3fVar != null) {
                i3fVar.a();
                i3f i3fVar5 = mVar.I;
                TLRPC.TL_webPage tL_webPage2 = i3fVar5.j;
                if (tL_webPage2 != null) {
                    k3f.o(tL_webPage2);
                    i3fVar5.j = null;
                }
                mVar.I = null;
            }
        } else {
            i3f i3fVar6 = mVar.I;
            if (i3fVar6 != null) {
                i3fVar6.a();
                i3f i3fVar7 = mVar.I;
                TLRPC.TL_webPage tL_webPage3 = i3fVar7.j;
                if (tL_webPage3 != null) {
                    k3f.o(tL_webPage3);
                    i3fVar7.j = null;
                }
                mVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = fr2.f(this.e0, this.x, this.H);
        yf0 yf0Var = this.Q;
        yf0Var.a(f2);
        yf0Var.b(fr2.f(this.e0, this.x, this.H));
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
                int i2 = pwa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    adVar.setHint(oo6.a0(null, null, 2131754344, ada.a().a));
                }
            }
            adVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new rxe(this, (byte) 7));
            this.A0.addListener(new tya((byte) 15, this, z));
            this.A0.setInterpolator(c93.h);
            this.A0.setDuration(360L);
            this.A0.start();
            an.r(new p2f(this, b));
            an.i3(new p2f(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // v2f, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

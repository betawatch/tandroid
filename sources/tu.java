// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tu extends k6d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // k6d
    public final x6d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            vw0 webView = mVar.getWebView();
            x6d x6dVar = mVar.F;
            if (webView != null) {
                if (x6dVar != null && (x6dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                x6d x6dVar2 = mVar.F;
                if (x6dVar2 != null) {
                    x6dVar2.a();
                    x6d x6dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = x6dVar3.j;
                    if (tL_webPage != null) {
                        z6d.o(tL_webPage);
                        x6dVar3.j = null;
                    }
                    mVar.F = null;
                }
                x6d x6dVar4 = new x6d(mVar.M.Y);
                mVar.F = x6dVar4;
                vw0 webView2 = mVar.getWebView();
                if (!x6dVar4.b) {
                    x6dVar4.b = true;
                    x6dVar4.d = webView2.getUrl();
                    x6dVar4.e = webView2.getProgress();
                    x6dVar4.f = webView2.b;
                    x6dVar4.l = z6d.e(webView2, new v6d(x6dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = x6dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    x6dVar4.k = ConnectionsManager.getInstance(x6dVar4.a).sendRequest(tL_messages_getWebPage, new uu9(x6dVar4, (byte) 28));
                }
                return mVar.F;
            }
            if (x6dVar != null) {
                x6dVar.a();
                x6d x6dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = x6dVar5.j;
                if (tL_webPage2 != null) {
                    z6d.o(tL_webPage2);
                    x6dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            x6d x6dVar6 = mVar.F;
            if (x6dVar6 != null) {
                x6dVar6.a();
                x6d x6dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = x6dVar7.j;
                if (tL_webPage3 != null) {
                    z6d.o(tL_webPage3);
                    x6dVar7.j = null;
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
        ib ibVar = oVar.j0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.t();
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
                int i2 = bna.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(kh6.a0(null, null, 2131754344, z3a.a().a));
                }
            }
            gu0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new u2d(this, (byte) 3));
            this.x0.addListener(new h9a((byte) 18, this, z));
            this.x0.setInterpolator(t63.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new e6d(this, b));
            bm.g3(new e6d(this, b), this.a0 ? 100L : 0L);
        }
        ib ibVar = this.C0.j0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // k6d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tu extends u7d {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // u7d
    public final j8d getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            uw0 webView = mVar.getWebView();
            j8d j8dVar = mVar.F;
            if (webView != null) {
                if (j8dVar != null && (j8dVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                j8d j8dVar2 = mVar.F;
                if (j8dVar2 != null) {
                    j8dVar2.a();
                    j8d j8dVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = j8dVar3.j;
                    if (tL_webPage != null) {
                        l8d.o(tL_webPage);
                        j8dVar3.j = null;
                    }
                    mVar.F = null;
                }
                j8d j8dVar4 = new j8d(mVar.M.Y);
                mVar.F = j8dVar4;
                uw0 webView2 = mVar.getWebView();
                if (!j8dVar4.b) {
                    j8dVar4.b = true;
                    j8dVar4.d = webView2.getUrl();
                    j8dVar4.e = webView2.getProgress();
                    j8dVar4.f = webView2.b;
                    j8dVar4.l = l8d.e(webView2, new h8d(j8dVar4, b));
                    TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
                    tL_messages_getWebPage.url = j8dVar4.d;
                    tL_messages_getWebPage.hash = 0;
                    j8dVar4.k = ConnectionsManager.getInstance(j8dVar4.a).sendRequest(tL_messages_getWebPage, new rv9(j8dVar4, (byte) 28));
                }
                return mVar.F;
            }
            if (j8dVar != null) {
                j8dVar.a();
                j8d j8dVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = j8dVar5.j;
                if (tL_webPage2 != null) {
                    l8d.o(tL_webPage2);
                    j8dVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            j8d j8dVar6 = mVar.F;
            if (j8dVar6 != null) {
                j8dVar6.a();
                j8d j8dVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = j8dVar7.j;
                if (tL_webPage3 != null) {
                    l8d.o(tL_webPage3);
                    j8dVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = hp2.f(this.b0, this.x, this.E);
        pe0 pe0Var = this.N;
        pe0Var.a(f2);
        pe0Var.b(hp2.f(this.b0, this.x, this.E));
        this.M.invalidate();
        o oVar = this.C0;
        ib ibVar = oVar.j0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.u();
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
                int i2 = doa.l0;
                if (i != i2) {
                    this.d0 = i2;
                    gu0Var.setHint(fi6.a0(null, null, 2131754344, v4a.a().a));
                }
            }
            gu0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new v3d(this, (byte) 4));
            this.x0.addListener(new eaa((byte) 17, this, z));
            this.x0.setInterpolator(f73.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new o7d(this, b));
            bm.g3(new o7d(this, b), this.a0 ? 100L : 0L);
        }
        ib ibVar = this.C0.j0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // u7d, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

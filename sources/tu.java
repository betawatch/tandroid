// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tu extends pbd {
    public final /* synthetic */ o C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(o oVar, Activity activity) {
        super(activity);
        this.C0 = oVar;
    }

    @Override // pbd
    public final bcd getInstantViewLoader() {
        byte b = 0;
        m mVar = this.C0.v0[0];
        if (mVar.e()) {
            qw0 webView = mVar.getWebView();
            bcd bcdVar = mVar.F;
            if (webView != null) {
                if (bcdVar != null && (bcdVar.f != mVar.getWebView().b || mVar.F.e != mVar.getWebView().getProgress())) {
                    mVar.F.d(mVar.getWebView());
                    return mVar.F;
                }
                if (mVar.F != null && TextUtils.equals(mVar.getWebView().getUrl(), mVar.F.d)) {
                    return mVar.F;
                }
                bcd bcdVar2 = mVar.F;
                if (bcdVar2 != null) {
                    bcdVar2.a();
                    bcd bcdVar3 = mVar.F;
                    TLRPC.TL_webPage tL_webPage = bcdVar3.j;
                    if (tL_webPage != null) {
                        dcd.o(tL_webPage);
                        bcdVar3.j = null;
                    }
                    mVar.F = null;
                }
                bcd bcdVar4 = new bcd(mVar.M.Y);
                mVar.F = bcdVar4;
                qw0 webView2 = mVar.getWebView();
                if (!bcdVar4.b) {
                    bcdVar4.b = true;
                    bcdVar4.d = webView2.getUrl();
                    bcdVar4.e = webView2.getProgress();
                    bcdVar4.f = webView2.b;
                    bcdVar4.l = dcd.e(webView2, new acd(bcdVar4, b));
                    TLMethod_messages_getWebPage tLMethod_messages_getWebPage = new TLMethod_messages_getWebPage();
                    tLMethod_messages_getWebPage.url = bcdVar4.d;
                    tLMethod_messages_getWebPage.hash = 0;
                    bcdVar4.k = ConnectionsManager.getInstance(bcdVar4.a).sendRequest(tLMethod_messages_getWebPage, new mca(bcdVar4, (byte) 28));
                }
                return mVar.F;
            }
            if (bcdVar != null) {
                bcdVar.a();
                bcd bcdVar5 = mVar.F;
                TLRPC.TL_webPage tL_webPage2 = bcdVar5.j;
                if (tL_webPage2 != null) {
                    dcd.o(tL_webPage2);
                    bcdVar5.j = null;
                }
                mVar.F = null;
            }
        } else {
            bcd bcdVar6 = mVar.F;
            if (bcdVar6 != null) {
                bcdVar6.a();
                bcd bcdVar7 = mVar.F;
                TLRPC.TL_webPage tL_webPage3 = bcdVar7.j;
                if (tL_webPage3 != null) {
                    dcd.o(tL_webPage3);
                    bcdVar7.j = null;
                }
                mVar.F = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = fp2.f(this.b0, this.x, this.E);
        pe0 pe0Var = this.N;
        pe0Var.a(f2);
        pe0Var.b(fp2.f(this.b0, this.x, this.E));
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
            cu0 cu0Var = this.c0;
            if (z) {
                int i = this.d0;
                int i2 = hqa.k0;
                if (i != i2) {
                    this.d0 = i2;
                    cu0Var.setHint(wi6.a0(null, null, 2131754344, x6a.a().a));
                }
            }
            cu0Var.setVisibility(0);
            this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new p7d(this, (byte) 4));
            this.x0.addListener(new uma((byte) 16, this, z));
            this.x0.setInterpolator(a73.h);
            this.x0.setDuration(360L);
            this.x0.start();
            bm.r(new jbd(this, b));
            bm.h3(new jbd(this, b), this.a0 ? 100L : 0L);
        }
        ib ibVar = this.C0.j0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // pbd, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.C0.j0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

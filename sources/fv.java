// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fv extends uuf {
    public final /* synthetic */ l F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override // uuf
    public final hvf getInstantViewLoader() {
        byte b = 0;
        k kVar = this.F0.y0[0];
        if (kVar.e()) {
            cx0 webView = kVar.getWebView();
            hvf hvfVar = kVar.I;
            if (webView != null) {
                if (hvfVar != null && (hvfVar.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                    kVar.I.d(kVar.getWebView());
                    return kVar.I;
                }
                if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                    return kVar.I;
                }
                hvf hvfVar2 = kVar.I;
                if (hvfVar2 != null) {
                    hvfVar2.a();
                    hvf hvfVar3 = kVar.I;
                    k2d k2dVar = hvfVar3.j;
                    if (k2dVar != null) {
                        jvf.o(k2dVar);
                        hvfVar3.j = null;
                    }
                    kVar.I = null;
                }
                hvf hvfVar4 = new hvf(kVar.P.b0);
                kVar.I = hvfVar4;
                cx0 webView2 = kVar.getWebView();
                if (!hvfVar4.b) {
                    hvfVar4.b = true;
                    hvfVar4.d = webView2.getUrl();
                    hvfVar4.e = webView2.getProgress();
                    hvfVar4.f = webView2.b;
                    hvfVar4.l = jvf.e(webView2, new fvf(hvfVar4, b));
                    q0e q0eVar = new q0e();
                    q0eVar.url = hvfVar4.d;
                    q0eVar.hash = 0;
                    hvfVar4.k = ConnectionsManager.getInstance(hvfVar4.a).sendRequest(q0eVar, new kpa(hvfVar4, (byte) 26));
                }
                return kVar.I;
            }
            if (hvfVar != null) {
                hvfVar.a();
                hvf hvfVar5 = kVar.I;
                k2d k2dVar2 = hvfVar5.j;
                if (k2dVar2 != null) {
                    jvf.o(k2dVar2);
                    hvfVar5.j = null;
                }
                kVar.I = null;
            }
        } else {
            hvf hvfVar6 = kVar.I;
            if (hvfVar6 != null) {
                hvfVar6.a();
                hvf hvfVar7 = kVar.I;
                k2d k2dVar3 = hvfVar7.j;
                if (k2dVar3 != null) {
                    jvf.o(k2dVar3);
                    hvfVar7.j = null;
                }
                kVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = ro2.f(this.e0, this.x, this.H);
        ff0 ff0Var = this.Q;
        ff0Var.a(f2);
        ff0Var.b(ro2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        l lVar = this.F0;
        gb gbVar = lVar.m0;
        if (gbVar != null) {
            gbVar.setOpenProgress(f);
        }
        ay ayVar = lVar.O;
        if (ayVar != null) {
            ayVar.u();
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
            wc wcVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = fna.k0;
                if (i != i2) {
                    this.g0 = i2;
                    wcVar.setHint(ki6.a0(null, null, 2131754344, f4a.a().a));
                }
            }
            wcVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new spf(this, (byte) 7));
            this.A0.addListener(new bpa(this, z, (byte) 15));
            this.A0.setInterpolator(h63.h);
            this.A0.setDuration(360L);
            this.A0.start();
            nm.r(new ouf(this, b));
            nm.i3(new ouf(this, b), this.d0 ? 100L : 0L);
        }
        gb gbVar = this.F0.m0;
        if (gbVar != null) {
            gbVar.setOpened(z);
        }
    }

    @Override // uuf, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

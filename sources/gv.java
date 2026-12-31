// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class gv extends j6g {
    public final /* synthetic */ l F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override // j6g
    public final v6g getInstantViewLoader() {
        byte b = 0;
        k kVar = this.F0.y0[0];
        if (kVar.e()) {
            sw0 webView = kVar.getWebView();
            v6g v6gVar = kVar.I;
            if (webView != null) {
                if (v6gVar != null && (v6gVar.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                    kVar.I.d(kVar.getWebView());
                    return kVar.I;
                }
                if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                    return kVar.I;
                }
                v6g v6gVar2 = kVar.I;
                if (v6gVar2 != null) {
                    v6gVar2.a();
                    v6g v6gVar3 = kVar.I;
                    edd eddVar = v6gVar3.j;
                    if (eddVar != null) {
                        x6g.o(eddVar);
                        v6gVar3.j = null;
                    }
                    kVar.I = null;
                }
                v6g v6gVar4 = new v6g(kVar.P.b0);
                kVar.I = v6gVar4;
                sw0 webView2 = kVar.getWebView();
                if (!v6gVar4.b) {
                    v6gVar4.b = true;
                    v6gVar4.d = webView2.getUrl();
                    v6gVar4.e = webView2.getProgress();
                    v6gVar4.f = webView2.b;
                    v6gVar4.l = x6g.e(webView2, new u6g(v6gVar4, b));
                    oce oceVar = new oce();
                    oceVar.url = v6gVar4.d;
                    oceVar.hash = 0;
                    v6gVar4.k = ConnectionsManager.getInstance(v6gVar4.a).sendRequest(oceVar, new oka(v6gVar4, (byte) 26));
                }
                return kVar.I;
            }
            if (v6gVar != null) {
                v6gVar.a();
                v6g v6gVar5 = kVar.I;
                edd eddVar2 = v6gVar5.j;
                if (eddVar2 != null) {
                    x6g.o(eddVar2);
                    v6gVar5.j = null;
                }
                kVar.I = null;
            }
        } else {
            v6g v6gVar6 = kVar.I;
            if (v6gVar6 != null) {
                v6gVar6.a();
                v6g v6gVar7 = kVar.I;
                edd eddVar3 = v6gVar7.j;
                if (eddVar3 != null) {
                    x6g.o(eddVar3);
                    v6gVar7.j = null;
                }
                kVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = en2.f(this.e0, this.x, this.H);
        ze0 ze0Var = this.Q;
        ze0Var.a(f2);
        ze0Var.b(en2.f(this.e0, this.x, this.H));
        this.P.invalidate();
        l lVar = this.F0;
        ib ibVar = lVar.m0;
        if (ibVar != null) {
            ibVar.setOpenProgress(f);
        }
        wx wxVar = lVar.O;
        if (wxVar != null) {
            wxVar.u();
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
            yc ycVar = this.f0;
            if (z) {
                int i = this.g0;
                int i2 = oia.k0;
                if (i != i2) {
                    this.g0 = i2;
                    ycVar.setHint(rf6.a0(null, null, 2131754344, c0a.a().a));
                }
            }
            ycVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new m1g(this, (byte) 7));
            this.A0.addListener(new gka(this, z, (byte) 15));
            this.A0.setInterpolator(t43.h);
            this.A0.setDuration(360L);
            this.A0.start();
            pm.r(new d6g(this, b));
            pm.i3(new d6g(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // j6g, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fv extends ryf {
    public final /* synthetic */ l F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override // ryf
    public final dzf getInstantViewLoader() {
        byte b = 0;
        k kVar = this.F0.y0[0];
        if (kVar.e()) {
            dx0 webView = kVar.getWebView();
            dzf dzfVar = kVar.I;
            if (webView != null) {
                if (dzfVar != null && (dzfVar.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                    kVar.I.d(kVar.getWebView());
                    return kVar.I;
                }
                if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                    return kVar.I;
                }
                dzf dzfVar2 = kVar.I;
                if (dzfVar2 != null) {
                    dzfVar2.a();
                    dzf dzfVar3 = kVar.I;
                    e5d e5dVar = dzfVar3.j;
                    if (e5dVar != null) {
                        fzf.o(e5dVar);
                        dzfVar3.j = null;
                    }
                    kVar.I = null;
                }
                dzf dzfVar4 = new dzf(kVar.P.b0);
                kVar.I = dzfVar4;
                dx0 webView2 = kVar.getWebView();
                if (!dzfVar4.b) {
                    dzfVar4.b = true;
                    dzfVar4.d = webView2.getUrl();
                    dzfVar4.e = webView2.getProgress();
                    dzfVar4.f = webView2.b;
                    dzfVar4.l = fzf.e(webView2, new czf(dzfVar4, b));
                    n3e n3eVar = new n3e();
                    n3eVar.url = dzfVar4.d;
                    n3eVar.hash = 0;
                    dzfVar4.k = ConnectionsManager.getInstance(dzfVar4.a).sendRequest(n3eVar, new dra(dzfVar4, (byte) 26));
                }
                return kVar.I;
            }
            if (dzfVar != null) {
                dzfVar.a();
                dzf dzfVar5 = kVar.I;
                e5d e5dVar2 = dzfVar5.j;
                if (e5dVar2 != null) {
                    fzf.o(e5dVar2);
                    dzfVar5.j = null;
                }
                kVar.I = null;
            }
        } else {
            dzf dzfVar6 = kVar.I;
            if (dzfVar6 != null) {
                dzfVar6.a();
                dzf dzfVar7 = kVar.I;
                e5d e5dVar3 = dzfVar7.j;
                if (e5dVar3 != null) {
                    fzf.o(e5dVar3);
                    dzfVar7.j = null;
                }
                kVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = so2.f(this.e0, this.x, this.H);
        ff0 ff0Var = this.Q;
        ff0Var.a(f2);
        ff0Var.b(so2.f(this.e0, this.x, this.H));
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
                int i2 = apa.k0;
                if (i != i2) {
                    this.g0 = i2;
                    wcVar.setHint(fj6.a0(null, null, 2131754344, a6a.a().a));
                }
            }
            wcVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new mtf(this, (byte) 7));
            this.A0.addListener(new uqa(this, z, (byte) 15));
            this.A0.setInterpolator(i63.h);
            this.A0.setDuration(360L);
            this.A0.start();
            nm.r(new lyf(this, b));
            nm.i3(new lyf(this, b), this.d0 ? 100L : 0L);
        }
        gb gbVar = this.F0.m0;
        if (gbVar != null) {
            gbVar.setOpened(z);
        }
    }

    @Override // ryf, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

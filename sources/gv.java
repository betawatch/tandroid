// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class gv extends f6g {
    public final /* synthetic */ l F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv(l lVar, Activity activity) {
        super(activity);
        this.F0 = lVar;
    }

    @Override // f6g
    public final r6g getInstantViewLoader() {
        byte b = 0;
        k kVar = this.F0.y0[0];
        if (kVar.e()) {
            ow0 webView = kVar.getWebView();
            r6g r6gVar = kVar.I;
            if (webView != null) {
                if (r6gVar != null && (r6gVar.f != kVar.getWebView().b || kVar.I.e != kVar.getWebView().getProgress())) {
                    kVar.I.d(kVar.getWebView());
                    return kVar.I;
                }
                if (kVar.I != null && TextUtils.equals(kVar.getWebView().getUrl(), kVar.I.d)) {
                    return kVar.I;
                }
                r6g r6gVar2 = kVar.I;
                if (r6gVar2 != null) {
                    r6gVar2.a();
                    r6g r6gVar3 = kVar.I;
                    hdd hddVar = r6gVar3.j;
                    if (hddVar != null) {
                        t6g.o(hddVar);
                        r6gVar3.j = null;
                    }
                    kVar.I = null;
                }
                r6g r6gVar4 = new r6g(kVar.P.b0);
                kVar.I = r6gVar4;
                ow0 webView2 = kVar.getWebView();
                if (!r6gVar4.b) {
                    r6gVar4.b = true;
                    r6gVar4.d = webView2.getUrl();
                    r6gVar4.e = webView2.getProgress();
                    r6gVar4.f = webView2.b;
                    r6gVar4.l = t6g.e(webView2, new q6g(r6gVar4, b));
                    uce uceVar = new uce();
                    uceVar.url = r6gVar4.d;
                    uceVar.hash = 0;
                    r6gVar4.k = ConnectionsManager.getInstance(r6gVar4.a).sendRequest(uceVar, new xfa(r6gVar4, (byte) 26));
                }
                return kVar.I;
            }
            if (r6gVar != null) {
                r6gVar.a();
                r6g r6gVar5 = kVar.I;
                hdd hddVar2 = r6gVar5.j;
                if (hddVar2 != null) {
                    t6g.o(hddVar2);
                    r6gVar5.j = null;
                }
                kVar.I = null;
            }
        } else {
            r6g r6gVar6 = kVar.I;
            if (r6gVar6 != null) {
                r6gVar6.a();
                r6g r6gVar7 = kVar.I;
                hdd hddVar3 = r6gVar7.j;
                if (hddVar3 != null) {
                    t6g.o(hddVar3);
                    r6gVar7.j = null;
                }
                kVar.I = null;
                return null;
            }
        }
        return null;
    }

    public final void j(float f) {
        int f2 = im2.f(this.e0, this.x, this.H);
        ye0 ye0Var = this.Q;
        ye0Var.a(f2);
        ye0Var.b(im2.f(this.e0, this.x, this.H));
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
                int i2 = yda.k0;
                if (i != i2) {
                    this.g0 = i2;
                    ycVar.setHint(md6.a0(null, null, 2131754344, sv9.a().a));
                }
            }
            ycVar.setVisibility(0);
            this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z ? 1.0f : 0.0f);
            this.A0 = ofFloat;
            ofFloat.addUpdateListener(new i1g(this, (byte) 7));
            this.A0.addListener(new qfa(this, z, (byte) 15));
            this.A0.setInterpolator(q33.h);
            this.A0.setDuration(360L);
            this.A0.start();
            pm.r(new z5g(this, b));
            pm.i3(new z5g(this, b), this.d0 ? 100L : 0L);
        }
        ib ibVar = this.F0.m0;
        if (ibVar != null) {
            ibVar.setOpened(z);
        }
    }

    @Override // f6g, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ((ViewGroup.MarginLayoutParams) this.F0.m0.getLayoutParams()).topMargin = getMeasuredHeight();
    }
}

package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j extends hx0 {
    public final /* synthetic */ k X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = kVar;
    }

    @Override // hx0
    public final void B(boolean z, String str) {
        k kVar = this.X0;
        if (z) {
            if (kVar.r == null) {
                rx rxVar = kVar.e;
                lx lxVar = new lx(kVar.getContext());
                kVar.r = lxVar;
                rxVar.addView(lxVar, euh.c(-1.0f, -1));
                kVar.r.h.setOnClickListener(new j1(kVar, (byte) 13));
                nm.Y3(kVar.r, kVar.n, 1.0f, true, false);
            }
            lx lxVar2 = kVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = lxVar2.e;
            lxVar2.d.setText(fj6.M0(2131742233, null));
            String r = hx0.r(url);
            textView.setText(oz3.m(nm.X2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? fj6.M0(2131742236, null) : fj6.a0(null, null, 2131742234, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lxVar2.f.setText(str);
            lx lxVar3 = kVar.r;
            int i = yle.yl;
            lxVar3.b(nm.B(yle.v0(null, i, false)) <= 0.721f, false);
            ane.h(i, null, kVar.r);
        }
        lx lxVar4 = kVar.r;
        kVar.n = z;
        nm.Y3(lxVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // hx0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // hx0
    public final void G(boolean z, boolean z2) {
        k kVar = this.X0;
        kVar.s = !z;
        kVar.w = !z2;
        l lVar = kVar.P;
        lVar.g0(true);
        if (kVar == lVar.y0[0]) {
            fv fvVar = lVar.l0;
            if (fvVar.d0 || fvVar.a0) {
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                return;
            }
            if (lVar.G() || lVar.h0.size() > 1) {
                lVar.l0.Q.c(true, (kVar.s || lVar.h0.size() > 1) ? 0.0f : 1.0f);
                lVar.l0.setBackButtonCached(kVar.s || lVar.h0.size() > 1);
                lVar.l0.T.a();
            } else {
                lVar.l0.setBackButtonCached(false);
                lVar.l0.T.a();
            }
            lVar.l0.setHasForward(kVar.w);
            fv fvVar2 = lVar.l0;
            k kVar2 = lVar.y0[0];
            fvVar2.setIsTonsite(kVar2 != null && kVar2.d());
            fv fvVar3 = lVar.l0;
            k kVar3 = lVar.y0[0];
            fvVar3.setIsLocal(kVar3 != null && kVar3.c());
        }
    }

    @Override // hx0
    public final void H(dx0 dx0Var) {
        this.X0.e.setWebView(dx0Var);
    }

    @Override // hx0
    public final void S(String str, boolean z) {
        dzf dzfVar;
        k kVar = this.X0;
        l lVar = kVar.P;
        if (lVar.l0 != null && kVar == lVar.y0[0] && (dzfVar = kVar.I) != null && dzfVar.b() == null) {
            kVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

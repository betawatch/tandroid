package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j extends ww0 {
    public final /* synthetic */ k X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = kVar;
    }

    @Override // ww0
    public final void B(boolean z, String str) {
        k kVar = this.X0;
        if (z) {
            if (kVar.r == null) {
                nx nxVar = kVar.e;
                hx hxVar = new hx(kVar.getContext());
                kVar.r = hxVar;
                nxVar.addView(hxVar, g2i.c(-1.0f, -1));
                kVar.r.h.setOnClickListener(new j1(kVar, (byte) 13));
                pm.Y3(kVar.r, kVar.n, 1.0f, true, false);
            }
            hx hxVar2 = kVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = hxVar2.e;
            hxVar2.d.setText(rf6.M0(2131742231, null));
            String r = ww0.r(url);
            textView.setText(wx3.m(pm.X2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? rf6.M0(2131742234, null) : rf6.a0(null, null, 2131742232, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            hxVar2.f.setText(str);
            hx hxVar3 = kVar.r;
            int i = ave.yl;
            hxVar3.b(pm.B(ave.v0(null, i, false)) <= 0.721f, false);
            bwe.h(i, null, kVar.r);
        }
        hx hxVar4 = kVar.r;
        kVar.n = z;
        pm.Y3(hxVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // ww0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // ww0
    public final void G(boolean z, boolean z2) {
        k kVar = this.X0;
        kVar.s = !z;
        kVar.w = !z2;
        l lVar = kVar.P;
        lVar.g0(true);
        if (kVar == lVar.y0[0]) {
            gv gvVar = lVar.l0;
            if (gvVar.d0 || gvVar.a0) {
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
            gv gvVar2 = lVar.l0;
            k kVar2 = lVar.y0[0];
            gvVar2.setIsTonsite(kVar2 != null && kVar2.d());
            gv gvVar3 = lVar.l0;
            k kVar3 = lVar.y0[0];
            gvVar3.setIsLocal(kVar3 != null && kVar3.c());
        }
    }

    @Override // ww0
    public final void H(sw0 sw0Var) {
        this.X0.e.setWebView(sw0Var);
    }

    @Override // ww0
    public final void S(String str, boolean z) {
        v6g v6gVar;
        k kVar = this.X0;
        l lVar = kVar.P;
        if (lVar.l0 != null && kVar == lVar.y0[0] && (v6gVar = kVar.I) != null && v6gVar.b() == null) {
            kVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

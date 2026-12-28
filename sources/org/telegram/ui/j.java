package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                rxVar.addView(lxVar, nqh.c(-1.0f, -1));
                kVar.r.h.setOnClickListener(new j1(kVar, (byte) 13));
                nm.Y3(kVar.r, kVar.n, 1.0f, true, false);
            }
            lx lxVar2 = kVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = lxVar2.e;
            lxVar2.d.setText(ki6.M0(2131742268, null));
            String r = hx0.r(url);
            textView.setText(nz3.m(nm.X2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? ki6.M0(2131742271, null) : ki6.a0(null, null, 2131742269, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            lxVar2.f.setText(str);
            lx lxVar3 = kVar.r;
            int i = aje.yl;
            lxVar3.b(nm.B(aje.v0(null, i, false)) <= 0.721f, false);
            cke.h(i, null, kVar.r);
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
    public final void H(cx0 cx0Var) {
        this.X0.e.setWebView(cx0Var);
    }

    @Override // hx0
    public final void S(String str, boolean z) {
        hvf hvfVar;
        k kVar = this.X0;
        l lVar = kVar.P;
        if (lVar.l0 != null && kVar == lVar.y0[0] && (hvfVar = kVar.I) != null && hvfVar.b() == null) {
            kVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

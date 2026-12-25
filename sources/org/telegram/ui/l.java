package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l extends ly0 {
    public final /* synthetic */ m X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = mVar;
    }

    @Override // ly0
    public final void B(boolean z, String str) {
        m mVar = this.X0;
        if (z) {
            if (mVar.r == null) {
                iy iyVar = mVar.e;
                cy cyVar = new cy(mVar.getContext());
                mVar.r = cyVar;
                iyVar.addView(cyVar, eff.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 13));
                cn.X3(mVar.r, mVar.n, 1.0f, true, false);
            }
            cy cyVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = cyVar2.e;
            cyVar2.d.setText(uo6.M0(2131742268, null));
            String r = ly0.r(url);
            textView.setText(s24.m(cn.W2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? uo6.M0(2131742271, null) : uo6.a0(null, null, 2131742269, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cyVar2.f.setText(str);
            cy cyVar3 = mVar.r;
            int i = d7c.yl;
            cyVar3.b(cn.B(d7c.v0(null, i, false)) <= 0.721f, false);
            f8c.h(i, null, mVar.r);
        }
        cy cyVar4 = mVar.r;
        mVar.n = z;
        cn.X3(cyVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // ly0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // ly0
    public final void G(boolean z, boolean z2) {
        m mVar = this.X0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.P;
        oVar.g0(true);
        if (mVar == oVar.y0[0]) {
            vv vvVar = oVar.l0;
            if (vvVar.d0 || vvVar.a0) {
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                return;
            }
            if (oVar.G() || oVar.h0.size() > 1) {
                oVar.l0.Q.c(true, (mVar.s || oVar.h0.size() > 1) ? 0.0f : 1.0f);
                oVar.l0.setBackButtonCached(mVar.s || oVar.h0.size() > 1);
                oVar.l0.T.a();
            } else {
                oVar.l0.setBackButtonCached(false);
                oVar.l0.T.a();
            }
            oVar.l0.setHasForward(mVar.w);
            vv vvVar2 = oVar.l0;
            m mVar2 = oVar.y0[0];
            vvVar2.setIsTonsite(mVar2 != null && mVar2.d());
            vv vvVar3 = oVar.l0;
            m mVar3 = oVar.y0[0];
            vvVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // ly0
    public final void H(gy0 gy0Var) {
        this.X0.e.setWebView(gy0Var);
    }

    @Override // ly0
    public final void S(String str, boolean z) {
        hkd hkdVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (hkdVar = mVar.I) != null && hkdVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

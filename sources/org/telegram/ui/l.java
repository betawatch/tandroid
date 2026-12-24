package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l extends my0 {
    public final /* synthetic */ m X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = mVar;
    }

    @Override // my0
    public final void B(boolean z, String str) {
        m mVar = this.X0;
        if (z) {
            if (mVar.r == null) {
                iy iyVar = mVar.e;
                cy cyVar = new cy(mVar.getContext());
                mVar.r = cyVar;
                iyVar.addView(cyVar, mgf.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 13));
                cn.X3(mVar.r, mVar.n, 1.0f, true, false);
            }
            cy cyVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = cyVar2.e;
            cyVar2.d.setText(xo6.M0(2131742265, null));
            String r = my0.r(url);
            textView.setText(u24.m(cn.W2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? xo6.M0(2131742268, null) : xo6.a0(null, null, 2131742266, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cyVar2.f.setText(str);
            cy cyVar3 = mVar.r;
            int i = l8c.yl;
            cyVar3.b(cn.B(l8c.v0(null, i, false)) <= 0.721f, false);
            n9c.h(i, null, mVar.r);
        }
        cy cyVar4 = mVar.r;
        mVar.n = z;
        cn.X3(cyVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // my0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // my0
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

    @Override // my0
    public final void H(hy0 hy0Var) {
        this.X0.e.setWebView(hy0Var);
    }

    @Override // my0
    public final void S(String str, boolean z) {
        qld qldVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (qldVar = mVar.I) != null && qldVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

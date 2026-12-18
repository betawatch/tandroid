package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l extends nx0 {
    public final /* synthetic */ m X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = mVar;
    }

    @Override // nx0
    public final void B(boolean z, String str) {
        m mVar = this.X0;
        if (z) {
            if (mVar.r == null) {
                hx hxVar = mVar.e;
                bx bxVar = new bx(mVar.getContext());
                mVar.r = bxVar;
                hxVar.addView(bxVar, zdf.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 12));
                cm.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            bx bxVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = bxVar2.e;
            bxVar2.d.setText(on6.M0(2131742341, null));
            String r = nx0.r(url);
            textView.setText(m14.m(cm.V2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? on6.M0(2131742344, null) : on6.a0(null, null, 2131742342, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bxVar2.f.setText(str);
            bx bxVar3 = mVar.r;
            int i = j6c.yl;
            bxVar3.b(cm.B(j6c.v0(null, i, false)) <= 0.721f, false);
            m7c.h(i, null, mVar.r);
        }
        bx bxVar4 = mVar.r;
        mVar.n = z;
        cm.W3(bxVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // nx0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // nx0
    public final void G(boolean z, boolean z2) {
        m mVar = this.X0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.P;
        oVar.g0(true);
        if (mVar == oVar.y0[0]) {
            vu vuVar = oVar.l0;
            if (vuVar.d0 || vuVar.a0) {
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
            vu vuVar2 = oVar.l0;
            m mVar2 = oVar.y0[0];
            vuVar2.setIsTonsite(mVar2 != null && mVar2.d());
            vu vuVar3 = oVar.l0;
            m mVar3 = oVar.y0[0];
            vuVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // nx0
    public final void H(ix0 ix0Var) {
        this.X0.e.setWebView(ix0Var);
    }

    @Override // nx0
    public final void S(String str, boolean z) {
        djd djdVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (djdVar = mVar.I) != null && djdVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

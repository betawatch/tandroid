package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l extends pw0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // pw0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                vw vwVar = mVar.e;
                pw pwVar = new pw(mVar.getContext());
                mVar.r = pwVar;
                vwVar.addView(pwVar, sye.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                pl.V3(mVar.r, mVar.n, 1.0f, true, false);
            }
            pw pwVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = pwVar2.e;
            pwVar2.d.setText(qf6.M0(2131742463, null));
            String r = pw0.r(url);
            textView.setText(tx3.m(pl.U2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? qf6.M0(2131742466, null) : qf6.a0(null, null, 2131742464, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            pwVar2.f.setText(str);
            pw pwVar3 = mVar.r;
            int i = wtb.Gl;
            pwVar3.b(pl.B(wtb.w0(null, i, false)) <= 0.721f, false);
            uub.h(i, null, mVar.r);
        }
        pw pwVar4 = mVar.r;
        mVar.n = z;
        pl.V3(pwVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // pw0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // pw0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            ju juVar = oVar.i0;
            if (juVar.a0 || juVar.U) {
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
            if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                return;
            }
            if (oVar.G() || oVar.e0.size() > 1) {
                oVar.i0.N.c(true, (mVar.s || oVar.e0.size() > 1) ? 0.0f : 1.0f);
                oVar.i0.setBackButtonCached(mVar.s || oVar.e0.size() > 1);
                oVar.i0.Q.a();
            } else {
                oVar.i0.setBackButtonCached(false);
                oVar.i0.Q.a();
            }
            oVar.i0.setHasForward(mVar.w);
            ju juVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            juVar2.setIsTonsite(mVar2 != null && mVar2.d());
            ju juVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            juVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // pw0
    public final void H(lw0 lw0Var) {
        this.U0.e.setWebView(lw0Var);
    }

    @Override // pw0
    public final void S(String str, boolean z) {
        h4d h4dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (h4dVar = mVar.F) != null && h4dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

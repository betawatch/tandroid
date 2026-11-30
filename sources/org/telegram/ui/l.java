package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l extends rv0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // rv0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                iw iwVar = mVar.e;
                cw cwVar = new cw(mVar.getContext());
                mVar.r = cwVar;
                iwVar.addView(cwVar, rwe.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                hl.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            cw cwVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = cwVar2.e;
            cwVar2.d.setText(xd6.M0(2131742472, null));
            String r = rv0.r(url);
            textView.setText(bw3.m(hl.T2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? xd6.M0(2131742475, null) : xd6.a0(null, null, 2131742473, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            cwVar2.f.setText(str);
            cw cwVar3 = mVar.r;
            int i = xrb.Gl;
            cwVar3.b(hl.B(xrb.w0(null, i, false)) <= 0.721f, false);
            vsb.h(i, null, mVar.r);
        }
        cw cwVar4 = mVar.r;
        mVar.n = z;
        hl.U3(cwVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // rv0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // rv0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            wt wtVar = oVar.i0;
            if (wtVar.a0 || wtVar.U) {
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
            wt wtVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            wtVar2.setIsTonsite(mVar2 != null && mVar2.d());
            wt wtVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            wtVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // rv0
    public final void H(nv0 nv0Var) {
        this.U0.e.setWebView(nv0Var);
    }

    @Override // rv0
    public final void S(String str, boolean z) {
        e2d e2dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (e2dVar = mVar.F) != null && e2dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l extends ow0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // ow0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                uw uwVar = mVar.e;
                ow owVar = new ow(mVar.getContext());
                mVar.r = owVar;
                uwVar.addView(owVar, tye.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                ol.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            ow owVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = owVar2.e;
            owVar2.d.setText(pf6.M0(2131742466, null));
            String r = ow0.r(url);
            textView.setText(sx3.m(ol.T2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? pf6.M0(2131742469, null) : pf6.a0(null, null, 2131742467, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            owVar2.f.setText(str);
            ow owVar3 = mVar.r;
            int i = xtb.Gl;
            owVar3.b(ol.B(xtb.w0(null, i, false)) <= 0.721f, false);
            vub.h(i, null, mVar.r);
        }
        ow owVar4 = mVar.r;
        mVar.n = z;
        ol.U3(owVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // ow0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // ow0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            iu iuVar = oVar.i0;
            if (iuVar.a0 || iuVar.U) {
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
            iu iuVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            iuVar2.setIsTonsite(mVar2 != null && mVar2.d());
            iu iuVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            iuVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // ow0
    public final void H(kw0 kw0Var) {
        this.U0.e.setWebView(kw0Var);
    }

    @Override // ow0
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

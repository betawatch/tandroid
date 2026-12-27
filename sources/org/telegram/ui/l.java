package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l extends hy0 {
    public final /* synthetic */ m X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.X0 = mVar;
    }

    @Override // hy0
    public final void B(boolean z, String str) {
        m mVar = this.X0;
        if (z) {
            if (mVar.r == null) {
                gy gyVar = mVar.e;
                zx zxVar = new zx(mVar.getContext());
                mVar.r = zxVar;
                gyVar.addView(zxVar, hyg.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new j1(mVar, (byte) 13));
                an.Y3(mVar.r, mVar.n, 1.0f, true, false);
            }
            zx zxVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = zxVar2.e;
            zxVar2.d.setText(oo6.M0(2131742268, null));
            String r = hy0.r(url);
            textView.setText(o24.m(an.X2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? oo6.M0(2131742271, null) : oo6.a0(null, null, 2131742269, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            zxVar2.f.setText(str);
            zx zxVar3 = mVar.r;
            int i = fqd.yl;
            zxVar3.b(an.B(fqd.v0(null, i, false)) <= 0.721f, false);
            hrd.h(i, null, mVar.r);
        }
        zx zxVar4 = mVar.r;
        mVar.n = z;
        an.Y3(zxVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // hy0
    public final void F() {
        this.X0.P.g0(true);
    }

    @Override // hy0
    public final void G(boolean z, boolean z2) {
        m mVar = this.X0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.P;
        oVar.g0(true);
        if (mVar == oVar.y0[0]) {
            tv tvVar = oVar.l0;
            if (tvVar.d0 || tvVar.a0) {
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
            tv tvVar2 = oVar.l0;
            m mVar2 = oVar.y0[0];
            tvVar2.setIsTonsite(mVar2 != null && mVar2.d());
            tv tvVar3 = oVar.l0;
            m mVar3 = oVar.y0[0];
            tvVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // hy0
    public final void H(cy0 cy0Var) {
        this.X0.e.setWebView(cy0Var);
    }

    @Override // hy0
    public final void S(String str, boolean z) {
        i3f i3fVar;
        m mVar = this.X0;
        o oVar = mVar.P;
        if (oVar.l0 != null && mVar == oVar.y0[0] && (i3fVar = mVar.I) != null && i3fVar.b() == null) {
            mVar.I.d(getWebView());
        }
        super.S(str, z);
    }
}

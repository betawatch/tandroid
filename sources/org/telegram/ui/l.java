package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l extends zw0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // zw0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                ex exVar = mVar.e;
                yw ywVar = new yw(mVar.getContext());
                mVar.r = ywVar;
                exVar.addView(ywVar, b1f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 12));
                am.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            yw ywVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = ywVar2.e;
            ywVar2.d.setText(jh6.M0(2131742399, null));
            String r = zw0.r(url);
            textView.setText(ay3.m(am.V2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? jh6.M0(2131742402, null) : jh6.a0(null, null, 2131742400, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            ywVar2.f.setText(str);
            yw ywVar3 = mVar.r;
            int i = jwb.El;
            ywVar3.b(am.B(jwb.x0(null, i, false)) <= 0.721f, false);
            hxb.h(i, null, mVar.r);
        }
        yw ywVar4 = mVar.r;
        mVar.n = z;
        am.W3(ywVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // zw0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // zw0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            su suVar = oVar.i0;
            if (suVar.a0 || suVar.U) {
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
            su suVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            suVar2.setIsTonsite(mVar2 != null && mVar2.d());
            su suVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            suVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // zw0
    public final void H(uw0 uw0Var) {
        this.U0.e.setWebView(uw0Var);
    }

    @Override // zw0
    public final void S(String str, boolean z) {
        n6d n6dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (n6dVar = mVar.F) != null && n6dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

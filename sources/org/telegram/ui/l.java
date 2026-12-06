package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l extends uw0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // uw0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                ax axVar = mVar.e;
                uw uwVar = new uw(mVar.getContext());
                mVar.r = uwVar;
                axVar.addView(uwVar, n0f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                ul.V3(mVar.r, mVar.n, 1.0f, true, false);
            }
            uw uwVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = uwVar2.e;
            uwVar2.d.setText(fg6.M0(2131742422, null));
            String r = uw0.r(url);
            textView.setText(yx3.m(ul.U2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? fg6.M0(2131742425, null) : fg6.a0(null, null, 2131742423, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            uwVar2.f.setText(str);
            uw uwVar3 = mVar.r;
            int i = svb.El;
            uwVar3.b(ul.B(svb.x0(null, i, false)) <= 0.721f, false);
            qwb.h(i, null, mVar.r);
        }
        uw uwVar4 = mVar.r;
        mVar.n = z;
        ul.V3(uwVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // uw0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // uw0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            ou ouVar = oVar.i0;
            if (ouVar.a0 || ouVar.U) {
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
            ou ouVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            ouVar2.setIsTonsite(mVar2 != null && mVar2.d());
            ou ouVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            ouVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // uw0
    public final void H(qw0 qw0Var) {
        this.U0.e.setWebView(qw0Var);
    }

    @Override // uw0
    public final void S(String str, boolean z) {
        d6d d6dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (d6dVar = mVar.F) != null && d6dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

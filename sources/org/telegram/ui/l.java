package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                fx fxVar = mVar.e;
                zw zwVar = new zw(mVar.getContext());
                mVar.r = zwVar;
                fxVar.addView(zwVar, j3f.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 12));
                bm.W3(mVar.r, mVar.n, 1.0f, true, false);
            }
            zw zwVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = zwVar2.e;
            zwVar2.d.setText(ii6.M0(2131742379, null));
            String r = zw0.r(url);
            textView.setText(ry3.m(bm.V2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? ii6.M0(2131742382, null) : ii6.a0(null, null, 2131742380, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            zwVar2.f.setText(str);
            zw zwVar3 = mVar.r;
            int i = eyb.yl;
            zwVar3.b(bm.B(eyb.v0(null, i, false)) <= 0.721f, false);
            gzb.h(i, null, mVar.r);
        }
        zw zwVar4 = mVar.r;
        mVar.n = z;
        bm.W3(zwVar4, z, 1.0f, true, false);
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
            tu tuVar = oVar.i0;
            if (tuVar.a0 || tuVar.U) {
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
            tu tuVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            tuVar2.setIsTonsite(mVar2 != null && mVar2.d());
            tu tuVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            tuVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // zw0
    public final void H(uw0 uw0Var) {
        this.U0.e.setWebView(uw0Var);
    }

    @Override // zw0
    public final void S(String str, boolean z) {
        u8d u8dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (u8dVar = mVar.F) != null && u8dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

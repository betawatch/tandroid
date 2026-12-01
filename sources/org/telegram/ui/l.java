package org.telegram.ui;

import android.content.Context;
import android.net.Uri;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l extends cw0 {
    public final /* synthetic */ m U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, int i) {
        super(i, null, context, false);
        this.U0 = mVar;
    }

    @Override // cw0
    public final void B(boolean z, String str) {
        m mVar = this.U0;
        if (z) {
            if (mVar.r == null) {
                hw hwVar = mVar.e;
                bw bwVar = new bw(mVar.getContext());
                mVar.r = bwVar;
                hwVar.addView(bwVar, vxe.c(-1.0f, -1));
                mVar.r.h.setOnClickListener(new k1(mVar, (byte) 11));
                gl.U3(mVar.r, mVar.n, 1.0f, true, false);
            }
            bw bwVar2 = mVar.r;
            String url = getWebView() != null ? getWebView().getUrl() : null;
            TextView textView = bwVar2.e;
            bwVar2.d.setText(ue6.M0(2131742470, null));
            String r = cw0.r(url);
            textView.setText(yw3.m(gl.T2((r == null || Uri.parse(r) == null || Uri.parse(r).getAuthority() == null) ? ue6.M0(2131742473, null) : ue6.a0(null, null, 2131742471, Uri.parse(r).getAuthority())), textView.getPaint().getFontMetricsInt(), false, null, 0));
            bwVar2.f.setText(str);
            bw bwVar3 = mVar.r;
            int i = etb.Gl;
            bwVar3.b(gl.B(etb.w0(null, i, false)) <= 0.721f, false);
            cub.h(i, null, mVar.r);
        }
        bw bwVar4 = mVar.r;
        mVar.n = z;
        gl.U3(bwVar4, z, 1.0f, true, false);
        invalidate();
    }

    @Override // cw0
    public final void F() {
        this.U0.M.g0(true);
    }

    @Override // cw0
    public final void G(boolean z, boolean z2) {
        m mVar = this.U0;
        mVar.s = !z;
        mVar.w = !z2;
        o oVar = mVar.M;
        oVar.g0(true);
        if (mVar == oVar.v0[0]) {
            vt vtVar = oVar.i0;
            if (vtVar.a0 || vtVar.U) {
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
            vt vtVar2 = oVar.i0;
            m mVar2 = oVar.v0[0];
            vtVar2.setIsTonsite(mVar2 != null && mVar2.d());
            vt vtVar3 = oVar.i0;
            m mVar3 = oVar.v0[0];
            vtVar3.setIsLocal(mVar3 != null && mVar3.c());
        }
    }

    @Override // cw0
    public final void H(yv0 yv0Var) {
        this.U0.e.setWebView(yv0Var);
    }

    @Override // cw0
    public final void S(String str, boolean z) {
        i3d i3dVar;
        m mVar = this.U0;
        o oVar = mVar.M;
        if (oVar.i0 != null && mVar == oVar.v0[0] && (i3dVar = mVar.F) != null && i3dVar.b() == null) {
            mVar.F.d(getWebView());
        }
        super.S(str, z);
    }
}

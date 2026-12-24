// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class a3a extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new a3a());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        TL_iv.RichText richText;
        b3a b3aVar = (b3a) view;
        nn0 nn0Var = (nn0) htcVar.H;
        z2a z2aVar = (z2a) htcVar.I;
        px9 px9Var = b3aVar.r;
        b3aVar.a = nn0Var;
        b3aVar.s = z2aVar;
        b3aVar.f(cn.M(16.0f), cn.M(1.0f), cn.M(16.0f), cn.M(8.0f));
        b3aVar.c(nn0Var);
        if (z2aVar != null) {
            richText = (TL_iv.RichText) ((iz9) z2aVar).a.x3.get(Long.valueOf(nn0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(px9Var.getText()).equals(y3a.l(richText))) {
            return;
        }
        px9Var.setTextSilently(u24.m(y3a.r(richText, null, true), px9Var.getPaint().getFontMetricsInt(), false, null, 0));
        px9Var.f();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new b3a(context, h8cVar);
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}

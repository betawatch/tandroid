// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class dp9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new dp9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        TL_iv.RichText richText;
        ep9 ep9Var = (ep9) view;
        mk0 mk0Var = (mk0) accVar.H;
        cp9 cp9Var = (cp9) accVar.I;
        tj9 tj9Var = ep9Var.r;
        ep9Var.a = mk0Var;
        ep9Var.s = cp9Var;
        ep9Var.f(hl.M(16.0f), hl.M(1.0f), hl.M(16.0f), hl.M(8.0f));
        ep9Var.c(mk0Var);
        if (cp9Var != null) {
            richText = (TL_iv.RichText) ((ll9) cp9Var).a.u3.get(Long.valueOf(mk0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(tj9Var.getText()).equals(cq9.l(richText))) {
            return;
        }
        tj9Var.setTextSilently(bw3.m(cq9.r(richText, null, true), tj9Var.getPaint().getFontMetricsInt(), false, null, 0));
        tj9Var.f();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ep9(context, trbVar);
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}

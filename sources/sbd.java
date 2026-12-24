// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class sbd extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new sbd());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        tbd tbdVar = (tbd) view;
        String str = ykcVar.o;
        String str2 = (String) ykcVar.m;
        long j = ykcVar.C;
        ImageView imageView = tbdVar.a;
        tbdVar.b.setText(str);
        jy0 jy0Var = tbdVar.c;
        jy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            jy0Var.setTranslationY(-bm.M(14.0f));
            jy0Var.setScaleX(1.3f);
            jy0Var.setScaleY(1.3f);
        } else {
            jy0Var.setTranslationY(0.0f);
            jy0Var.setScaleX(1.0f);
            jy0Var.setScaleY(1.0f);
        }
        tbdVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = tbdVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            tbdVar.d = null;
        }
        tbdVar.h = null;
        if (j != 0) {
            qm m = qm.m(znc.t0, j, null, 1);
            tbdVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(tbdVar.d);
        } else {
            ShapeDrawable Z = p0c.Z(bm.M(6.0f), p0c.p1(0.1f, p0c.v0(null, p0c.A6, false)));
            tbdVar.h = Z;
            jp2 jp2Var = new jp2(Z, new hn5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            jp2Var.h = M;
            jp2Var.n = M2;
            imageView.setImageDrawable(jp2Var);
        }
        tbdVar.f = z;
        tbdVar.invalidate();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new tbd(context);
    }
}

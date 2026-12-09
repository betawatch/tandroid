// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class n6d extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new n6d());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        o6d o6dVar = (o6d) view;
        String str = sgcVar.o;
        String str2 = (String) sgcVar.m;
        long j = sgcVar.C;
        ImageView imageView = o6dVar.a;
        o6dVar.b.setText(str);
        ny0 ny0Var = o6dVar.c;
        ny0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            ny0Var.setTranslationY(-bm.M(14.0f));
            ny0Var.setScaleX(1.3f);
            ny0Var.setScaleY(1.3f);
        } else {
            ny0Var.setTranslationY(0.0f);
            ny0Var.setScaleX(1.0f);
            ny0Var.setScaleY(1.0f);
        }
        o6dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = o6dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            o6dVar.d = null;
        }
        o6dVar.h = null;
        if (j != 0) {
            qm m = qm.m(njc.t0, j, null, 1);
            o6dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(o6dVar.d);
        } else {
            ShapeDrawable b0 = nwb.b0(bm.M(6.0f), nwb.r1(0.1f, nwb.x0(null, nwb.G6, false)));
            o6dVar.h = b0;
            zo2 zo2Var = new zo2(b0, new xl5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            imageView.setImageDrawable(zo2Var);
        }
        o6dVar.f = z;
        o6dVar.invalidate();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new o6d(context);
    }
}

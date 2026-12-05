// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class n5d extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new n5d());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        o5d o5dVar = (o5d) view;
        String str = rfcVar.o;
        String str2 = (String) rfcVar.m;
        long j = rfcVar.C;
        ImageView imageView = o5dVar.a;
        o5dVar.b.setText(str);
        dy0 dy0Var = o5dVar.c;
        dy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            dy0Var.setTranslationY(-pl.M(14.0f));
            dy0Var.setScaleX(1.3f);
            dy0Var.setScaleY(1.3f);
        } else {
            dy0Var.setTranslationY(0.0f);
            dy0Var.setScaleX(1.0f);
            dy0Var.setScaleY(1.0f);
        }
        o5dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        em emVar = o5dVar.d;
        if (emVar != null) {
            emVar.o(imageView);
            o5dVar.d = null;
        }
        o5dVar.h = null;
        if (j != 0) {
            em m = em.m(nic.t0, j, null, 1);
            o5dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(o5dVar.d);
        } else {
            ShapeDrawable b0 = lvb.b0(pl.M(6.0f), lvb.p1(0.1f, lvb.w0(null, lvb.G6, false)));
            o5dVar.h = b0;
            qo2 qo2Var = new qo2(b0, new nk5(charSequence));
            int M = pl.M(28.0f);
            int M2 = pl.M(28.0f);
            qo2Var.h = M;
            qo2Var.n = M2;
            imageView.setImageDrawable(qo2Var);
        }
        o5dVar.f = z;
        o5dVar.invalidate();
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new o5d(context);
    }
}

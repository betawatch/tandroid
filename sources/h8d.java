// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class h8d extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new h8d());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        i8d i8dVar = (i8d) view;
        String str = gicVar.o;
        String str2 = (String) gicVar.m;
        long j = gicVar.C;
        ImageView imageView = i8dVar.a;
        i8dVar.b.setText(str);
        ny0 ny0Var = i8dVar.c;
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
        i8dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = i8dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            i8dVar.d = null;
        }
        i8dVar.h = null;
        if (j != 0) {
            qm m = qm.m(dlc.t0, j, null, 1);
            i8dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(i8dVar.d);
        } else {
            ShapeDrawable Y = cyb.Y(bm.M(6.0f), cyb.p1(0.1f, cyb.v0(null, cyb.A6, false)));
            i8dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new tm5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        i8dVar.f = z;
        i8dVar.invalidate();
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new i8d(context);
    }
}

// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class k8d extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new k8d());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        l8d l8dVar = (l8d) view;
        String str = iicVar.o;
        String str2 = (String) iicVar.m;
        long j = iicVar.C;
        ImageView imageView = l8dVar.a;
        l8dVar.b.setText(str);
        ny0 ny0Var = l8dVar.c;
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
        l8dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = l8dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            l8dVar.d = null;
        }
        l8dVar.h = null;
        if (j != 0) {
            qm m = qm.m(glc.t0, j, null, 1);
            l8dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(l8dVar.d);
        } else {
            ShapeDrawable Y = eyb.Y(bm.M(6.0f), eyb.p1(0.1f, eyb.v0(null, eyb.A6, false)));
            l8dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new um5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        l8dVar.f = z;
        l8dVar.invalidate();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new l8d(context);
    }
}

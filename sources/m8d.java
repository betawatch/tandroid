// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class m8d extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new m8d());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        n8d n8dVar = (n8d) view;
        String str = kicVar.o;
        String str2 = (String) kicVar.m;
        long j = kicVar.C;
        ImageView imageView = n8dVar.a;
        n8dVar.b.setText(str);
        ny0 ny0Var = n8dVar.c;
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
        n8dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        qm qmVar = n8dVar.d;
        if (qmVar != null) {
            qmVar.o(imageView);
            n8dVar.d = null;
        }
        n8dVar.h = null;
        if (j != 0) {
            qm m = qm.m(ilc.t0, j, null, 1);
            n8dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(n8dVar.d);
        } else {
            ShapeDrawable Y = gyb.Y(bm.M(6.0f), gyb.p1(0.1f, gyb.v0(null, gyb.A6, false)));
            n8dVar.h = Y;
            lp2 lp2Var = new lp2(Y, new wm5(charSequence));
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            lp2Var.h = M;
            lp2Var.n = M2;
            imageView.setImageDrawable(lp2Var);
        }
        n8dVar.f = z;
        n8dVar.invalidate();
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new n8d(context);
    }
}

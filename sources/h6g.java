// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h6g extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new h6g());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        i6g i6gVar = (i6g) view;
        String str = zefVar.o;
        String str2 = (String) zefVar.m;
        long j = zefVar.C;
        ImageView imageView = i6gVar.a;
        i6gVar.b.setText(str);
        fy0 fy0Var = i6gVar.c;
        fy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            fy0Var.setTranslationY(-pm.M(14.0f));
            fy0Var.setScaleX(1.3f);
            fy0Var.setScaleY(1.3f);
        } else {
            fy0Var.setTranslationY(0.0f);
            fy0Var.setScaleX(1.0f);
            fy0Var.setScaleY(1.0f);
        }
        i6gVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        en enVar = i6gVar.d;
        if (enVar != null) {
            enVar.o(imageView);
            i6gVar.d = null;
        }
        i6gVar.h = null;
        if (j != 0) {
            en m = en.m(yhf.w0, j, null, 1);
            i6gVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(i6gVar.d);
        } else {
            ShapeDrawable Z = eve.Z(pm.M(6.0f), eve.q1(0.1f, eve.v0(null, eve.A6, false)));
            i6gVar.h = Z;
            mm2 mm2Var = new mm2(Z, new xh5(charSequence));
            int M = pm.M(28.0f);
            int M2 = pm.M(28.0f);
            mm2Var.h = M;
            mm2Var.n = M2;
            imageView.setImageDrawable(mm2Var);
        }
        i6gVar.f = z;
        i6gVar.invalidate();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new i6g(context);
    }
}

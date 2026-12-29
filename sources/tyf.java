// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tyf extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new tyf());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        uyf uyfVar = (uyf) view;
        String str = v6fVar.o;
        String str2 = (String) v6fVar.m;
        long j = v6fVar.C;
        ImageView imageView = uyfVar.a;
        uyfVar.b.setText(str);
        vy0 vy0Var = uyfVar.c;
        vy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            vy0Var.setTranslationY(-nm.M(14.0f));
            vy0Var.setScaleX(1.3f);
            vy0Var.setScaleY(1.3f);
        } else {
            vy0Var.setTranslationY(0.0f);
            vy0Var.setScaleX(1.0f);
            vy0Var.setScaleY(1.0f);
        }
        uyfVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        cn cnVar = uyfVar.d;
        if (cnVar != null) {
            cnVar.o(imageView);
            uyfVar.d = null;
        }
        uyfVar.h = null;
        if (j != 0) {
            cn m = cn.m(t9f.w0, j, null, 1);
            uyfVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(uyfVar.d);
        } else {
            ShapeDrawable Z = yle.Z(nm.M(6.0f), yle.q1(0.1f, yle.v0(null, yle.A6, false)));
            uyfVar.h = Z;
            wo2 wo2Var = new wo2(Z, new zm5(charSequence));
            int M = nm.M(28.0f);
            int M2 = nm.M(28.0f);
            wo2Var.h = M;
            wo2Var.n = M2;
            imageView.setImageDrawable(wo2Var);
        }
        uyfVar.f = z;
        uyfVar.invalidate();
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new uyf(context);
    }
}

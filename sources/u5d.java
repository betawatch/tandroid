// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class u5d extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new u5d());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        v5d v5dVar = (v5d) view;
        String str = yfcVar.o;
        String str2 = (String) yfcVar.m;
        long j = yfcVar.C;
        ImageView imageView = v5dVar.a;
        v5dVar.b.setText(str);
        iy0 iy0Var = v5dVar.c;
        iy0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            iy0Var.setTranslationY(-ul.M(14.0f));
            iy0Var.setScaleX(1.3f);
            iy0Var.setScaleY(1.3f);
        } else {
            iy0Var.setTranslationY(0.0f);
            iy0Var.setScaleX(1.0f);
            iy0Var.setScaleY(1.0f);
        }
        v5dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        jm jmVar = v5dVar.d;
        if (jmVar != null) {
            jmVar.o(imageView);
            v5dVar.d = null;
        }
        v5dVar.h = null;
        if (j != 0) {
            jm m = jm.m(uic.t0, j, null, 1);
            v5dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(v5dVar.d);
        } else {
            ShapeDrawable b0 = svb.b0(ul.M(6.0f), svb.r1(0.1f, svb.x0(null, svb.G6, false)));
            v5dVar.h = b0;
            uo2 uo2Var = new uo2(b0, new tk5(charSequence));
            int M = ul.M(28.0f);
            int M2 = ul.M(28.0f);
            uo2Var.h = M;
            uo2Var.n = M2;
            imageView.setImageDrawable(uo2Var);
        }
        v5dVar.f = z;
        v5dVar.invalidate();
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new v5d(context);
    }
}

// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class v1d extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new v1d());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        w1d w1dVar = (w1d) view;
        String str = accVar.o;
        String str2 = (String) accVar.m;
        long j = accVar.C;
        ImageView imageView = w1dVar.a;
        w1dVar.b.setText(str);
        fx0 fx0Var = w1dVar.c;
        fx0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            fx0Var.setTranslationY(-hl.M(14.0f));
            fx0Var.setScaleX(1.3f);
            fx0Var.setScaleY(1.3f);
        } else {
            fx0Var.setTranslationY(0.0f);
            fx0Var.setScaleX(1.0f);
            fx0Var.setScaleY(1.0f);
        }
        w1dVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        wl wlVar = w1dVar.d;
        if (wlVar != null) {
            wlVar.o(imageView);
            w1dVar.d = null;
        }
        w1dVar.h = null;
        if (j != 0) {
            wl m = wl.m(wec.t0, j, null, 1);
            w1dVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(w1dVar.d);
        } else {
            ShapeDrawable b0 = xrb.b0(hl.M(6.0f), xrb.p1(0.1f, xrb.w0(null, xrb.G6, false)));
            w1dVar.h = b0;
            jn2 jn2Var = new jn2(b0, new mi5(charSequence));
            int M = hl.M(28.0f);
            int M2 = hl.M(28.0f);
            jn2Var.h = M;
            jn2Var.n = M2;
            imageView.setImageDrawable(jn2Var);
        }
        w1dVar.f = z;
        w1dVar.invalidate();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new w1d(context);
    }
}

// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hld extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new hld());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ild ildVar = (ild) view;
        String str = htcVar.o;
        String str2 = (String) htcVar.m;
        long j = htcVar.C;
        ImageView imageView = ildVar.a;
        ildVar.b.setText(str);
        a01 a01Var = ildVar.c;
        a01Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            a01Var.setTranslationY(-cn.M(14.0f));
            a01Var.setScaleX(1.3f);
            a01Var.setScaleY(1.3f);
        } else {
            a01Var.setTranslationY(0.0f);
            a01Var.setScaleX(1.0f);
            a01Var.setScaleY(1.0f);
        }
        ildVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        rn rnVar = ildVar.d;
        if (rnVar != null) {
            rnVar.o(imageView);
            ildVar.d = null;
        }
        ildVar.h = null;
        if (j != 0) {
            rn m = rn.m(hwc.w0, j, null, 1);
            ildVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(ildVar.d);
        } else {
            ShapeDrawable Z = l8c.Z(cn.M(6.0f), l8c.q1(0.1f, l8c.v0(null, l8c.A6, false)));
            ildVar.h = Z;
            sr2 sr2Var = new sr2(Z, new vs5(charSequence));
            int M = cn.M(28.0f);
            int M2 = cn.M(28.0f);
            sr2Var.h = M;
            sr2Var.n = M2;
            imageView.setImageDrawable(sr2Var);
        }
        ildVar.f = z;
        ildVar.invalidate();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new ild(context);
    }
}

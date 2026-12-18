// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class sid extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new sid());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        tid tidVar = (tid) view;
        String str = zqcVar.o;
        String str2 = (String) zqcVar.m;
        long j = zqcVar.C;
        ImageView imageView = tidVar.a;
        tidVar.b.setText(str);
        bz0 bz0Var = tidVar.c;
        bz0Var.setText(str2);
        if (TextUtils.isEmpty(str)) {
            bz0Var.setTranslationY(-cm.M(14.0f));
            bz0Var.setScaleX(1.3f);
            bz0Var.setScaleY(1.3f);
        } else {
            bz0Var.setTranslationY(0.0f);
            bz0Var.setScaleX(1.0f);
            bz0Var.setScaleY(1.0f);
        }
        tidVar.e = str2;
        if (TextUtils.isEmpty(str)) {
            str = (str2.isEmpty() || TextUtils.isEmpty(str2)) ? "" : str2;
        }
        String charSequence = str.toString();
        rm rmVar = tidVar.d;
        if (rmVar != null) {
            rmVar.o(imageView);
            tidVar.d = null;
        }
        tidVar.h = null;
        if (j != 0) {
            rm m = rm.m(ztc.w0, j, null, 1);
            tidVar.d = m;
            m.b(imageView);
            imageView.setImageDrawable(tidVar.d);
        } else {
            ShapeDrawable Y = j6c.Y(cm.M(6.0f), j6c.p1(0.1f, j6c.v0(null, j6c.A6, false)));
            tidVar.h = Y;
            pq2 pq2Var = new pq2(Y, new or5(charSequence));
            int M = cm.M(28.0f);
            int M2 = cm.M(28.0f);
            pq2Var.h = M;
            pq2Var.n = M2;
            imageView.setImageDrawable(pq2Var);
        }
        tidVar.f = z;
        tidVar.invalidate();
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new tid(context);
    }
}

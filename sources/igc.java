// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class igc extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new igc());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        jgc jgcVar = (jgc) view;
        int i = hdcVar.k;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        boolean z2 = hdcVar.r;
        boolean z3 = hdcVar.s;
        int i2 = hdcVar.A;
        TextView textView = jgcVar.e;
        jgcVar.h = z2;
        jgcVar.n = z3;
        jgcVar.b.setImageResource(i);
        ImageView imageView = jgcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        jgcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = gl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        jgcVar.c.setPadding(0, M, 0, M);
        jgcVar.updateColors();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new jgc(context, atbVar);
    }
}

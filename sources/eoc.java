// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eoc extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new eoc());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        foc focVar = (foc) view;
        int i = ykcVar.k;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        boolean z2 = ykcVar.r;
        boolean z3 = ykcVar.s;
        int i2 = ykcVar.A;
        TextView textView = focVar.e;
        focVar.h = z2;
        focVar.n = z3;
        focVar.b.setImageResource(i);
        ImageView imageView = focVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        focVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        focVar.c.setPadding(0, M, 0, M);
        focVar.updateColors();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new foc(context, k0cVar);
    }
}

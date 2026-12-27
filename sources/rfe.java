// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rfe extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new rfe());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        sfe sfeVar = (sfe) view;
        int i = lceVar.k;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        boolean z2 = lceVar.r;
        boolean z3 = lceVar.s;
        int i2 = lceVar.A;
        TextView textView = sfeVar.e;
        sfeVar.h = z2;
        sfeVar.n = z3;
        sfeVar.b.setImageResource(i);
        ImageView imageView = sfeVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        sfeVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = an.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        sfeVar.c.setPadding(0, M, 0, M);
        sfeVar.updateColors();
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new sfe(context, krdVar);
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dif extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new dif());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        eif eifVar = (eif) view;
        int i = affVar.k;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        boolean z2 = affVar.r;
        boolean z3 = affVar.s;
        int i2 = affVar.A;
        TextView textView = eifVar.e;
        eifVar.h = z2;
        eifVar.n = z3;
        eifVar.b.setImageResource(i);
        ImageView imageView = eifVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        eifVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = pm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        eifVar.c.setPadding(0, M, 0, M);
        eifVar.updateColors();
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new eif(context, wueVar);
    }
}

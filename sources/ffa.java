// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ffa extends zef {
    static {
        zef.h(new ffa());
    }

    public static aff i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        aff M = aff.M(ffa.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        long j = affVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        gfa gfaVar = (gfa) view;
        int i3 = affVar.k;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        CharSequence charSequence3 = affVar.o;
        TextView textView = gfaVar.e;
        TextView textView2 = gfaVar.f;
        gfaVar.n = (i == 0 && i2 == 0) ? false : true;
        gfaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        gfaVar.b.b(i, i2);
        gfaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        gfaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        gfaVar.setValue(charSequence3);
        gfaVar.updateColors();
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new gfa(context, wueVar);
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cea extends sac {
    static {
        sac.h(new cea());
    }

    public static tac i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        tac K = tac.K(cea.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        long j = tacVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        dea deaVar = (dea) view;
        int i3 = tacVar.k;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        CharSequence charSequence3 = tacVar.o;
        TextView textView = deaVar.e;
        TextView textView2 = deaVar.f;
        deaVar.n = (i == 0 && i2 == 0) ? false : true;
        deaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        deaVar.b.b(i, i2);
        deaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        deaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        deaVar.setValue(charSequence3);
        deaVar.updateColors();
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new dea(context, kqbVar);
    }
}

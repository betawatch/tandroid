// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cha extends bec {
    static {
        bec.h(new cha());
    }

    public static cec i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        cec L = cec.L(cha.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        long j = cecVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        dha dhaVar = (dha) view;
        int i3 = cecVar.k;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        CharSequence charSequence3 = cecVar.o;
        TextView textView = dhaVar.e;
        TextView textView2 = dhaVar.f;
        dhaVar.n = (i == 0 && i2 == 0) ? false : true;
        dhaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? pl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? pl.M(2.0f) : 0.0f);
        dhaVar.b.b(i, i2);
        dhaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        dhaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        dhaVar.setValue(charSequence3);
        dhaVar.updateColors();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new dha(context, stbVar);
    }
}

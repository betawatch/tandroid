// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bha extends aec {
    static {
        aec.h(new bha());
    }

    public static bec i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        bec L = bec.L(bha.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        long j = becVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        cha chaVar = (cha) view;
        int i3 = becVar.k;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        CharSequence charSequence3 = becVar.o;
        TextView textView = chaVar.e;
        TextView textView2 = chaVar.f;
        chaVar.n = (i == 0 && i2 == 0) ? false : true;
        chaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? ol.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? ol.M(2.0f) : 0.0f);
        chaVar.b.b(i, i2);
        chaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        chaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        chaVar.setValue(charSequence3);
        chaVar.updateColors();
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new cha(context, rtbVar);
    }
}

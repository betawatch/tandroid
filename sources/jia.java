// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jia extends qfc {
    static {
        qfc.h(new jia());
    }

    public static rfc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        rfc L = rfc.L(jia.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        long j = rfcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        kia kiaVar = (kia) view;
        int i3 = rfcVar.k;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        TextView textView = kiaVar.e;
        TextView textView2 = kiaVar.f;
        kiaVar.n = (i == 0 && i2 == 0) ? false : true;
        kiaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? pl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? pl.M(2.0f) : 0.0f);
        kiaVar.b.b(i, i2);
        kiaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        kiaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        kiaVar.setValue(charSequence3);
        kiaVar.updateColors();
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new kia(context, hvbVar);
    }
}

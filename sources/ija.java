// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ija extends fgc {
    static {
        fgc.h(new ija());
    }

    public static ggc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        ggc L = ggc.L(ija.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        long j = ggcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        jja jjaVar = (jja) view;
        int i3 = ggcVar.k;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        CharSequence charSequence3 = ggcVar.o;
        TextView textView = jjaVar.e;
        TextView textView2 = jjaVar.f;
        jjaVar.n = (i == 0 && i2 == 0) ? false : true;
        jjaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? am.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? am.M(2.0f) : 0.0f);
        jjaVar.b.b(i, i2);
        jjaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jjaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        jjaVar.setValue(charSequence3);
        jjaVar.updateColors();
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new jja(context, ewbVar);
    }
}

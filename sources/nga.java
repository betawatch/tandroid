// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nga extends gdc {
    static {
        gdc.h(new nga());
    }

    public static hdc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        hdc L = hdc.L(nga.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        long j = hdcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        oga ogaVar = (oga) view;
        int i3 = hdcVar.k;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        CharSequence charSequence3 = hdcVar.o;
        TextView textView = ogaVar.e;
        TextView textView2 = ogaVar.f;
        ogaVar.n = (i == 0 && i2 == 0) ? false : true;
        ogaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        ogaVar.b.b(i, i2);
        ogaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ogaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        ogaVar.setValue(charSequence3);
        ogaVar.updateColors();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new oga(context, atbVar);
    }
}

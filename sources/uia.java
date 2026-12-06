// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uia extends xfc {
    static {
        xfc.h(new uia());
    }

    public static yfc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        yfc L = yfc.L(uia.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        long j = yfcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        via viaVar = (via) view;
        int i3 = yfcVar.k;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        CharSequence charSequence3 = yfcVar.o;
        TextView textView = viaVar.e;
        TextView textView2 = viaVar.f;
        viaVar.n = (i == 0 && i2 == 0) ? false : true;
        viaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? ul.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? ul.M(2.0f) : 0.0f);
        viaVar.b.b(i, i2);
        viaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        viaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        viaVar.setValue(charSequence3);
        viaVar.updateColors();
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new via(context, nvbVar);
    }
}

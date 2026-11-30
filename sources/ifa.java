// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ifa extends zbc {
    static {
        zbc.h(new ifa());
    }

    public static acc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        acc K = acc.K(ifa.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        long j = accVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        jfa jfaVar = (jfa) view;
        int i3 = accVar.k;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        CharSequence charSequence3 = accVar.o;
        TextView textView = jfaVar.e;
        TextView textView2 = jfaVar.f;
        jfaVar.n = (i == 0 && i2 == 0) ? false : true;
        jfaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? hl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? hl.M(2.0f) : 0.0f);
        jfaVar.b.b(i, i2);
        jfaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jfaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        jfaVar.setValue(charSequence3);
        jfaVar.updateColors();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new jfa(context, trbVar);
    }
}

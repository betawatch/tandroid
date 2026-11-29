// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iea extends dbc {
    static {
        dbc.h(new iea());
    }

    public static ebc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        ebc K = ebc.K(iea.class);
        K.d = i;
        K.k = i4;
        K.m = charSequence;
        K.n = charSequence2;
        K.o = charSequence3;
        K.C = (i3 << 32) | (i2 & 4294967295L);
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        long j = ebcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        jea jeaVar = (jea) view;
        int i3 = ebcVar.k;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        CharSequence charSequence3 = ebcVar.o;
        TextView textView = jeaVar.e;
        TextView textView2 = jeaVar.f;
        jeaVar.n = (i == 0 && i2 == 0) ? false : true;
        jeaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? hm.L(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? hm.L(2.0f) : 0.0f);
        jeaVar.b.b(i, i2);
        jeaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        jeaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        jeaVar.setValue(charSequence3);
        jeaVar.updateColors();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new jea(context, wqbVar);
    }
}

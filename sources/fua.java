// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fua extends kce {
    static {
        kce.h(new fua());
    }

    public static lce i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        lce M = lce.M(fua.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        long j = lceVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        gua guaVar = (gua) view;
        int i3 = lceVar.k;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        CharSequence charSequence3 = lceVar.o;
        TextView textView = guaVar.e;
        TextView textView2 = guaVar.f;
        guaVar.n = (i == 0 && i2 == 0) ? false : true;
        guaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? an.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? an.M(2.0f) : 0.0f);
        guaVar.b.b(i, i2);
        guaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        guaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        guaVar.setValue(charSequence3);
        guaVar.updateColors();
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new gua(context, krdVar);
    }
}

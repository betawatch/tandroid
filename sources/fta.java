// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fta extends yae {
    static {
        yae.h(new fta());
    }

    public static zae i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zae M = zae.M(fta.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        long j = zaeVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        gta gtaVar = (gta) view;
        int i3 = zaeVar.k;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        CharSequence charSequence3 = zaeVar.o;
        TextView textView = gtaVar.e;
        TextView textView2 = gtaVar.f;
        gtaVar.n = (i == 0 && i2 == 0) ? false : true;
        gtaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? an.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? an.M(2.0f) : 0.0f);
        gtaVar.b.b(i, i2);
        gtaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        gtaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        gtaVar.setValue(charSequence3);
        gtaVar.updateColors();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new gta(context, bqdVar);
    }
}

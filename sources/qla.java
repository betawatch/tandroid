// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qla extends u6f {
    static {
        u6f.h(new qla());
    }

    public static v6f i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        v6f M = v6f.M(qla.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        long j = v6fVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        rla rlaVar = (rla) view;
        int i3 = v6fVar.k;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        CharSequence charSequence3 = v6fVar.o;
        TextView textView = rlaVar.e;
        TextView textView2 = rlaVar.f;
        rlaVar.n = (i == 0 && i2 == 0) ? false : true;
        rlaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? nm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? nm.M(2.0f) : 0.0f);
        rlaVar.b.b(i, i2);
        rlaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        rlaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        rlaVar.setValue(charSequence3);
        rlaVar.updateColors();
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new rla(context, uleVar);
    }
}

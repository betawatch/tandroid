// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ska extends yhc {
    static {
        yhc.h(new ska());
    }

    public static zhc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zhc M = zhc.M(ska.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        long j = zhcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        tka tkaVar = (tka) view;
        int i3 = zhcVar.k;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        TextView textView = tkaVar.e;
        TextView textView2 = tkaVar.f;
        tkaVar.n = (i == 0 && i2 == 0) ? false : true;
        tkaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        tkaVar.b.b(i, i2);
        tkaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        tkaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        tkaVar.setValue(charSequence3);
        tkaVar.updateColors();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new tka(context, rxbVar);
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nta extends xrc {
    static {
        xrc.h(new nta());
    }

    public static yrc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        yrc M = yrc.M(nta.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        long j = yrcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        ota otaVar = (ota) view;
        int i3 = yrcVar.k;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        CharSequence charSequence3 = yrcVar.o;
        TextView textView = otaVar.e;
        TextView textView2 = otaVar.f;
        otaVar.n = (i == 0 && i2 == 0) ? false : true;
        otaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? cn.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? cn.M(2.0f) : 0.0f);
        otaVar.b.b(i, i2);
        otaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        otaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        otaVar.setValue(charSequence3);
        otaVar.updateColors();
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ota(context, z6cVar);
    }
}

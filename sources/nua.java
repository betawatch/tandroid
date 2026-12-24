// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nua extends gtc {
    static {
        gtc.h(new nua());
    }

    public static htc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        htc M = htc.M(nua.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        long j = htcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        oua ouaVar = (oua) view;
        int i3 = htcVar.k;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        CharSequence charSequence3 = htcVar.o;
        TextView textView = ouaVar.e;
        TextView textView2 = ouaVar.f;
        ouaVar.n = (i == 0 && i2 == 0) ? false : true;
        ouaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? cn.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? cn.M(2.0f) : 0.0f);
        ouaVar.b.b(i, i2);
        ouaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ouaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        ouaVar.setValue(charSequence3);
        ouaVar.updateColors();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new oua(context, h8cVar);
    }
}

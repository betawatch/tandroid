// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class taa extends yef {
    static {
        yef.h(new taa());
    }

    public static zef i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        zef M = zef.M(taa.class);
        M.d = i;
        M.k = i4;
        M.m = charSequence;
        M.n = charSequence2;
        M.o = charSequence3;
        M.C = (i3 << 32) | (i2 & 4294967295L);
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        long j = zefVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        uaa uaaVar = (uaa) view;
        int i3 = zefVar.k;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        CharSequence charSequence3 = zefVar.o;
        TextView textView = uaaVar.e;
        TextView textView2 = uaaVar.f;
        uaaVar.n = (i == 0 && i2 == 0) ? false : true;
        uaaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        uaaVar.b.b(i, i2);
        uaaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        uaaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        uaaVar.setValue(charSequence3);
        uaaVar.updateColors();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new uaa(context, aveVar);
    }
}

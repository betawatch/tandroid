// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mga extends edc {
    static {
        edc.h(new mga());
    }

    public static fdc i(int i, int i2, int i3, int i4, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        fdc L = fdc.L(mga.class);
        L.d = i;
        L.k = i4;
        L.m = charSequence;
        L.n = charSequence2;
        L.o = charSequence3;
        L.C = (i3 << 32) | (i2 & 4294967295L);
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        long j = fdcVar.C;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        nga ngaVar = (nga) view;
        int i3 = fdcVar.k;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        CharSequence charSequence3 = fdcVar.o;
        TextView textView = ngaVar.e;
        TextView textView2 = ngaVar.f;
        ngaVar.n = (i == 0 && i2 == 0) ? false : true;
        ngaVar.c.setVisibility(i3 != 0 ? 0 : 8);
        textView.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        textView2.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        ngaVar.b.b(i, i2);
        ngaVar.d.setImageResource(i3);
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        ngaVar.r = !isEmpty;
        textView2.setVisibility(isEmpty ? 8 : 0);
        textView2.setText(charSequence2);
        ngaVar.setValue(charSequence3);
        ngaVar.updateColors();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new nga(context, ysbVar);
    }
}

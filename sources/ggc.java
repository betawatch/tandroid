// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ggc extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new ggc());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        hgc hgcVar = (hgc) view;
        int i = fdcVar.k;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        boolean z2 = fdcVar.r;
        boolean z3 = fdcVar.s;
        int i2 = fdcVar.A;
        TextView textView = hgcVar.e;
        hgcVar.h = z2;
        hgcVar.n = z3;
        hgcVar.b.setImageResource(i);
        ImageView imageView = hgcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        hgcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = gl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        hgcVar.c.setPadding(0, M, 0, M);
        hgcVar.updateColors();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new hgc(context, ysbVar);
    }
}

// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class llc extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new llc());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        mlc mlcVar = (mlc) view;
        int i = iicVar.k;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        boolean z2 = iicVar.r;
        boolean z3 = iicVar.s;
        int i2 = iicVar.A;
        TextView textView = mlcVar.e;
        mlcVar.h = z2;
        mlcVar.n = z3;
        mlcVar.b.setImageResource(i);
        ImageView imageView = mlcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        mlcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        mlcVar.c.setPadding(0, M, 0, M);
        mlcVar.updateColors();
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new mlc(context, aybVar);
    }
}

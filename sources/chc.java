// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class chc extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new chc());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        dhc dhcVar = (dhc) view;
        int i = becVar.k;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        boolean z2 = becVar.r;
        boolean z3 = becVar.s;
        int i2 = becVar.A;
        TextView textView = dhcVar.e;
        dhcVar.h = z2;
        dhcVar.n = z3;
        dhcVar.b.setImageResource(i);
        ImageView imageView = dhcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        dhcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = ol.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        dhcVar.c.setPadding(0, M, 0, M);
        dhcVar.updateColors();
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new dhc(context, rtbVar);
    }
}

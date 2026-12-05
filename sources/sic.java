// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sic extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new sic());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        tic ticVar = (tic) view;
        int i = rfcVar.k;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        boolean z2 = rfcVar.r;
        boolean z3 = rfcVar.s;
        int i2 = rfcVar.A;
        TextView textView = ticVar.e;
        ticVar.h = z2;
        ticVar.n = z3;
        ticVar.b.setImageResource(i);
        ImageView imageView = ticVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ticVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = pl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        ticVar.c.setPadding(0, M, 0, M);
        ticVar.updateColors();
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new tic(context, hvbVar);
    }
}

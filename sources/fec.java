// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fec extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new fec());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        gec gecVar = (gec) view;
        int i = ebcVar.k;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        boolean z2 = ebcVar.r;
        boolean z3 = ebcVar.s;
        int i2 = ebcVar.A;
        TextView textView = gecVar.e;
        gecVar.h = z2;
        gecVar.n = z3;
        gecVar.b.setImageResource(i);
        ImageView imageView = gecVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        gecVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int L = hm.L(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        gecVar.c.setPadding(0, L, 0, L);
        gecVar.updateColors();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new gec(context, wqbVar);
    }
}

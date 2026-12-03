// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dhc extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new dhc());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ehc ehcVar = (ehc) view;
        int i = cecVar.k;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        boolean z2 = cecVar.r;
        boolean z3 = cecVar.s;
        int i2 = cecVar.A;
        TextView textView = ehcVar.e;
        ehcVar.h = z2;
        ehcVar.n = z3;
        ehcVar.b.setImageResource(i);
        ImageView imageView = ehcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ehcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = pl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        ehcVar.c.setPadding(0, M, 0, M);
        ehcVar.updateColors();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ehc(context, stbVar);
    }
}

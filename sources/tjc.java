// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tjc extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new tjc());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ujc ujcVar = (ujc) view;
        int i = sgcVar.k;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        boolean z2 = sgcVar.r;
        boolean z3 = sgcVar.s;
        int i2 = sgcVar.A;
        TextView textView = ujcVar.e;
        ujcVar.h = z2;
        ujcVar.n = z3;
        ujcVar.b.setImageResource(i);
        ImageView imageView = ujcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        ujcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        ujcVar.c.setPadding(0, M, 0, M);
        ujcVar.updateColors();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ujc(context, iwbVar);
    }
}

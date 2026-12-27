// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fee extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new fee());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        gee geeVar = (gee) view;
        int i = zaeVar.k;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        boolean z2 = zaeVar.r;
        boolean z3 = zaeVar.s;
        int i2 = zaeVar.A;
        TextView textView = geeVar.e;
        geeVar.h = z2;
        geeVar.n = z3;
        geeVar.b.setImageResource(i);
        ImageView imageView = geeVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        geeVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = an.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        geeVar.c.setPadding(0, M, 0, M);
        geeVar.updateColors();
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new gee(context, bqdVar);
    }
}

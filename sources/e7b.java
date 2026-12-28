// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e7b extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new e7b());
    }

    public static d3f i(int i, int i2, uqc uqcVar) {
        d3f M = d3f.M(e7b.class);
        M.d = i;
        M.A = i2;
        long j = uqcVar.stars;
        M.C = j;
        M.m = ki6.H(' ', "StarsCount", (int) j);
        M.n = uqcVar.loadingStorePrice ? null : ck0.h().e(uqcVar.amount, uqcVar.currency);
        M.H = uqcVar;
        return M;
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        f7b f7bVar = (f7b) view;
        int i = d3fVar.A;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        vo voVar = f7bVar.e;
        TextView textView = f7bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        f7bVar.n = i;
        if (!equals) {
            f7bVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (f7bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                f7bVar.f = spannableString;
                spannableString.setSpan(new th6(nm.M(55.0f), voVar), 0, f7bVar.f.length(), 33);
            }
            charSequence2 = f7bVar.f;
        }
        voVar.setText(charSequence2);
        float f = ki6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * nm.M(2.66f)).setDuration(320L).setInterpolator(h63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * nm.M(2.66f));
        }
        f7bVar.h = z;
        f7bVar.invalidate();
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.A == d3fVar2.A && d3fVar.d == d3fVar2.d && TextUtils.equals(d3fVar.n, d3fVar2.n);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new f7b(context, wieVar);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }
}

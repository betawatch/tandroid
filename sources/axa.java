// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class axa extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new axa());
    }

    public static zef i(int i, int i2, myc mycVar) {
        zef M = zef.M(axa.class);
        M.d = i;
        M.A = i2;
        long j = mycVar.stars;
        M.C = j;
        M.m = md6.H(' ', "StarsCount", (int) j);
        M.n = mycVar.loadingStorePrice ? null : vj0.h().e(mycVar.amount, mycVar.currency);
        M.H = mycVar;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        bxa bxaVar = (bxa) view;
        int i = zefVar.A;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        xo xoVar = bxaVar.e;
        TextView textView = bxaVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        bxaVar.n = i;
        if (!equals) {
            bxaVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (bxaVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                bxaVar.f = spannableString;
                spannableString.setSpan(new hc6(pm.M(55.0f), xoVar), 0, bxaVar.f.length(), 33);
            }
            charSequence2 = bxaVar.f;
        }
        xoVar.setText(charSequence2);
        float f = md6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pm.M(2.66f)).setDuration(320L).setInterpolator(q33.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pm.M(2.66f));
        }
        bxaVar.h = z;
        bxaVar.invalidate();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.A == zefVar2.A && zefVar.d == zefVar2.d && TextUtils.equals(zefVar.n, zefVar2.n);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new bxa(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }
}

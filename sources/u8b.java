// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u8b extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new u8b());
    }

    public static gic i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        gic M = gic.M(u8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = hi6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        v8b v8bVar = (v8b) view;
        int i = gicVar.A;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        jo joVar = v8bVar.e;
        TextView textView = v8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        v8bVar.n = i;
        if (!equals) {
            v8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (v8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                v8bVar.f = spannableString;
                spannableString.setSpan(new qh6(bm.M(55.0f), joVar), 0, v8bVar.f.length(), 33);
            }
            charSequence2 = v8bVar.f;
        }
        joVar.setText(charSequence2);
        float f = hi6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        v8bVar.h = z;
        v8bVar.invalidate();
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.A == gicVar2.A && gicVar.d == gicVar2.d && TextUtils.equals(gicVar.n, gicVar2.n);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new v8b(context, yxbVar);
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }
}

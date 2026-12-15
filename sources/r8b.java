// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r8b extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new r8b());
    }

    public static zhc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        zhc M = zhc.M(r8b.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = fi6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        s8b s8bVar = (s8b) view;
        int i = zhcVar.A;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        jo joVar = s8bVar.e;
        TextView textView = s8bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        s8bVar.n = i;
        if (!equals) {
            s8bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (s8bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                s8bVar.f = spannableString;
                spannableString.setSpan(new oh6(bm.M(55.0f), joVar), 0, s8bVar.f.length(), 33);
            }
            charSequence2 = s8bVar.f;
        }
        joVar.setText(charSequence2);
        float f = fi6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(f73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        s8bVar.h = z;
        s8bVar.invalidate();
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.A == zhcVar2.A && zhcVar.d == zhcVar2.d && TextUtils.equals(zhcVar.n, zhcVar2.n);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new s8b(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }
}

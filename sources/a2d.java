// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class a2d extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new a2d());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        b2d b2dVar = (b2d) view;
        String charSequence = sgcVar.m.toString();
        long j = sgcVar.C;
        int i = sgcVar.A;
        boolean z2 = sgcVar.r;
        TextView textView = b2dVar.c;
        TextView textView2 = b2dVar.b;
        textView2.setText(w1d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) kh6.M0(2131748514, null));
            spannableStringBuilder.setSpan(new tg6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(kh6.V(null, null, 2131742614, spannableStringBuilder, kh6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        b2dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new b2d(context, iwbVar);
    }
}

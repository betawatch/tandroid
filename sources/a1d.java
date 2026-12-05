// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class a1d extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new a1d());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        b1d b1dVar = (b1d) view;
        String charSequence = rfcVar.m.toString();
        long j = rfcVar.C;
        int i = rfcVar.A;
        boolean z2 = rfcVar.r;
        TextView textView = b1dVar.c;
        TextView textView2 = b1dVar.b;
        textView2.setText(w0d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ag6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new jf6(pl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ag6.V(null, null, 2131742622, spannableStringBuilder, ag6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        b1dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new b1d(context, hvbVar);
    }
}

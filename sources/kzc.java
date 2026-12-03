// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class kzc extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new kzc());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        lzc lzcVar = (lzc) view;
        String charSequence = becVar.m.toString();
        long j = becVar.C;
        int i = becVar.A;
        boolean z2 = becVar.r;
        TextView textView = lzcVar.c;
        TextView textView2 = lzcVar.b;
        textView2.setText(gzc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) of6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new xe6(ol.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(of6.V(null, null, 2131742667, spannableStringBuilder, of6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        lzcVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new lzc(context, rtbVar);
    }
}

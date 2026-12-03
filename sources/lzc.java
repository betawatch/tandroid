// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class lzc extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new lzc());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        mzc mzcVar = (mzc) view;
        String charSequence = cecVar.m.toString();
        long j = cecVar.C;
        int i = cecVar.A;
        boolean z2 = cecVar.r;
        TextView textView = mzcVar.c;
        TextView textView2 = mzcVar.b;
        textView2.setText(hzc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) qf6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new ze6(pl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(qf6.V(null, null, 2131742665, spannableStringBuilder, qf6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        mzcVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new mzc(context, stbVar);
    }
}

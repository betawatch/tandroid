// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class qyc extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new qyc());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ryc rycVar = (ryc) view;
        String charSequence = hdcVar.m.toString();
        long j = hdcVar.C;
        int i = hdcVar.A;
        boolean z2 = hdcVar.r;
        TextView textView = rycVar.c;
        TextView textView2 = rycVar.b;
        textView2.setText(myc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ue6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new de6(gl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ue6.V(null, null, 2131742668, spannableStringBuilder, ue6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        rycVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ryc(context, atbVar);
    }
}

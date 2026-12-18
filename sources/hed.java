// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hed extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new hed());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ied iedVar = (ied) view;
        String charSequence = zqcVar.m.toString();
        long j = zqcVar.C;
        int i = zqcVar.A;
        boolean z2 = zqcVar.r;
        TextView textView = iedVar.c;
        TextView textView2 = iedVar.b;
        textView2.setText(ced.h0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) on6.M0(2131748461, null));
            spannableStringBuilder.setSpan(new xm6(cm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(on6.V(null, null, 2131742546, spannableStringBuilder, on6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        iedVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ied(context, f6cVar);
    }
}

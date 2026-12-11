// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class r1d extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new r1d());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        s1d s1dVar = (s1d) view;
        String charSequence = ggcVar.m.toString();
        long j = ggcVar.C;
        int i = ggcVar.A;
        boolean z2 = ggcVar.r;
        TextView textView = s1dVar.c;
        TextView textView2 = s1dVar.b;
        textView2.setText(n1d.b0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) jh6.M0(2131748506, null));
            spannableStringBuilder.setSpan(new sg6(am.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(jh6.V(null, null, 2131742600, spannableStringBuilder, jh6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        s1dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new s1d(context, ewbVar);
    }
}

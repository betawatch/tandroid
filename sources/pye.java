// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pye extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new pye());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        qye qyeVar = (qye) view;
        String charSequence = zaeVar.m.toString();
        long j = zaeVar.C;
        int i = zaeVar.A;
        boolean z2 = zaeVar.r;
        TextView textView = qyeVar.c;
        TextView textView2 = qyeVar.b;
        textView2.setText(kye.i0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) oo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new xn6(an.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(oo6.V(null, null, 2131742473, spannableStringBuilder, oo6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        qyeVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new qye(context, bqdVar);
    }
}

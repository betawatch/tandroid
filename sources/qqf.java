// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class qqf extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new qqf());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        rqf rqfVar = (rqf) view;
        String charSequence = d3fVar.m.toString();
        long j = d3fVar.C;
        int i = d3fVar.A;
        boolean z2 = d3fVar.r;
        TextView textView = rqfVar.c;
        TextView textView2 = rqfVar.b;
        textView2.setText(lqf.i0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new th6(nm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ki6.V(null, null, 2131742473, spannableStringBuilder, ki6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        rqfVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new rqf(context, wieVar);
    }
}

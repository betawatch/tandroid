// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class d0f extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new d0f());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        e0f e0fVar = (e0f) view;
        String charSequence = lceVar.m.toString();
        long j = lceVar.C;
        int i = lceVar.A;
        boolean z2 = lceVar.r;
        TextView textView = e0fVar.c;
        TextView textView2 = e0fVar.b;
        textView2.setText(yze.i0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new zn6(an.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(qo6.V(null, null, 2131742473, spannableStringBuilder, qo6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        e0fVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new e0f(context, krdVar);
    }
}

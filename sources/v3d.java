// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class v3d extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new v3d());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        w3d w3dVar = (w3d) view;
        String charSequence = gicVar.m.toString();
        long j = gicVar.C;
        int i = gicVar.A;
        boolean z2 = gicVar.r;
        TextView textView = w3dVar.c;
        TextView textView2 = w3dVar.b;
        textView2.setText(r3d.b0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) hi6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new qh6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(hi6.V(null, null, 2131742583, spannableStringBuilder, hi6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        w3dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new w3d(context, yxbVar);
    }
}

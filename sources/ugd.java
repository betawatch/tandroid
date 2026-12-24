// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ugd extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ugd());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        vgd vgdVar = (vgd) view;
        String charSequence = htcVar.m.toString();
        long j = htcVar.C;
        int i = htcVar.A;
        boolean z2 = htcVar.r;
        TextView textView = vgdVar.c;
        TextView textView2 = vgdVar.b;
        textView2.setText(pgd.h0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new go6(cn.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(xo6.V(null, null, 2131742470, spannableStringBuilder, xo6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        vgdVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new vgd(context, h8cVar);
    }
}

// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kwc extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new kwc());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        lwc lwcVar = (lwc) view;
        String charSequence = ebcVar.m.toString();
        long j = ebcVar.C;
        int i = ebcVar.A;
        boolean z2 = ebcVar.r;
        TextView textView = lwcVar.c;
        TextView textView2 = lwcVar.b;
        textView2.setText(gwc.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131748501, null));
            spannableStringBuilder.setSpan(new xc6(hm.L(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(nd6.V(null, null, 2131742649, spannableStringBuilder, nd6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        lwcVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new lwc(context, wqbVar);
    }
}

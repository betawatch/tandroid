// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class f7d extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new f7d());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        g7d g7dVar = (g7d) view;
        String charSequence = ykcVar.m.toString();
        long j = ykcVar.C;
        int i = ykcVar.A;
        boolean z2 = ykcVar.r;
        TextView textView = g7dVar.c;
        TextView textView2 = g7dVar.b;
        textView2.setText(b7d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131748448, null));
            spannableStringBuilder.setSpan(new fi6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(wi6.V(null, null, 2131742501, spannableStringBuilder, wi6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        g7dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new g7d(context, k0cVar);
    }
}

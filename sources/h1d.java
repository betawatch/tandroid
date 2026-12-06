// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class h1d extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new h1d());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        i1d i1dVar = (i1d) view;
        String charSequence = yfcVar.m.toString();
        long j = yfcVar.C;
        int i = yfcVar.A;
        boolean z2 = yfcVar.r;
        TextView textView = i1dVar.c;
        TextView textView2 = i1dVar.b;
        textView2.setText(d1d.a0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) fg6.M0(2131748523, null));
            spannableStringBuilder.setSpan(new of6(ul.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(fg6.V(null, null, 2131742623, spannableStringBuilder, fg6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        i1dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new i1d(context, nvbVar);
    }
}

// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class h2g extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new h2g());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        i2g i2gVar = (i2g) view;
        String charSequence = affVar.m.toString();
        long j = affVar.C;
        int i = affVar.A;
        boolean z2 = affVar.r;
        TextView textView = i2gVar.c;
        TextView textView2 = i2gVar.b;
        textView2.setText(c2g.f0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new je6(pm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(rf6.V(null, null, 2131742436, spannableStringBuilder, rf6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        i2gVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new i2g(context, wueVar);
    }
}

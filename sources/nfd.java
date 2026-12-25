// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nfd extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new nfd());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ofd ofdVar = (ofd) view;
        String charSequence = yrcVar.m.toString();
        long j = yrcVar.C;
        int i = yrcVar.A;
        boolean z2 = yrcVar.r;
        TextView textView = ofdVar.c;
        TextView textView2 = ofdVar.b;
        textView2.setText(hfd.h0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new do6(cn.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(uo6.V(null, null, 2131742473, spannableStringBuilder, uo6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        ofdVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ofd(context, z6cVar);
    }
}

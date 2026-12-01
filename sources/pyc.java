// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pyc extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new pyc());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        qyc qycVar = (qyc) view;
        String charSequence = fdcVar.m.toString();
        long j = fdcVar.C;
        int i = fdcVar.A;
        boolean z2 = fdcVar.r;
        TextView textView = qycVar.c;
        TextView textView2 = qycVar.b;
        textView2.setText(lyc.Z(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) ve6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new ee6(gl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(ve6.V(null, null, 2131742673, spannableStringBuilder, ve6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        qycVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new qyc(context, ysbVar);
    }
}

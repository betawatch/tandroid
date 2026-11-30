// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class lxc extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new lxc());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        mxc mxcVar = (mxc) view;
        String charSequence = accVar.m.toString();
        long j = accVar.C;
        int i = accVar.A;
        boolean z2 = accVar.r;
        TextView textView = mxcVar.c;
        TextView textView2 = mxcVar.b;
        textView2.setText(hxc.Z(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new gd6(hl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(xd6.V(null, null, 2131742673, spannableStringBuilder, xd6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        mxcVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new mxc(context, trbVar);
    }
}

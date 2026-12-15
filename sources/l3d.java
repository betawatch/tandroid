// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class l3d extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new l3d());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        m3d m3dVar = (m3d) view;
        String charSequence = zhcVar.m.toString();
        long j = zhcVar.C;
        int i = zhcVar.A;
        boolean z2 = zhcVar.r;
        TextView textView = m3dVar.c;
        TextView textView2 = m3dVar.b;
        textView2.setText(h3d.b0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) fi6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new oh6(bm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(fi6.V(null, null, 2131742583, spannableStringBuilder, fi6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        m3dVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new m3d(context, rxbVar);
    }
}

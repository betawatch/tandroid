// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class juf extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new juf());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        kuf kufVar = (kuf) view;
        String charSequence = v6fVar.m.toString();
        long j = v6fVar.C;
        int i = v6fVar.A;
        boolean z2 = v6fVar.r;
        TextView textView = kufVar.c;
        TextView textView2 = kufVar.b;
        textView2.setText(euf.i0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new xh6(nm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(fj6.V(null, null, 2131742438, spannableStringBuilder, fj6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        kufVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new kuf(context, uleVar);
    }
}

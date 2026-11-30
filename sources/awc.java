// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class awc extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new awc());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        bwc bwcVar = (bwc) view;
        String charSequence = tacVar.m.toString();
        long j = tacVar.C;
        int i = tacVar.A;
        boolean z2 = tacVar.r;
        TextView textView = bwcVar.c;
        TextView textView2 = bwcVar.b;
        textView2.setText(wvc.Y(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) sc6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new cc6(gl.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.w(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(sc6.V(null, null, 2131742673, spannableStringBuilder, sc6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        bwcVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new bwc(context, kqbVar);
    }
}

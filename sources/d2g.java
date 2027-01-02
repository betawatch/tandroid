// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d2g extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new d2g());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        e2g e2gVar = (e2g) view;
        String charSequence = zefVar.m.toString();
        long j = zefVar.C;
        int i = zefVar.A;
        boolean z2 = zefVar.r;
        TextView textView = e2gVar.c;
        TextView textView2 = e2gVar.b;
        textView2.setText(y1g.g0(charSequence));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j < 0) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new hc6(pm.M(35.0f), textView), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) c.y(j, false));
        }
        if (i > 0) {
            spannableStringBuilder = new SpannableStringBuilder(md6.V(null, null, 2131742374, spannableStringBuilder, md6.Q(i)));
        }
        textView.setText(spannableStringBuilder);
        textView2.setAlpha(z2 ? 0.5f : 1.0f);
        textView.setAlpha(z2 ? 0.5f : 1.0f);
        e2gVar.d.setAlpha(z2 ? 0.5f : 1.0f);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new e2g(context, aveVar);
    }
}

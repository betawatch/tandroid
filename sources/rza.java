// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rza extends FrameLayout implements ypd {
    public final bqd a;
    public final qb9 b;
    public final View c;

    public rza(int i, Context context, boolean z, bqd bqdVar, xia xiaVar) {
        super(context);
        this.a = bqdVar;
        qb9 qb9Var = new qb9(context, bqdVar);
        qb9Var.I0 = true;
        this.b = qb9Var;
        int i2 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i2, bqdVar), 2, -1);
        drd M = hrd.M(i2);
        qb9Var.setBackground(d0);
        hrd.j(qb9Var, d0, null, M, bqdVar);
        addView(qb9Var, hyg.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = fqd.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{fqd.q1(0.4f, fqd.u0(i3, bqdVar)), fqd.u0(i3, bqdVar)}));
        addView(view, hyg.c(60.0f, -1));
        y71 y71Var = new y71(bqdVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) oo6.M0(z ? 2131747963 : 2131747961, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new gr2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        y71Var.i(spannableStringBuilder, false, true);
        addView(y71Var, hyg.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        y71Var.setOnClickListener(new nsa(xiaVar, (byte) 3));
        nj6 nj6Var = new nj6(context, bqdVar);
        nj6Var.setTextSize(1, 13.0f);
        nj6Var.setTextAlignment(4);
        nj6Var.setGravity(17);
        hrd.X(nj6Var, fqd.A6, bqdVar);
        hrd.G(nj6Var, fqd.h6, bqdVar);
        nj6Var.setLineSpacing(an.M(3.0f), 1.0f);
        SpannableStringBuilder S2 = an.S2(oo6.M0(z ? 2131747962 : 2131747960, null), -1, 2, new xia(xiaVar, (byte) 19), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(wp7.w1(i).r4.h2.f()));
        spannableString2.setSpan(new wae(an.o()), 0, spannableString2.length(), 33);
        nj6Var.setText(an.L2(S2, spannableString2, "%s"));
        addView(nj6Var, hyg.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(145.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = fqd.X5;
                    gradientDrawable.setColors(new int[]{fqd.q1(0.4f, fqd.u0(i, bqdVar)), fqd.u0(i, bqdVar)});
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}

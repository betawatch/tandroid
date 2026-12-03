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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qna extends FrameLayout implements otb {
    public final rtb a;
    public final k09 b;
    public final View c;

    public qna(int i, Context context, boolean z, rtb rtbVar, e1a e1aVar) {
        super(context);
        this.a = rtbVar;
        k09 k09Var = new k09(context, rtbVar);
        this.b = k09Var;
        int i2 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i2, rtbVar), 2, -1);
        qub M = uub.M(i2);
        k09Var.setBackground(f0);
        uub.j(k09Var, f0, null, M, rtbVar);
        addView(k09Var, sye.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = wtb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{wtb.p1(0.4f, wtb.v0(i3, rtbVar)), wtb.v0(i3, rtbVar)}));
        addView(view, sye.c(60.0f, -1));
        a61 a61Var = new a61(rtbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) of6.M0(z ? 2131748072 : 2131748070, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new mo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        a61Var.i(spannableStringBuilder, false, true);
        addView(a61Var, sye.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        a61Var.setOnClickListener(new ws8(e1aVar, (byte) 26));
        ma6 ma6Var = new ma6(context, rtbVar);
        ma6Var.setTextSize(1, 13.0f);
        ma6Var.setTextAlignment(4);
        ma6Var.setGravity(17);
        uub.X(ma6Var, wtb.G6, rtbVar);
        uub.G(ma6Var, wtb.n6, rtbVar);
        ma6Var.setLineSpacing(ol.M(3.0f), 1.0f);
        SpannableStringBuilder O2 = ol.O2(of6.M0(z ? 2131748071 : 2131748069, null), -1, 2, new e1a(e1aVar, (byte) 28), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(yg7.s1(i).l4.b2.f()));
        spannableString2.setSpan(new ydc(ol.o()), 0, spannableString2.length(), 33);
        ma6Var.setText(ol.H2(O2, spannableString2, "%s"));
        addView(ma6Var, sye.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(145.0f), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        rtb rtbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = wtb.d6;
                    gradientDrawable.setColors(new int[]{wtb.p1(0.4f, wtb.v0(i, rtbVar)), wtb.v0(i, rtbVar)});
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}

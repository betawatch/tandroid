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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gga extends FrameLayout implements xue {
    public final ave a;
    public final ww8 b;
    public final View c;

    public gga(int i, Context context, boolean z, ave aveVar, j1a j1aVar) {
        super(context);
        this.a = aveVar;
        ww8 ww8Var = new ww8(context, aveVar);
        ww8Var.I0 = true;
        this.b = ww8Var;
        int i2 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i2, aveVar), 2, -1);
        bwe M = fwe.M(i2);
        ww8Var.setBackground(d0);
        fwe.j(ww8Var, d0, null, M, aveVar);
        addView(ww8Var, f2i.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = eve.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{eve.q1(0.4f, eve.u0(i3, aveVar)), eve.u0(i3, aveVar)}));
        addView(view, f2i.c(60.0f, -1));
        e61 e61Var = new e61(aveVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) md6.M0(z ? 2131747930 : 2131747928, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new jm2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        e61Var.i(spannableStringBuilder, false, true);
        addView(e61Var, f2i.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        e61Var.setOnClickListener(new baa(j1aVar, (byte) 3));
        x76 x76Var = new x76(context, aveVar);
        x76Var.setTextSize(1, 13.0f);
        x76Var.setTextAlignment(4);
        x76Var.setGravity(17);
        fwe.X(x76Var, eve.A6, aveVar);
        fwe.G(x76Var, eve.h6, aveVar);
        x76Var.setLineSpacing(pm.M(3.0f), 1.0f);
        SpannableStringBuilder S2 = pm.S2(md6.M0(z ? 2131747929 : 2131747927, null), -1, 2, new j1a(j1aVar, (byte) 20), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(rd7.w1(i).r4.j2.f()));
        spannableString2.setSpan(new wef(pm.o()), 0, spannableString2.length(), 33);
        x76Var.setText(pm.L2(S2, spannableString2, "%s"));
        addView(x76Var, f2i.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(145.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = eve.X5;
                    gradientDrawable.setColors(new int[]{eve.q1(0.4f, eve.u0(i, aveVar)), eve.u0(i, aveVar)});
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}

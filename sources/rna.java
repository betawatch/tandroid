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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rna extends FrameLayout implements ptb {
    public final stb a;
    public final l09 b;
    public final View c;

    public rna(int i, Context context, boolean z, stb stbVar, f1a f1aVar) {
        super(context);
        this.a = stbVar;
        l09 l09Var = new l09(context, stbVar);
        this.b = l09Var;
        int i2 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i2, stbVar), 2, -1);
        rub M = vub.M(i2);
        l09Var.setBackground(f0);
        vub.j(l09Var, f0, null, M, stbVar);
        addView(l09Var, tye.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = xtb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{xtb.p1(0.4f, xtb.v0(i3, stbVar)), xtb.v0(i3, stbVar)}));
        addView(view, tye.c(60.0f, -1));
        a61 a61Var = new a61(stbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) pf6.M0(z ? 2131748072 : 2131748070, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new mo2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        a61Var.i(spannableStringBuilder, false, true);
        addView(a61Var, tye.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        a61Var.setOnClickListener(new xs8(f1aVar, (byte) 26));
        na6 na6Var = new na6(context, stbVar);
        na6Var.setTextSize(1, 13.0f);
        na6Var.setTextAlignment(4);
        na6Var.setGravity(17);
        vub.X(na6Var, xtb.G6, stbVar);
        vub.G(na6Var, xtb.n6, stbVar);
        na6Var.setLineSpacing(ol.M(3.0f), 1.0f);
        SpannableStringBuilder O2 = ol.O2(pf6.M0(z ? 2131748071 : 2131748069, null), -1, 2, new f1a(f1aVar, (byte) 28), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(zg7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new zdc(ol.o()), 0, spannableString2.length(), 33);
        na6Var.setText(ol.H2(O2, spannableString2, "%s"));
        addView(na6Var, tye.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(145.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = xtb.d6;
                    gradientDrawable.setColors(new int[]{xtb.p1(0.4f, xtb.v0(i, stbVar)), xtb.v0(i, stbVar)});
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}

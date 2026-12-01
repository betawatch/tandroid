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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cna extends FrameLayout implements vsb {
    public final ysb a;
    public final tz8 b;
    public final View c;

    public cna(int i, Context context, boolean z, ysb ysbVar, w0a w0aVar) {
        super(context);
        this.a = ysbVar;
        tz8 tz8Var = new tz8(context, ysbVar);
        this.b = tz8Var;
        int i2 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i2, ysbVar), 2, -1);
        wtb M = aub.M(i2);
        tz8Var.setBackground(f0);
        aub.j(tz8Var, f0, null, M, ysbVar);
        addView(tz8Var, uxe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ctb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{ctb.p1(0.4f, ctb.v0(i3, ysbVar)), ctb.v0(i3, ysbVar)}));
        addView(view, uxe.c(60.0f, -1));
        o51 o51Var = new o51(ysbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ve6.M0(z ? 2131748075 : 2131748073, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new zn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o51Var.i(spannableStringBuilder, false, true);
        addView(o51Var, uxe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o51Var.setOnClickListener(new gs8(w0aVar, (byte) 26));
        t96 t96Var = new t96(context, ysbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setTextAlignment(4);
        t96Var.setGravity(17);
        aub.X(t96Var, ctb.G6, ysbVar);
        aub.G(t96Var, ctb.n6, ysbVar);
        t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
        SpannableStringBuilder O2 = gl.O2(ve6.M0(z ? 2131748074 : 2131748072, null), -1, 2, new w0a(w0aVar, (byte) 27), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(fg7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new cdc(gl.o()), 0, spannableString2.length(), 33);
        t96Var.setText(gl.H2(O2, spannableString2, "%s"));
        addView(t96Var, uxe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(145.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        ysb ysbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = ctb.d6;
                    gradientDrawable.setColors(new int[]{ctb.p1(0.4f, ctb.v0(i, ysbVar)), ctb.v0(i, ysbVar)});
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}

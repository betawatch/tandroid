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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cna extends FrameLayout implements xsb {
    public final atb a;
    public final uz8 b;
    public final View c;

    public cna(int i, Context context, boolean z, atb atbVar, n0a n0aVar) {
        super(context);
        this.a = atbVar;
        uz8 uz8Var = new uz8(context, atbVar);
        this.b = uz8Var;
        int i2 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i2, atbVar), 2, -1);
        ytb M = cub.M(i2);
        uz8Var.setBackground(f0);
        cub.j(uz8Var, f0, null, M, atbVar);
        addView(uz8Var, vxe.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = etb.d6;
        view.setBackground(new GradientDrawable(orientation, new int[]{etb.p1(0.4f, etb.v0(i3, atbVar)), etb.v0(i3, atbVar)}));
        addView(view, vxe.c(60.0f, -1));
        o51 o51Var = new o51(atbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ue6.M0(z ? 2131748072 : 2131748070, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new zn2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o51Var.i(spannableStringBuilder, false, true);
        addView(o51Var, vxe.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o51Var.setOnClickListener(new is8(n0aVar, (byte) 26));
        t96 t96Var = new t96(context, atbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setTextAlignment(4);
        t96Var.setGravity(17);
        cub.X(t96Var, etb.G6, atbVar);
        cub.G(t96Var, etb.n6, atbVar);
        t96Var.setLineSpacing(gl.M(3.0f), 1.0f);
        SpannableStringBuilder O2 = gl.O2(ue6.M0(z ? 2131748071 : 2131748069, null), -1, 2, new n0a(n0aVar, (byte) 29), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(fg7.s1(i).l4.a2.f()));
        spannableString2.setSpan(new edc(gl.o()), 0, spannableString2.length(), 33);
        t96Var.setText(gl.H2(O2, spannableString2, "%s"));
        addView(t96Var, vxe.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(145.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        atb atbVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
                    int i = etb.d6;
                    gradientDrawable.setColors(new int[]{etb.p1(0.4f, etb.v0(i, atbVar)), etb.v0(i, atbVar)});
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}

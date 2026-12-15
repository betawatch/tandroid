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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qra extends FrameLayout implements zxb {
    public final cyb a;
    public final k49 b;
    public final View c;

    public qra(int i, Context context, boolean z, cyb cybVar, bfa bfaVar) {
        super(context);
        this.a = cybVar;
        k49 k49Var = new k49(context, cybVar);
        k49Var.F0 = true;
        this.b = k49Var;
        int i2 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i2, cybVar), 2, -1);
        ezb M = izb.M(i2);
        k49Var.setBackground(c0);
        izb.j(k49Var, c0, null, M, cybVar);
        addView(k49Var, l3f.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.4f, gyb.r0(cybVar)), gyb.r0(cybVar)}));
        addView(view, l3f.c(60.0f, -1));
        o61 o61Var = new o61(cybVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ki6.M0(z ? 2131748040 : 2131748038, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new ip2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        o61Var.i(spannableStringBuilder, false, true);
        addView(o61Var, l3f.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        o61Var.setOnClickListener(new pra(bfaVar, (byte) 0));
        id6 id6Var = new id6(context, cybVar);
        id6Var.setTextSize(1, 13.0f);
        id6Var.setTextAlignment(4);
        id6Var.setGravity(17);
        izb.X(id6Var, gyb.A6, cybVar);
        izb.G(id6Var, gyb.h6, cybVar);
        id6Var.setLineSpacing(bm.M(3.0f), 1.0f);
        SpannableStringBuilder Q2 = bm.Q2(ki6.M0(z ? 2131748039 : 2131748037, null), -1, 2, new bfa(bfaVar, (byte) 11), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(oj7.s1(i).n4.a2.f()));
        spannableString2.setSpan(new hic(bm.o()), 0, spannableString2.length(), 33);
        id6Var.setText(bm.J2(Q2, spannableString2, "%s"));
        addView(id6Var, l3f.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(145.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        cyb cybVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{gyb.p1(0.4f, gyb.r0(cybVar)), gyb.r0(cybVar)});
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}

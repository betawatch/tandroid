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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jza extends FrameLayout implements c6c {
    public final f6c a;
    public final cb9 b;
    public final View c;

    public jza(int i, Context context, boolean z, f6c f6cVar, cla claVar) {
        super(context);
        this.a = f6cVar;
        cb9 cb9Var = new cb9(context, f6cVar);
        cb9Var.I0 = true;
        this.b = cb9Var;
        int i2 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i2, f6cVar), 2, -1);
        i7c M = m7c.M(i2);
        cb9Var.setBackground(c0);
        m7c.j(cb9Var, c0, null, M, f6cVar);
        addView(cb9Var, zdf.c(-2.0f, -1));
        View view = new View(context);
        this.c = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.4f, j6c.r0(f6cVar)), j6c.r0(f6cVar)}));
        addView(view, zdf.c(60.0f, -1));
        f71 f71Var = new f71(f6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) on6.M0(z ? 2131748004 : 2131748002, null));
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString("l");
        spannableString.setSpan(new mq2(R.drawable.msg_mini_lock2, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        f71Var.i(spannableStringBuilder, false, true);
        addView(f71Var, zdf.d(-1, 48.0f, 48, 14.0f, 38.0f, 14.0f, 0.0f));
        f71Var.setOnClickListener(new wya(claVar, (byte) 1));
        mi6 mi6Var = new mi6(context, f6cVar);
        mi6Var.setTextSize(1, 13.0f);
        mi6Var.setTextAlignment(4);
        mi6Var.setGravity(17);
        m7c.X(mi6Var, j6c.A6, f6cVar);
        m7c.G(mi6Var, j6c.h6, f6cVar);
        mi6Var.setLineSpacing(cm.M(3.0f), 1.0f);
        SpannableStringBuilder Q2 = cm.Q2(on6.M0(z ? 2131748003 : 2131748001, null), -1, 2, new cla(claVar, (byte) 15), null);
        SpannableString spannableString2 = new SpannableString(String.valueOf(ep7.s1(i).q4.b2.f()));
        spannableString2.setSpan(new wqc(cm.o()), 0, spannableString2.length(), 33);
        mi6Var.setText(cm.J2(Q2, spannableString2, "%s"));
        addView(mi6Var, zdf.d(-1, -2.0f, 49, 24.0f, 96.0f, 24.0f, 12.0f));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(145.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.a;
        View view = this.c;
        if (view != null) {
            try {
                if (view.getBackground() instanceof GradientDrawable) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{j6c.p1(0.4f, j6c.r0(f6cVar)), j6c.r0(f6cVar)});
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class a65 extends LinearLayout {
    public final v55 a;
    public final vg0 b;
    public final c65 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ d65 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a65(d65 d65Var, Context context) {
        super(context);
        this.h = d65Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        int i = d65.U1;
        krd krdVar = d65Var.K0;
        int i2 = d65Var.x1;
        v55 v55Var = new v55(context, krdVar);
        this.a = v55Var;
        addView(v55Var, tzg.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        byte b = d65Var.k1;
        int i3 = b == 3 ? 24 : 28;
        frameLayout.addView(vg0Var, tzg.e(i3, i3, 17));
        c65 c65Var = new c65(context);
        this.c = c65Var;
        frameLayout.addView(c65Var, tzg.e(24, 24, 17));
        if (b == 3) {
            vg0Var.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, tzg.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i2);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(an.o());
        }
        addView(textView, tzg.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(an.M(5.0f), 0, an.M(5.0f), 0);
        textView2.setBackground(ord.Z(an.M(7.0f), ord.q1(0.1f, -14509328)));
        addView(textView2, tzg.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), tzg.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(an.o());
        textView3.setTextColor(i2);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(R.drawable.mini_gram_14_color).mutate();
        mutate.setBounds(0, 0, an.M(13.0f), an.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(an.M(3.0f));
        addView(textView3, tzg.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}

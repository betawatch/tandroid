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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f15 extends LinearLayout {
    public final a15 a;
    public final mf0 b;
    public final h15 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ i15 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f15(i15 i15Var, Context context) {
        super(context);
        this.h = i15Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = i15.N1;
        k0c k0cVar = i15Var.H0;
        int i = i15Var.x1;
        a15 a15Var = new a15(context, k0cVar);
        this.a = a15Var;
        addView(a15Var, n6f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        byte b = i15Var.h1;
        int i2 = b == 3 ? 24 : 28;
        frameLayout.addView(mf0Var, n6f.e(i2, i2, 17));
        h15 h15Var = new h15(context);
        this.c = h15Var;
        frameLayout.addView(h15Var, n6f.e(24, 24, 17));
        if (b == 3) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, n6f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, n6f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(p0c.Z(bm.M(7.0f), p0c.p1(0.1f, -14509328)));
        addView(textView2, n6f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), n6f.l(1.0f, 0, 1));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(i);
        textView3.setSingleLine();
        Drawable mutate = context.getResources().getDrawable(R.drawable.mini_gram_14_color).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView3.setCompoundDrawables(mutate, null, null, null);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView3, n6f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}

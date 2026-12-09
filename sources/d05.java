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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d05 extends LinearLayout {
    public final yz4 a;
    public final lf0 b;
    public final f05 c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final /* synthetic */ g05 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d05(g05 g05Var, Context context) {
        super(context);
        this.h = g05Var;
        setOrientation(0);
        setGravity(16);
        setOutlineProvider(null);
        Object obj = g05.M1;
        iwb iwbVar = g05Var.H0;
        int i = g05Var.w1;
        yz4 yz4Var = new yz4(context, iwbVar);
        this.a = yz4Var;
        addView(yz4Var, k1f.t(18, 18, 16, 20, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        byte b = g05Var.h1;
        int i2 = b == 3 ? 24 : 28;
        frameLayout.addView(lf0Var, k1f.e(i2, i2, 17));
        f05 f05Var = new f05(context);
        this.c = f05Var;
        frameLayout.addView(f05Var, k1f.e(24, 24, 17));
        if (b == 3) {
            lf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        addView(frameLayout, k1f.t(28, 28, 16, 14, 0, 0, 0));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(i);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (b == 0) {
            textView.setTypeface(bm.o());
        }
        addView(textView, k1f.q(-2, -2, 0.0f, 16, 10, 0, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 10.0f);
        textView2.setTextColor(-14509328);
        textView2.setGravity(17);
        textView2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        textView2.setBackground(nwb.b0(bm.M(7.0f), nwb.r1(0.1f, -14509328)));
        addView(textView2, k1f.q(-2, 15, 0.0f, 16, 6, 0, 0, 0));
        addView(new View(context), k1f.l(1.0f, 0, 1));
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
        addView(textView3, k1f.q(-2, -2, 0.0f, 16, 8, 0, 20, 0));
    }
}

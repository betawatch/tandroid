// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c2b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final rc0 b;
    public final df0 c;
    public final df0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final n86 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public c2b(int i, wqb wqbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        d91 d91Var = new d91(this, context, wqbVar);
        addView(d91Var, dve.p(72, -1, 0.0f, op7.z1));
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.setRoundRadius(hm.L(46.0f));
        d91Var.addView(df0Var, dve.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new rc0((wqb) null);
        df0 df0Var2 = new df0(context);
        this.c = df0Var2;
        df0Var2.setRoundRadius(hm.L(46.0f));
        d91Var.addView(df0Var2, dve.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, dve.p(-2, -1, 1.0f, op7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(hm.o());
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = dve.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        n86 n86Var = new n86(context, null);
        this.n = n86Var;
        asb.X(n86Var, i2, wqbVar);
        n86Var.setTextSize(1, 13.0f);
        n86Var.setEllipsize(truncateAt);
        n86Var.setSingleLine(true);
        linearLayout.addView(n86Var, dve.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        asb.X(textView2, brb.z6, wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, dve.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, dve.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = b10.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, hm.L(21.0f), hm.L(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        do2 do2Var = new do2(0, b10.e(context, R.drawable.mini_gram_72));
        do2Var.d = false;
        do2Var.c(hm.L(18.0f));
        do2Var.s = hm.L(0.5f);
        spannableString2.setSpan(do2Var, 0, spannableString2.length(), 33);
    }

    public static go2 a(int i, String str) {
        if (i != 44) {
            return zba.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        go2 go2Var = (go2) hashMap.get(str);
        if (go2Var != null) {
            return go2Var;
        }
        HashMap hashMap2 = F;
        go2 a = zba.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(nd6.a0 ? 0.0f : hm.L(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(72.0f) : 0), getMeasuredHeight(), brb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

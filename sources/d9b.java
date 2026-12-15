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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d9b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final mf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final fd6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public d9b(int i, yxb yxbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        p91 p91Var = new p91(this, context, yxbVar);
        addView(p91Var, h3f.p(72, -1, 0.0f, rv7.z1));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        p91Var.addView(mf0Var, h3f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new ad0((yxb) null);
        mf0 mf0Var2 = new mf0(context);
        this.c = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(46.0f));
        p91Var.addView(mf0Var2, h3f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, h3f.p(-2, -1, 1.0f, rv7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(bm.o());
        int i2 = cyb.A6;
        ezb.X(textView, i2, yxbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = h3f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        fd6 fd6Var = new fd6(context, null);
        this.n = fd6Var;
        ezb.X(fd6Var, i2, yxbVar);
        fd6Var.setTextSize(1, 13.0f);
        fd6Var.setEllipsize(truncateAt);
        fd6Var.setSingleLine(true);
        linearLayout.addView(fd6Var, h3f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        ezb.X(textView2, cyb.t6, yxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, h3f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, h3f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = o40.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, bm.M(21.0f), bm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        ip2 ip2Var = new ip2(0, o40.e(context, R.drawable.mini_gram_72));
        ip2Var.d = false;
        ip2Var.c(bm.M(18.0f));
        ip2Var.s = bm.M(0.5f);
        spannableString2.setSpan(ip2Var, 0, spannableString2.length(), 33);
    }

    public static lp2 a(int i, String str) {
        if (i != 44) {
            return lia.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        lp2 lp2Var = (lp2) hashMap.get(str);
        if (lp2Var != null) {
            return lp2Var;
        }
        HashMap hashMap2 = F;
        lp2 a = lia.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(hi6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight(), cyb.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

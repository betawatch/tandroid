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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e9b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final mf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final gd6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public e9b(int i, ayb aybVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        p91 p91Var = new p91(this, context, aybVar);
        addView(p91Var, j3f.p(72, -1, 0.0f, sv7.z1));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        p91Var.addView(mf0Var, j3f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new ad0((ayb) null);
        mf0 mf0Var2 = new mf0(context);
        this.c = mf0Var2;
        mf0Var2.setRoundRadius(bm.M(46.0f));
        p91Var.addView(mf0Var2, j3f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, j3f.p(-2, -1, 1.0f, sv7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(bm.o());
        int i2 = eyb.A6;
        gzb.X(textView, i2, aybVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = j3f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        gd6 gd6Var = new gd6(context, null);
        this.n = gd6Var;
        gzb.X(gd6Var, i2, aybVar);
        gd6Var.setTextSize(1, 13.0f);
        gd6Var.setEllipsize(truncateAt);
        gd6Var.setSingleLine(true);
        linearLayout.addView(gd6Var, j3f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        gzb.X(textView2, eyb.t6, aybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, j3f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, j3f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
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
            return mia.a(i, str);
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
        lp2 a = mia.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(ii6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight(), eyb.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

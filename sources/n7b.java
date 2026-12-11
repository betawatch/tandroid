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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n7b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final zc0 b;
    public final lf0 c;
    public final lf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final hc6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public n7b(int i, ewb ewbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        m91 m91Var = new m91(this, context, ewbVar);
        addView(m91Var, b1f.p(72, -1, 0.0f, ru7.z1));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setRoundRadius(am.M(46.0f));
        m91Var.addView(lf0Var, b1f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new zc0((ewb) null);
        lf0 lf0Var2 = new lf0(context);
        this.c = lf0Var2;
        lf0Var2.setRoundRadius(am.M(46.0f));
        m91Var.addView(lf0Var2, b1f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, b1f.p(-2, -1, 1.0f, ru7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(am.o());
        int i2 = jwb.G6;
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = b1f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        hc6 hc6Var = new hc6(context, null);
        this.n = hc6Var;
        hxb.X(hc6Var, i2, ewbVar);
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setEllipsize(truncateAt);
        hc6Var.setSingleLine(true);
        linearLayout.addView(hc6Var, b1f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        hxb.X(textView2, jwb.z6, ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, b1f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(am.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, b1f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = j10.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, am.M(21.0f), am.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        wo2 wo2Var = new wo2(0, j10.e(context, R.drawable.mini_gram_72));
        wo2Var.d = false;
        wo2Var.c(am.M(18.0f));
        wo2Var.s = am.M(0.5f);
        spannableString2.setSpan(wo2Var, 0, spannableString2.length(), 33);
    }

    public static zo2 a(int i, String str) {
        if (i != 44) {
            return yga.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        zo2 zo2Var = (zo2) hashMap.get(str);
        if (zo2Var != null) {
            return zo2Var;
        }
        HashMap hashMap2 = F;
        zo2 a = yga.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(jh6.a0 ? 0.0f : am.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(72.0f) : 0), getMeasuredHeight(), jwb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

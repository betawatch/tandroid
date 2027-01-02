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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ixa extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final md0 b;
    public final vf0 c;
    public final vf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final x76 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public ixa(int i, ave aveVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        a10 a10Var = new a10(this, context, aveVar);
        addView(a10Var, f2i.p(72, -1, 0.0f, jq7.z1));
        vf0 vf0Var = new vf0(context);
        this.d = vf0Var;
        vf0Var.setRoundRadius(pm.M(46.0f));
        a10Var.addView(vf0Var, f2i.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new md0((ave) null);
        vf0 vf0Var2 = new vf0(context);
        this.c = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(46.0f));
        a10Var.addView(vf0Var2, f2i.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, f2i.p(-2, -1, 1.0f, jq7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(pm.o());
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = f2i.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        x76 x76Var = new x76(context, null);
        this.n = x76Var;
        fwe.X(x76Var, i2, aveVar);
        x76Var.setTextSize(1, 13.0f);
        x76Var.setEllipsize(truncateAt);
        x76Var.setSingleLine(true);
        linearLayout.addView(x76Var, f2i.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        fwe.X(textView2, eve.t6, aveVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, f2i.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, f2i.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = b50.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, pm.M(21.0f), pm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        jm2 jm2Var = new jm2(0, b50.e(context, R.drawable.mini_gram_72));
        jm2Var.d = false;
        jm2Var.c(pm.M(18.0f));
        jm2Var.s = pm.M(0.5f);
        spannableString2.setSpan(jm2Var, 0, spannableString2.length(), 33);
    }

    public static mm2 a(int i, String str) {
        if (i != 44) {
            return l8a.b(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        mm2 mm2Var = (mm2) hashMap.get(str);
        if (mm2Var != null) {
            return mm2Var;
        }
        HashMap hashMap2 = I;
        mm2 b = l8a.b(44, str);
        hashMap2.put(str, b);
        return b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawRect(md6.a0 ? 0.0f : pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(72.0f) : 0), getMeasuredHeight(), eve.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

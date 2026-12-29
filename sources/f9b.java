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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f9b extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final cg0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final od6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public f9b(int i, ule uleVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        v91 v91Var = new v91(this, context, uleVar);
        addView(v91Var, euh.p(72, -1, 0.0f, ex7.z1));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(46.0f));
        v91Var.addView(cg0Var, euh.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new sd0((ule) null);
        cg0 cg0Var2 = new cg0(context);
        this.c = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(46.0f));
        v91Var.addView(cg0Var2, euh.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, euh.p(-2, -1, 1.0f, ex7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(nm.o());
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = euh.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        od6 od6Var = new od6(context, null);
        this.n = od6Var;
        ane.X(od6Var, i2, uleVar);
        od6Var.setTextSize(1, 13.0f);
        od6Var.setEllipsize(truncateAt);
        od6Var.setSingleLine(true);
        linearLayout.addView(od6Var, euh.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        ane.X(textView2, yle.t6, uleVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, euh.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, euh.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = h50.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, nm.M(21.0f), nm.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        to2 to2Var = new to2(0, h50.e(context, R.drawable.mini_gram_72));
        to2Var.d = false;
        to2Var.c(nm.M(18.0f));
        to2Var.s = nm.M(0.5f);
        spannableString2.setSpan(to2Var, 0, spannableString2.length(), 33);
    }

    public static wo2 a(int i, String str) {
        if (i != 44) {
            return gja.b(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        wo2 wo2Var = (wo2) hashMap.get(str);
        if (wo2Var != null) {
            return wo2Var;
        }
        HashMap hashMap2 = I;
        wo2 b = gja.b(44, str);
        hashMap2.put(str, b);
        return b;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawRect(fj6.a0 ? 0.0f : nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(72.0f) : 0), getMeasuredHeight(), yle.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

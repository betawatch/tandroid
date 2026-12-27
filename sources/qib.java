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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qib extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final je0 b;
    public final vg0 c;
    public final vg0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final pj6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public qib(int i, krd krdVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        za1 za1Var = new za1(this, context, krdVar);
        addView(za1Var, tzg.p(72, -1, 0.0f, e38.z1));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        za1Var.addView(vg0Var, tzg.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new je0((krd) null);
        vg0 vg0Var2 = new vg0(context);
        this.c = vg0Var2;
        vg0Var2.setRoundRadius(an.M(46.0f));
        za1Var.addView(vg0Var2, tzg.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, tzg.p(-2, -1, 1.0f, e38.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(an.o());
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = tzg.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        pj6 pj6Var = new pj6(context, null);
        this.n = pj6Var;
        qsd.X(pj6Var, i2, krdVar);
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setEllipsize(truncateAt);
        pj6Var.setSingleLine(true);
        linearLayout.addView(pj6Var, tzg.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        qsd.X(textView2, ord.t6, krdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, tzg.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, tzg.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = w50.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, an.M(21.0f), an.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        hr2 hr2Var = new hr2(0, w50.e(context, R.drawable.mini_gram_72));
        hr2Var.d = false;
        hr2Var.c(an.M(18.0f));
        hr2Var.s = an.M(0.5f);
        spannableString2.setSpan(hr2Var, 0, spannableString2.length(), 33);
    }

    public static kr2 a(int i, String str) {
        if (i != 44) {
            return ura.a(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        kr2 kr2Var = (kr2) hashMap.get(str);
        if (kr2Var != null) {
            return kr2Var;
        }
        HashMap hashMap2 = I;
        kr2 a = ura.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawRect(qo6.a0 ? 0.0f : an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(72.0f) : 0), getMeasuredHeight(), ord.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

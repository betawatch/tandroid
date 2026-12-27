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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rhb extends LinearLayout {
    public static HashMap I;
    public boolean H;
    public final int a;
    public final je0 b;
    public final vg0 c;
    public final vg0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final nj6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public rhb(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        ya1 ya1Var = new ya1(this, context, bqdVar);
        addView(ya1Var, hyg.p(72, -1, 0.0f, q28.z1));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        ya1Var.addView(vg0Var, hyg.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new je0((bqd) null);
        vg0 vg0Var2 = new vg0(context);
        this.c = vg0Var2;
        vg0Var2.setRoundRadius(an.M(46.0f));
        ya1Var.addView(vg0Var2, hyg.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, hyg.p(-2, -1, 1.0f, q28.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(an.o());
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = hyg.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        nj6 nj6Var = new nj6(context, null);
        this.n = nj6Var;
        hrd.X(nj6Var, i2, bqdVar);
        nj6Var.setTextSize(1, 13.0f);
        nj6Var.setEllipsize(truncateAt);
        nj6Var.setSingleLine(true);
        linearLayout.addView(nj6Var, hyg.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        hrd.X(textView2, fqd.t6, bqdVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, hyg.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, hyg.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = w50.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, an.M(21.0f), an.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        gr2 gr2Var = new gr2(0, w50.e(context, R.drawable.mini_gram_72));
        gr2Var.d = false;
        gr2Var.c(an.M(18.0f));
        gr2Var.s = an.M(0.5f);
        spannableString2.setSpan(gr2Var, 0, spannableString2.length(), 33);
    }

    public static jr2 a(int i, String str) {
        if (i != 44) {
            return vqa.a(i, str);
        }
        HashMap hashMap = I;
        if (hashMap == null) {
            hashMap = new HashMap();
            I = hashMap;
        }
        jr2 jr2Var = (jr2) hashMap.get(str);
        if (jr2Var != null) {
            return jr2Var;
        }
        HashMap hashMap2 = I;
        jr2 a = vqa.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H) {
            canvas.drawRect(oo6.a0 ? 0.0f : an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(72.0f) : 0), getMeasuredHeight(), fqd.h0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

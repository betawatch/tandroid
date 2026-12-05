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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m6b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final pc0 b;
    public final bf0 c;
    public final bf0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final ya6 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public m6b(int i, hvb hvbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        b91 b91Var = new b91(this, context, hvbVar);
        addView(b91Var, j0f.p(72, -1, 0.0f, rt7.z1));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setRoundRadius(pl.M(46.0f));
        b91Var.addView(bf0Var, j0f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new pc0((hvb) null);
        bf0 bf0Var2 = new bf0(context);
        this.c = bf0Var2;
        bf0Var2.setRoundRadius(pl.M(46.0f));
        b91Var.addView(bf0Var2, j0f.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, j0f.p(-2, -1, 1.0f, rt7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(pl.o());
        int i2 = lvb.G6;
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = j0f.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        ya6 ya6Var = new ya6(context, null);
        this.n = ya6Var;
        jwb.X(ya6Var, i2, hvbVar);
        ya6Var.setTextSize(1, 13.0f);
        ya6Var.setEllipsize(truncateAt);
        ya6Var.setSingleLine(true);
        linearLayout.addView(ya6Var, j0f.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        jwb.X(textView2, lvb.z6, hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, j0f.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(pl.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, j0f.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = a10.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, pl.M(21.0f), pl.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        no2 no2Var = new no2(0, a10.e(context, R.drawable.mini_gram_72));
        no2Var.d = false;
        no2Var.c(pl.M(18.0f));
        no2Var.s = pl.M(0.5f);
        spannableString2.setSpan(no2Var, 0, spannableString2.length(), 33);
    }

    public static qo2 a(int i, String str) {
        if (i != 44) {
            return aga.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        qo2 qo2Var = (qo2) hashMap.get(str);
        if (qo2Var != null) {
            return qo2Var;
        }
        HashMap hashMap2 = F;
        qo2 a = aga.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(ag6.a0 ? 0.0f : pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(72.0f) : 0), getMeasuredHeight(), lvb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

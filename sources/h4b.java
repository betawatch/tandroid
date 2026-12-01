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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class h4b extends LinearLayout {
    public static HashMap F;
    public boolean E;
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final ne0 d;
    public int e;
    public final TextView f;
    public final LinearLayout.LayoutParams h;
    public final t96 n;
    public final TextView r;
    public final TextView s;
    public final SpannableString w;
    public final SpannableString x;
    public boolean y;

    public h4b(int i, atb atbVar, Context context) {
        super(context);
        this.e = 1;
        this.a = i;
        setOrientation(0);
        o81 o81Var = new o81(this, context, atbVar);
        addView(o81Var, vxe.p(72, -1, 0.0f, or7.z1));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(46.0f));
        o81Var.addView(ne0Var, vxe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.b = new bc0((atb) null);
        ne0 ne0Var2 = new ne0(context);
        this.c = ne0Var2;
        ne0Var2.setRoundRadius(gl.M(46.0f));
        o81Var.addView(ne0Var2, vxe.d(46, 46.0f, 16, 13.0f, 0.0f, 13.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(19);
        addView(linearLayout, vxe.p(-2, -1, 1.0f, or7.D1));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTypeface(gl.o());
        int i2 = etb.G6;
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 16.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        LinearLayout.LayoutParams k = vxe.k(0.0f, 0.0f, 0.0f, 4.33f, -1, -2);
        this.h = k;
        linearLayout.addView(textView, k);
        t96 t96Var = new t96(context, null);
        this.n = t96Var;
        cub.X(t96Var, i2, atbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setEllipsize(truncateAt);
        t96Var.setSingleLine(true);
        linearLayout.addView(t96Var, vxe.k(0.0f, 0.0f, 0.0f, 0.33f, -1, -2));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        cub.X(textView2, etb.z6, atbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        linearLayout.addView(textView2, vxe.o(-1, -2));
        TextView textView3 = new TextView(context);
        this.s = textView3;
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 15.3f);
        textView3.setGravity(5);
        addView(textView3, vxe.q(-2, -2, 0.0f, 21, 8, 0, 20, 0));
        SpannableString spannableString = new SpannableString("⭐️");
        this.w = spannableString;
        Drawable e = m00.e(context, R.drawable.star_small_inner);
        e.setBounds(0, 0, gl.M(21.0f), gl.M(21.0f));
        spannableString.setSpan(new ImageSpan(e), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("TON");
        this.x = spannableString2;
        zn2 zn2Var = new zn2(0, m00.e(context, R.drawable.mini_gram_72));
        zn2Var.d = false;
        zn2Var.c(gl.M(18.0f));
        zn2Var.s = gl.M(0.5f);
        spannableString2.setSpan(zn2Var, 0, spannableString2.length(), 33);
    }

    public static co2 a(int i, String str) {
        if (i != 44) {
            return eea.a(i, str);
        }
        HashMap hashMap = F;
        if (hashMap == null) {
            hashMap = new HashMap();
            F = hashMap;
        }
        co2 co2Var = (co2) hashMap.get(str);
        if (co2Var != null) {
            return co2Var;
        }
        HashMap hashMap2 = F;
        co2 a = eea.a(44, str);
        hashMap2.put(str, a);
        return a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawRect(ue6.a0 ? 0.0f : gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(72.0f) : 0), getMeasuredHeight(), etb.j0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.y ? 71.0f : 58.0f), TLObject.FLAG_30));
    }
}

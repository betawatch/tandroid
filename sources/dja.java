// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dja extends FrameLayout {
    public final TextView a;
    public final yj9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ xja f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dja(xja xjaVar, Context context, boolean z) {
        super(context);
        this.f = xjaVar;
        LinearLayout j = dg9.j(context, 0);
        addView(j, mgf.e(-2, -2, z ? 3 : 17));
        yj9 yj9Var = new yj9(context);
        this.b = yj9Var;
        yj9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = l8c.Ff;
        h8c h8cVar = xjaVar.d1;
        n9c.s(yj9Var, i, h8cVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(yj9Var, mgf.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        n9c.X(textView, i, h8cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, mgf.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.Hf, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.e(24, 24, 21));
    }

    public final void a(String str, boolean z) {
        this.a.setText(str);
        b(z);
    }

    public final void b(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        this.d = z ? 1.0f : 0.0f;
        float M = (1.0f - this.d) * cn.M(-8.0f);
        yj9 yj9Var = this.b;
        yj9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * cn.M(-8.0f));
        yj9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
    }
}

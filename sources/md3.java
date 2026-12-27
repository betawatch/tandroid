// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class md3 extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;
    public final TextView d;
    public boolean e;

    public md3(wd3 wd3Var, Context context) {
        super(context);
        hrd.h(fqd.X5, null, this);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.d(28, 28.0f, (oo6.a0 ? 5 : 3) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(2.0f);
        addView(linearLayout, hyg.i(-1.0f, -2.0f, (oo6.a0 ? 5 : 3) | 16, 64.0f, 0.0f, 20.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        if (oo6.a0) {
            linearLayout2.setGravity(5);
        }
        linearLayout2.setWeightSum(2.0f);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        int i = fqd.A6;
        hrd.X(textView, i, null);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        textView.setLines(1);
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.arrow_more);
        hrd.s(imageView2, i, null, PorterDuff.Mode.MULTIPLY);
        imageView2.setTranslationY(an.M(1.0f));
        imageView2.setVisibility(8);
        if (oo6.a0) {
            linearLayout2.addView(imageView2, hyg.t(16, 16, 21, 3, 0, 0, 0));
            linearLayout2.addView(textView, hyg.r(-2, -2, 21));
        } else {
            linearLayout2.addView(textView, hyg.r(-2, -2, 16));
            linearLayout2.addView(imageView2, hyg.t(16, 16, 16, 3, 0, 0, 0));
        }
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 16.0f);
        hrd.X(textView2, fqd.i6, null);
        textView2.setGravity(oo6.a0 ? 3 : 5);
        if (oo6.a0) {
            linearLayout.addView(textView2, hyg.r(-2, -2, 19));
            linearLayout.addView(linearLayout2, hyg.p(0, -2, 2.0f, 21));
        } else {
            linearLayout.addView(linearLayout2, hyg.p(0, -2, 2.0f, 16));
            linearLayout.addView(textView2, hyg.r(-2, -2, 21));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(64.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(64.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }
}

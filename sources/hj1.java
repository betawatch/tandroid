// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hj1 extends FrameLayout {
    public final int a;
    public final bqd b;
    public final vg0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public hj1(int i, bqd bqdVar, Context context) {
        super(context);
        this.a = i;
        this.b = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(46.0f));
        addView(vg0Var, hyg.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = an.M(11.0f);
        int i2 = fqd.X5;
        Drawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        view.setBackground(I);
        hrd.j(view, I, M2, null, bqdVar);
        addView(view, hyg.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = an.M(9.665f);
        int i3 = fqd.dk;
        Drawable I2 = fqd.I(M3, fqd.u0(i3, bqdVar));
        drd M4 = hrd.M(i3);
        view2.setBackground(I2);
        hrd.j(view2, I2, M4, null, bqdVar);
        addView(view2, hyg.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, hyg.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        q28.i(textView);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = l;
        l.setMaxLines(1);
        l.setSingleLine(true);
        l.setEllipsize(truncateAt);
        l.setTextSize(1, 14.0f);
        hrd.X(l, fqd.t6, bqdVar);
        linearLayout.addView(l, hyg.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        hrd.s(imageView2, fqd.G6, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(an.M(72.0f), getHeight() - 1, getWidth(), getHeight(), fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
    }
}

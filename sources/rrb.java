// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rrb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final kp d;
    public final kp e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public rrb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        setWillNotDraw(false);
        paint.setColor(-16777216);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.filled_link);
        imageView.setColorFilter(new PorterDuffColorFilter(-15033089, PorterDuff.Mode.SRC_IN));
        addView(imageView, eff.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new al2(cn.M(20.0f), cn.M(2.4f), -15033089));
        addView(imageView2, eff.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.d = kpVar;
        kpVar.setTextColor(-15033089);
        kpVar.setTextSize(cn.M(14.21f));
        kpVar.setTypeface(cn.o());
        kpVar.setEllipsizeByGradient(true);
        jp drawable = kpVar.getDrawable();
        Point point = cn.q;
        drawable.N = point.x;
        addView(kpVar, eff.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.e = kpVar2;
        kpVar2.setTextColor(-8355712);
        kpVar2.setTextSize(cn.M(14.21f));
        kpVar2.setEllipsizeByGradient(true);
        kpVar2.getDrawable().N = point.x;
        addView(kpVar2, eff.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = kpVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        do6 do6Var = new do6(cn.M(200.0f), kpVar);
        do6Var.e = 0.8f;
        do6Var.a(d7c.q1(0.4f, textColor), d7c.q1(0.08f, textColor));
        spannableString.setSpan(do6Var, 0, spannableString.length(), 33);
        int textColor2 = kpVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        do6 do6Var2 = new do6(cn.M(140.0f), kpVar2);
        do6Var2.e = 0.8f;
        do6Var2.a(d7c.q1(0.4f, textColor2), d7c.q1(0.08f, textColor2));
        spannableString2.setSpan(do6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(R.drawable.input_clear);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(d7c.d0(436207615, 1, cn.M(18.0f)));
        addView(imageView3, eff.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float i1 = cn.i1();
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, width, i1, paint);
        canvas.drawRect(0.0f, getHeight() - cn.i1(), getWidth(), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class krb extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final ip d;
    public final ip e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public krb(Context context) {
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
        addView(imageView, hyg.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new sk2(an.M(20.0f), an.M(2.4f), -15033089));
        addView(imageView2, hyg.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.d = ipVar;
        ipVar.setTextColor(-15033089);
        ipVar.setTextSize(an.M(14.21f));
        ipVar.setTypeface(an.o());
        ipVar.setEllipsizeByGradient(true);
        hp drawable = ipVar.getDrawable();
        Point point = an.q;
        drawable.N = point.x;
        addView(ipVar, hyg.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.e = ipVar2;
        ipVar2.setTextColor(-8355712);
        ipVar2.setTextSize(an.M(14.21f));
        ipVar2.setEllipsizeByGradient(true);
        ipVar2.getDrawable().N = point.x;
        addView(ipVar2, hyg.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = ipVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        xn6 xn6Var = new xn6(an.M(200.0f), ipVar);
        xn6Var.e = 0.8f;
        xn6Var.a(fqd.q1(0.4f, textColor), fqd.q1(0.08f, textColor));
        spannableString.setSpan(xn6Var, 0, spannableString.length(), 33);
        int textColor2 = ipVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        xn6 xn6Var2 = new xn6(an.M(140.0f), ipVar2);
        xn6Var2.e = 0.8f;
        xn6Var2.a(fqd.q1(0.4f, textColor2), fqd.q1(0.08f, textColor2));
        spannableString2.setSpan(xn6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(R.drawable.input_clear);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(fqd.d0(436207615, 1, an.M(18.0f)));
        addView(imageView3, hyg.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float i1 = an.i1();
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, width, i1, paint);
        canvas.drawRect(0.0f, getHeight() - an.i1(), getWidth(), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }
}

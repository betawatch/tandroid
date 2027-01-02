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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class g6b extends FrameLayout {
    public final Paint a;
    public final ImageView b;
    public final ImageView c;
    public final xo d;
    public final xo e;
    public final ImageView f;
    public final SpannableString h;
    public final SpannableString n;

    public g6b(Context context) {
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
        addView(imageView, f2i.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setBackground(new zf2(pm.M(20.0f), pm.M(2.4f), -15033089));
        addView(imageView2, f2i.d(48, 48.0f, 19, 9.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.d = xoVar;
        xoVar.setTextColor(-15033089);
        xoVar.setTextSize(pm.M(14.21f));
        xoVar.setTypeface(pm.o());
        xoVar.setEllipsizeByGradient(true);
        wo drawable = xoVar.getDrawable();
        Point point = pm.q;
        drawable.N = point.x;
        addView(xoVar, f2i.d(-1, 24.0f, 55, 57.0f, 2.33f, 48.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.e = xoVar2;
        xoVar2.setTextColor(-8355712);
        xoVar2.setTextSize(pm.M(14.21f));
        xoVar2.setEllipsizeByGradient(true);
        xoVar2.getDrawable().N = point.x;
        addView(xoVar2, f2i.d(-1, 24.0f, 55, 57.0f, 20.66f, 48.0f, 0.0f));
        int textColor = xoVar.getTextColor();
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        hc6 hc6Var = new hc6(pm.M(200.0f), xoVar);
        hc6Var.e = 0.8f;
        hc6Var.a(eve.q1(0.4f, textColor), eve.q1(0.08f, textColor));
        spannableString.setSpan(hc6Var, 0, spannableString.length(), 33);
        int textColor2 = xoVar2.getTextColor();
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        hc6 hc6Var2 = new hc6(pm.M(140.0f), xoVar2);
        hc6Var2.e = 0.8f;
        hc6Var2.a(eve.q1(0.4f, textColor2), eve.q1(0.08f, textColor2));
        spannableString2.setSpan(hc6Var2, 0, spannableString2.length(), 33);
        ImageView imageView3 = new ImageView(context);
        this.f = imageView3;
        imageView3.setColorFilter(new PorterDuffColorFilter(1694498815, PorterDuff.Mode.MULTIPLY));
        imageView3.setImageResource(R.drawable.input_clear);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(eve.d0(436207615, 1, pm.M(18.0f)));
        addView(imageView3, f2i.d(48, 48.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float i1 = pm.i1();
        Paint paint = this.a;
        canvas.drawRect(0.0f, 0.0f, width, i1, paint);
        canvas.drawRect(0.0f, getHeight() - pm.i1(), getWidth(), getHeight(), paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }
}

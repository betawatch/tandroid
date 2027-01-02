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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class dh1 extends FrameLayout {
    public final int a;
    public final ave b;
    public final vf0 c;
    public final View d;
    public final View e;
    public final ImageView f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;

    public dh1(int i, ave aveVar, Context context) {
        super(context);
        this.a = i;
        this.b = aveVar;
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(46.0f));
        addView(vf0Var, f2i.d(46, 46.0f, 19, 13.0f, 0.0f, 13.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        int M = pm.M(11.0f);
        int i2 = eve.X5;
        Drawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        view.setBackground(I);
        fwe.j(view, I, M2, null, aveVar);
        addView(view, f2i.d(22, 22.0f, 19, 40.0f, 15.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.e = view2;
        int M3 = pm.M(9.665f);
        int i3 = eve.dk;
        Drawable I2 = eve.I(M3, eve.u0(i3, aveVar));
        bwe M4 = fwe.M(i3);
        view2.setBackground(I2);
        fwe.j(view2, I2, M4, null, aveVar);
        addView(view2, f2i.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleX(0.6f);
        imageView.setScaleY(0.6f);
        addView(imageView, f2i.b(19.33f, 19.33f, 19, 41.33f, 15.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.d(-1, -2.0f, 55, 66.0f, 8.66f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        fwe.X(textView, eve.A6, aveVar);
        jq7.i(textView);
        TextView i4 = dja.i(linearLayout, textView, f2i.t(-1, -2, 55, 6, 0, 24, 0), context);
        this.n = i4;
        i4.setMaxLines(1);
        i4.setSingleLine(true);
        i4.setEllipsize(truncateAt);
        i4.setTextSize(1, 14.0f);
        fwe.X(i4, eve.t6, aveVar);
        linearLayout.addView(i4, f2i.t(-1, -2, 55, 6, 1, 24, 0));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        fwe.s(imageView2, eve.G6, aveVar, PorterDuff.Mode.SRC_IN);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView2, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.s) {
            canvas.drawRect(pm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
    }
}

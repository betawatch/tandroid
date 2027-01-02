// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n14 extends FrameLayout implements xue {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final View c;
    public final View d;
    public final Object e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n14(d24 d24Var, Context context) {
        super(context);
        this.f = d24Var;
        ewe eweVar = fwe.a;
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = eve.xf;
        ave aveVar = d24Var.d2;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.d = textView;
        vd4.v(16.0f, 2131747743, 1, textView, null);
        fwe.X(textView, i, aveVar);
        addView(textView, f2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, aveVar);
        this.e = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(d24Var.x(eve.b6));
        addView(radialProgressView, f2i.e(-2, -2, 17));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        byte b = this.a;
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            ((ImageView) this.c).setVisibility(z ? 8 : 0);
            ((TextView) this.d).setVisibility(z ? 8 : 0);
            ((RadialProgressView) this.e).setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                if (this.b) {
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(2.0f), (Paint) this.e);
                }
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.b ? (int) (qm8.E(8.0f, r0 - r4.f1, 3) * 1.7f) : ((d24) this.f).l0.getMeasuredHeight() - pm.M(80.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // xue
    public final void updateColors() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                try {
                    ((RadialProgressView) obj).setProgressColor(((d24) this.f).x(eve.b6));
                    invalidate();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                try {
                    ((Paint) obj).setColor(eve.v0(null, eve.U6, false));
                    invalidate();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
        }
    }

    private final void a(HashSet hashSet) {
    }

    private final void b(HashSet hashSet) {
    }

    public n14(Context context, float f) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.b = true;
        this.f = new md0((ave) null);
        vf0 vf0Var = new vf0(getContext());
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(f));
        eo8 eo8Var = new eo8(context);
        TextPaint textPaint = new TextPaint(1);
        eo8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = eve.U6;
        textPaint.setColor(eve.v0(null, i, false));
        s98.n(textPaint, pm.M(11.5f));
        this.d = eo8Var;
        eo8Var.setAlpha(0.0f);
        addView(vf0Var, f2i.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(eo8Var, f2i.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(eve.v0(null, i, false));
    }
}

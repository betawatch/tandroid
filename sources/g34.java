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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g34 extends FrameLayout implements tue {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final View c;
    public final View d;
    public final Object e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g34(w34 w34Var, Context context) {
        super(context);
        this.f = w34Var;
        awe aweVar = bwe.a;
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = ave.xf;
        wue wueVar = w34Var.d2;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.d = textView;
        of4.v(16.0f, 2131747743, 1, textView, null);
        bwe.X(textView, i, wueVar);
        addView(textView, g2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, wueVar);
        this.e = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(w34Var.x(ave.b6));
        addView(radialProgressView, g2i.e(-2, -2, 17));
    }

    @Override // tue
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.b ? (int) (qp8.E(8.0f, r0 - r4.f1, 3) * 1.7f) : ((w34) this.f).l0.getMeasuredHeight() - pm.M(80.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tue
    public final void updateColors() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                try {
                    ((RadialProgressView) obj).setProgressColor(((w34) this.f).x(ave.b6));
                    invalidate();
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    ((Paint) obj).setColor(ave.v0(null, ave.U6, false));
                    invalidate();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
        }
    }

    private final void a(HashSet hashSet) {
    }

    private final void b(HashSet hashSet) {
    }

    public g34(Context context, float f) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.b = true;
        this.f = new nd0((wue) null);
        wf0 wf0Var = new wf0(getContext());
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(f));
        fr8 fr8Var = new fr8(context);
        TextPaint textPaint = new TextPaint(1);
        fr8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = ave.U6;
        textPaint.setColor(ave.v0(null, i, false));
        dd8.n(textPaint, pm.M(11.5f));
        this.d = fr8Var;
        fr8Var.setAlpha(0.0f);
        addView(wf0Var, g2i.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(fr8Var, g2i.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(ave.v0(null, i, false));
    }
}

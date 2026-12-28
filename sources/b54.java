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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b54 extends FrameLayout implements tie {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final View c;
    public final View d;
    public final Object e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b54(t54 t54Var, Context context) {
        super(context);
        this.f = t54Var;
        bke bkeVar = cke.a;
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = aje.xf;
        wie wieVar = t54Var.d2;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, nqh.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.d = textView;
        rh4.u(16.0f, 2131747776, 1, textView, null);
        cke.X(textView, i, wieVar);
        addView(textView, nqh.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, wieVar);
        this.e = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(t54Var.x(aje.b6));
        addView(radialProgressView, nqh.e(-2, -2, 17));
    }

    @Override // tie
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
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - nm.M(2.0f), (Paint) this.e);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.b ? (int) (vs8.E(8.0f, r0 - r4.f1, 3) * 1.7f) : ((t54) this.f).l0.getMeasuredHeight() - nm.M(80.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tie
    public final void updateColors() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                try {
                    ((RadialProgressView) obj).setProgressColor(((t54) this.f).x(aje.b6));
                    invalidate();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                try {
                    ((Paint) obj).setColor(aje.v0(null, aje.U6, false));
                    invalidate();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
        }
    }

    private final void a(HashSet hashSet) {
    }

    private final void b(HashSet hashSet) {
    }

    public b54(Context context, float f) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.b = true;
        this.f = new sd0((wie) null);
        cg0 cg0Var = new cg0(getContext());
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(f));
        lu8 lu8Var = new lu8(context);
        TextPaint textPaint = new TextPaint(1);
        lu8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = aje.U6;
        textPaint.setColor(aje.v0(null, i, false));
        g59.o(textPaint, nm.M(11.5f));
        this.d = lu8Var;
        lu8Var.setAlpha(0.0f);
        addView(cg0Var, nqh.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(lu8Var, nqh.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(aje.v0(null, i, false));
    }
}

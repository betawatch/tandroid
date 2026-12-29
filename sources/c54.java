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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c54 extends FrameLayout implements rle {
    public static final /* synthetic */ int h = 0;
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final View c;
    public final View d;
    public final Object e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c54(u54 u54Var, Context context) {
        super(context);
        this.f = u54Var;
        zme zmeVar = ane.a;
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = yle.xf;
        ule uleVar = u54Var.d2;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, euh.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.d = textView;
        sh4.u(16.0f, 2131747743, 1, textView, null);
        ane.X(textView, i, uleVar);
        addView(textView, euh.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, uleVar);
        this.e = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(u54Var.x(yle.b6));
        addView(radialProgressView, euh.e(-2, -2, 17));
    }

    @Override // rle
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.b ? (int) (nu8.E(8.0f, r0 - r4.f1, 3) * 1.7f) : ((u54) this.f).l0.getMeasuredHeight() - nm.M(80.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // rle
    public final void updateColors() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                try {
                    ((RadialProgressView) obj).setProgressColor(((u54) this.f).x(yle.b6));
                    invalidate();
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                try {
                    ((Paint) obj).setColor(yle.v0(null, yle.U6, false));
                    invalidate();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
        }
    }

    private final void a(HashSet hashSet) {
    }

    private final void b(HashSet hashSet) {
    }

    public c54(Context context, float f) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.b = true;
        this.f = new sd0((ule) null);
        cg0 cg0Var = new cg0(getContext());
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(f));
        ew8 ew8Var = new ew8(context);
        TextPaint textPaint = new TextPaint(1);
        ew8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = yle.U6;
        textPaint.setColor(yle.v0(null, i, false));
        y69.o(textPaint, nm.M(11.5f));
        this.d = ew8Var;
        ew8Var.setAlpha(0.0f);
        addView(cg0Var, euh.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(ew8Var, euh.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(yle.v0(null, i, false));
    }
}

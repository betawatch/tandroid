// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o65 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public float b;
    public final KeyEvent.Callback c;

    public o65(Context context, LinearLayout linearLayout) {
        super(context);
        this.b = 1.0f;
        this.c = linearLayout;
        addView(linearLayout);
    }

    public final void a(float f) {
        this.b = f;
        setAlpha(Math.max(0.0f, Math.min(1.0f, (Math.max(0.0f, Math.min(1.0f, f)) - 0.15f) / 0.7f)));
        requestLayout();
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 0:
                float f = this.b;
                if (f >= 1.0f) {
                    return super.drawChild(canvas, view, j);
                }
                float max = Math.max(0.01f, f);
                canvas.save();
                canvas.scale(max, max, view.getLeft(), getHeight() / 2.0f);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 1:
                super.onAttachedToWindow();
                u51.a(((wkb) this.c).c, new k00(this, (byte) 22));
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 1:
                super.onDetachedFromWindow();
                u51.h(((wkb) this.c).c);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                int round = Math.round(cn.M(4.0f) * this.b);
                LinearLayout linearLayout = (LinearLayout) this.c;
                linearLayout.layout(round, 0, linearLayout.getMeasuredWidth() + round, linearLayout.getMeasuredHeight());
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                ((LinearLayout) this.c).measure(0, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                setMeasuredDimension(Math.round((cn.M(4.0f) + r3.getMeasuredWidth()) * this.b), View.MeasureSpec.getSize(i2));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o65(wkb wkbVar, Context context, float f) {
        super(context);
        this.c = wkbVar;
        this.b = f;
    }
}

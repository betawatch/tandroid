// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cbc extends FrameLayout implements kvb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ jbc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbc(jbc jbcVar, Context context) {
        super(context);
        this.d = jbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(svb.w0(svb.h5, jbcVar.H0));
        svb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jbc jbcVar = this.d;
        float B0 = jbcVar.B0(true);
        float W1 = ul.W1(t1f.a(B0 / ul.O(24.0f), 0.0f, 1.0f), 0, ul.M(12.0f));
        jbcVar.s1.setTranslationY(Math.max(ul.m, B0));
        boolean z = B0 <= ((float) ul.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            ul.p3(jbcVar.getWindow(), ul.B(z ? svb.w0(svb.h5, jbcVar.H0) : svb.v(svb.w0(svb.s8, jbcVar.H0), 855638016)) > 0.721f);
        }
        jbcVar.E.setTranslationY(Math.max(jbcVar.E.getHeight() + ul.M(56.0f) + ul.m, B0) + getTranslationY() + ((-r1.getTop()) - jbcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = ul.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + W1);
        this.a.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jbc jbcVar = this.d;
        eub eubVar = jbcVar.F1;
        ttb ttbVar = jbcVar.E1;
        if (ttbVar != null && eubVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + ttbVar.w());
            }
            if (ttbVar.w() && eubVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = eubVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new tz((byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        jbc jbcVar = this.d;
        jbcVar.E.setTranslationY(Math.max(jbcVar.E.getHeight() + ul.M(56.0f) + ul.m, jbcVar.B0(true)) + ((-r0.getTop()) - jbcVar.E.getHeight()) + f);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.b.setColor(svb.w0(svb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

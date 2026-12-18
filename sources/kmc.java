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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kmc extends FrameLayout implements c6c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ rmc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmc(rmc rmcVar, Context context) {
        super(context);
        this.d = rmcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(j6c.u0(j6c.b5, rmcVar.K0));
        j6c.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rmc rmcVar = this.d;
        float B0 = rmcVar.B0(true);
        float X1 = cm.X1(dff.a(B0 / cm.O(24.0f), 0.0f, 1.0f), 0, cm.M(12.0f));
        rmcVar.v1.setTranslationY(Math.max(cm.m, B0));
        boolean z = B0 <= ((float) cm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            cm.q3(rmcVar.getWindow(), cm.B(z ? j6c.u0(j6c.b5, rmcVar.K0) : j6c.s(j6c.u0(j6c.m8, rmcVar.K0), 855638016)) > 0.721f);
        }
        rmcVar.H.setTranslationY(Math.max(rmcVar.H.getHeight() + cm.M(56.0f) + cm.m, B0) + getTranslationY() + ((-r1.getTop()) - rmcVar.H.getHeight()));
        this.a.rewind();
        RectF rectF = cm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        rmc rmcVar = this.d;
        v4c v4cVar = rmcVar.I1;
        k4c k4cVar = rmcVar.H1;
        if (k4cVar != null && v4cVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + k4cVar.w());
            }
            if (k4cVar.w() && v4cVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = v4cVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new f00((byte) 17));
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
        rmc rmcVar = this.d;
        rmcVar.H.setTranslationY(Math.max(rmcVar.H.getHeight() + cm.M(56.0f) + cm.m, rmcVar.B0(true)) + ((-r0.getTop()) - rmcVar.H.getHeight()) + f);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.b.setColor(j6c.u0(j6c.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

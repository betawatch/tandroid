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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qbc extends FrameLayout implements bwb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ xbc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbc(xbc xbcVar, Context context) {
        super(context);
        this.d = xbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(jwb.w0(jwb.h5, xbcVar.H0));
        jwb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xbc xbcVar = this.d;
        float B0 = xbcVar.B0(true);
        float X1 = am.X1(i2f.a(B0 / am.O(24.0f), 0.0f, 1.0f), 0, am.M(12.0f));
        xbcVar.s1.setTranslationY(Math.max(am.m, B0));
        boolean z = B0 <= ((float) am.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            am.q3(xbcVar.getWindow(), am.B(z ? jwb.w0(jwb.h5, xbcVar.H0) : jwb.v(jwb.w0(jwb.s8, xbcVar.H0), 855638016)) > 0.721f);
        }
        xbcVar.E.setTranslationY(Math.max(xbcVar.E.getHeight() + am.M(56.0f) + am.m, B0) + getTranslationY() + ((-r1.getTop()) - xbcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = am.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xbc xbcVar = this.d;
        wub wubVar = xbcVar.F1;
        lub lubVar = xbcVar.E1;
        if (lubVar != null && wubVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + lubVar.w());
            }
            if (lubVar.w() && wubVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = wubVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new yz((byte) 17));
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
        xbc xbcVar = this.d;
        xbcVar.E.setTranslationY(Math.max(xbcVar.E.getHeight() + am.M(56.0f) + am.m, xbcVar.B0(true)) + ((-r0.getTop()) - xbcVar.E.getHeight()) + f);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.b.setColor(jwb.w0(jwb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

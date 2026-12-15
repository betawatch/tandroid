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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sdc extends FrameLayout implements xxb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ zdc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdc(zdc zdcVar, Context context) {
        super(context);
        this.d = zdcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(eyb.u0(eyb.b5, zdcVar.H0));
        eyb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zdc zdcVar = this.d;
        float B0 = zdcVar.B0(true);
        float X1 = bm.X1(o4f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        zdcVar.s1.setTranslationY(Math.max(bm.m, B0));
        boolean z = B0 <= ((float) bm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            bm.q3(zdcVar.getWindow(), bm.B(z ? eyb.u0(eyb.b5, zdcVar.H0) : eyb.s(eyb.u0(eyb.m8, zdcVar.H0), 855638016)) > 0.721f);
        }
        zdcVar.E.setTranslationY(Math.max(zdcVar.E.getHeight() + bm.M(56.0f) + bm.m, B0) + getTranslationY() + ((-r1.getTop()) - zdcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zdc zdcVar = this.d;
        swb swbVar = zdcVar.F1;
        hwb hwbVar = zdcVar.E1;
        if (hwbVar != null && swbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + hwbVar.w());
            }
            if (hwbVar.w() && swbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = swbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new zz((byte) 17));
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
        zdc zdcVar = this.d;
        zdcVar.E.setTranslationY(Math.max(zdcVar.E.getHeight() + bm.M(56.0f) + bm.m, zdcVar.B0(true)) + ((-r0.getTop()) - zdcVar.E.getHeight()) + f);
    }

    @Override // xxb
    public final void updateColors() {
        try {
            this.b.setColor(eyb.u0(eyb.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

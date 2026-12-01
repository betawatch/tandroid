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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class p8c extends FrameLayout implements xsb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ w8c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8c(w8c w8cVar, Context context) {
        super(context);
        this.d = w8cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(etb.v0(etb.h5, w8cVar.H0));
        etb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        w8c w8cVar = this.d;
        float A0 = w8cVar.A0(true);
        float V1 = gl.V1(bze.a(A0 / gl.O(24.0f), 0.0f, 1.0f), 0, gl.M(12.0f));
        w8cVar.s1.setTranslationY(Math.max(gl.m, A0));
        boolean z = A0 <= ((float) gl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            gl.o3(w8cVar.getWindow(), gl.B(z ? etb.v0(etb.h5, w8cVar.H0) : etb.v(etb.v0(etb.s8, w8cVar.H0), 855638016)) > 0.721f);
        }
        w8cVar.E.setTranslationY(Math.max(w8cVar.E.getHeight() + gl.M(56.0f) + gl.m, A0) + getTranslationY() + ((-r1.getTop()) - w8cVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w8c w8cVar = this.d;
        rrb rrbVar = w8cVar.F1;
        grb grbVar = w8cVar.E1;
        if (grbVar != null && rrbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + grbVar.w());
            }
            if (grbVar.w() && rrbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = rrbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new az((byte) 17));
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
        w8c w8cVar = this.d;
        w8cVar.E.setTranslationY(Math.max(w8cVar.E.getHeight() + gl.M(56.0f) + gl.m, w8cVar.A0(true)) + ((-r0.getTop()) - w8cVar.E.getHeight()) + f);
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.b.setColor(etb.v0(etb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

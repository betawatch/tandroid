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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n8c extends FrameLayout implements vsb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ u8c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8c(u8c u8cVar, Context context) {
        super(context);
        this.d = u8cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(ctb.v0(ctb.h5, u8cVar.H0));
        ctb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        u8c u8cVar = this.d;
        float A0 = u8cVar.A0(true);
        float V1 = gl.V1(aze.a(A0 / gl.O(24.0f), 0.0f, 1.0f), 0, gl.M(12.0f));
        u8cVar.s1.setTranslationY(Math.max(gl.m, A0));
        boolean z = A0 <= ((float) gl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            gl.o3(u8cVar.getWindow(), gl.B(z ? ctb.v0(ctb.h5, u8cVar.H0) : ctb.v(ctb.v0(ctb.s8, u8cVar.H0), 855638016)) > 0.721f);
        }
        u8cVar.E.setTranslationY(Math.max(u8cVar.E.getHeight() + gl.M(56.0f) + gl.m, A0) + getTranslationY() + ((-r1.getTop()) - u8cVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u8c u8cVar = this.d;
        prb prbVar = u8cVar.F1;
        erb erbVar = u8cVar.E1;
        if (erbVar != null && prbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + erbVar.w());
            }
            if (erbVar.w() && prbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = prbVar.b(motionEvent);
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
        u8c u8cVar = this.d;
        u8cVar.E.setTranslationY(Math.max(u8cVar.E.getHeight() + gl.M(56.0f) + gl.m, u8cVar.A0(true)) + ((-r0.getTop()) - u8cVar.E.getHeight()) + f);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.b.setColor(ctb.v0(ctb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

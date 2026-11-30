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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b6c extends FrameLayout implements hqb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ i6c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6c(i6c i6cVar, Context context) {
        super(context);
        this.d = i6cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(pqb.v0(pqb.h5, i6cVar.J0));
        pqb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i6c i6cVar = this.d;
        float G0 = i6cVar.G0(true);
        float V1 = gl.V1(bwe.a(G0 / gl.O(24.0f), 0.0f, 1.0f), 0, gl.M(12.0f));
        i6cVar.w1.setTranslationY(Math.max(gl.m, G0));
        boolean z = G0 <= ((float) gl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            gl.o3(i6cVar.getWindow(), gl.B(z ? pqb.v0(pqb.h5, i6cVar.J0) : pqb.v(pqb.v0(pqb.s8, i6cVar.J0), 855638016)) > 0.721f);
        }
        i6cVar.F.setTranslationY(Math.max(i6cVar.F.getHeight() + gl.M(56.0f) + gl.m, G0) + getTranslationY() + ((-r1.getTop()) - i6cVar.F.getHeight()));
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i6c i6cVar = this.d;
        bpb bpbVar = i6cVar.J1;
        qob qobVar = i6cVar.I1;
        if (qobVar != null && bpbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + qobVar.w());
            }
            if (qobVar.w() && bpbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = bpbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new oy((byte) 16));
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
        i6c i6cVar = this.d;
        i6cVar.F.setTranslationY(Math.max(i6cVar.F.getHeight() + gl.M(56.0f) + gl.m, i6cVar.G0(true)) + ((-r0.getTop()) - i6cVar.F.getHeight()) + f);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            this.b.setColor(pqb.v0(pqb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h9c extends FrameLayout implements otb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ o9c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9c(o9c o9cVar, Context context) {
        super(context);
        this.d = o9cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(wtb.v0(wtb.h5, o9cVar.H0));
        wtb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o9c o9cVar = this.d;
        float A0 = o9cVar.A0(true);
        float V1 = ol.V1(yze.a(A0 / ol.O(24.0f), 0.0f, 1.0f), 0, ol.M(12.0f));
        o9cVar.s1.setTranslationY(Math.max(ol.m, A0));
        boolean z = A0 <= ((float) ol.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            ol.o3(o9cVar.getWindow(), ol.B(z ? wtb.v0(wtb.h5, o9cVar.H0) : wtb.v(wtb.v0(wtb.s8, o9cVar.H0), 855638016)) > 0.721f);
        }
        o9cVar.E.setTranslationY(Math.max(o9cVar.E.getHeight() + ol.M(56.0f) + ol.m, A0) + getTranslationY() + ((-r1.getTop()) - o9cVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = ol.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o9c o9cVar = this.d;
        jsb jsbVar = o9cVar.F1;
        yrb yrbVar = o9cVar.E1;
        if (yrbVar != null && jsbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + yrbVar.w());
            }
            if (yrbVar.w() && jsbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jsbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new nz((byte) 17));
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
        o9c o9cVar = this.d;
        o9cVar.E.setTranslationY(Math.max(o9cVar.E.getHeight() + ol.M(56.0f) + ol.m, o9cVar.A0(true)) + ((-r0.getTop()) - o9cVar.E.getHeight()) + f);
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.b.setColor(wtb.v0(wtb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

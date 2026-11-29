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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l6c extends FrameLayout implements tqb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ s6c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6c(s6c s6cVar, Context context) {
        super(context);
        this.d = s6cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(brb.v0(brb.h5, s6cVar.J0));
        brb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        s6c s6cVar = this.d;
        float G0 = s6cVar.G0(true);
        float U1 = hm.U1(owe.a(G0 / hm.N(24.0f), 0.0f, 1.0f), 0, hm.L(12.0f));
        s6cVar.w1.setTranslationY(Math.max(hm.m, G0));
        boolean z = G0 <= ((float) hm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            hm.n3(s6cVar.getWindow(), hm.B(z ? brb.v0(brb.h5, s6cVar.J0) : brb.v(brb.v0(brb.s8, s6cVar.J0), 855638016)) > 0.721f);
        }
        s6cVar.F.setTranslationY(Math.max(s6cVar.F.getHeight() + hm.L(56.0f) + hm.m, G0) + getTranslationY() + ((-r1.getTop()) - s6cVar.F.getHeight()));
        this.a.rewind();
        RectF rectF = hm.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + U1);
        this.a.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s6c s6cVar = this.d;
        npb npbVar = s6cVar.J1;
        cpb cpbVar = s6cVar.I1;
        if (cpbVar != null && npbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + cpbVar.w());
            }
            if (cpbVar.w() && npbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = npbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new oz((byte) 16));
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
        s6c s6cVar = this.d;
        s6cVar.F.setTranslationY(Math.max(s6cVar.F.getHeight() + hm.L(56.0f) + hm.m, s6cVar.G0(true)) + ((-r0.getTop()) - s6cVar.F.getHeight()) + f);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.b.setColor(brb.v0(brb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

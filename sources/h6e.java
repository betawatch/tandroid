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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h6e extends FrameLayout implements ypd {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ o6e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6e(o6e o6eVar, Context context) {
        super(context);
        this.d = o6eVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(fqd.u0(fqd.b5, o6eVar.K0));
        fqd.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        o6e o6eVar = this.d;
        float C0 = o6eVar.C0(true);
        float Y1 = an.Y1(lzg.a(C0 / an.O(24.0f), 0.0f, 1.0f), 0, an.M(12.0f));
        o6eVar.v1.setTranslationY(Math.max(an.m, C0));
        boolean z = C0 <= ((float) an.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            an.s3(o6eVar.getWindow(), an.B(z ? fqd.u0(fqd.b5, o6eVar.K0) : fqd.s(fqd.u0(fqd.m8, o6eVar.K0), 855638016)) > 0.721f);
        }
        o6eVar.H.setTranslationY(Math.max(o6eVar.H.getHeight() + an.M(56.0f) + an.m, C0) + getTranslationY() + ((-r1.getTop()) - o6eVar.H.getHeight()));
        this.a.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o6e o6eVar = this.d;
        sod sodVar = o6eVar.I1;
        hod hodVar = o6eVar.H1;
        if (hodVar != null && sodVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + hodVar.w());
            }
            if (hodVar.w() && sodVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = sodVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new d10((byte) 16));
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
        o6e o6eVar = this.d;
        o6eVar.H.setTranslationY(Math.max(o6eVar.H.getHeight() + an.M(56.0f) + an.m, o6eVar.C0(true)) + ((-r0.getTop()) - o6eVar.H.getHeight()) + f);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.b.setColor(fqd.u0(fqd.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

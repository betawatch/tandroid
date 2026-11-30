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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i7c extends FrameLayout implements qrb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ p7c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7c(p7c p7cVar, Context context) {
        super(context);
        this.d = p7cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(xrb.v0(xrb.h5, p7cVar.J0));
        xrb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p7c p7cVar = this.d;
        float G0 = p7cVar.G0(true);
        float V1 = hl.V1(xxe.a(G0 / hl.O(24.0f), 0.0f, 1.0f), 0, hl.M(12.0f));
        p7cVar.w1.setTranslationY(Math.max(hl.m, G0));
        boolean z = G0 <= ((float) hl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            hl.o3(p7cVar.getWindow(), hl.B(z ? xrb.v0(xrb.h5, p7cVar.J0) : xrb.v(xrb.v0(xrb.s8, p7cVar.J0), 855638016)) > 0.721f);
        }
        p7cVar.F.setTranslationY(Math.max(p7cVar.F.getHeight() + hl.M(56.0f) + hl.m, G0) + getTranslationY() + ((-r1.getTop()) - p7cVar.F.getHeight()));
        this.a.rewind();
        RectF rectF = hl.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p7c p7cVar = this.d;
        jqb jqbVar = p7cVar.J1;
        ypb ypbVar = p7cVar.I1;
        if (ypbVar != null && jqbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + ypbVar.w());
            }
            if (ypbVar.w() && jqbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jqbVar.b(motionEvent);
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
        p7c p7cVar = this.d;
        p7cVar.F.setTranslationY(Math.max(p7cVar.F.getHeight() + hl.M(56.0f) + hl.m, p7cVar.G0(true)) + ((-r0.getTop()) - p7cVar.F.getHeight()) + f);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.b.setColor(xrb.v0(xrb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

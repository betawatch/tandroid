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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i9c extends FrameLayout implements ptb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ p9c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9c(p9c p9cVar, Context context) {
        super(context);
        this.d = p9cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(wtb.v0(wtb.h5, p9cVar.H0));
        wtb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p9c p9cVar = this.d;
        float A0 = p9cVar.A0(true);
        float W1 = pl.W1(yze.a(A0 / pl.O(24.0f), 0.0f, 1.0f), 0, pl.M(12.0f));
        p9cVar.s1.setTranslationY(Math.max(pl.m, A0));
        boolean z = A0 <= ((float) pl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            pl.p3(p9cVar.getWindow(), pl.B(z ? wtb.v0(wtb.h5, p9cVar.H0) : wtb.v(wtb.v0(wtb.s8, p9cVar.H0), 855638016)) > 0.721f);
        }
        p9cVar.E.setTranslationY(Math.max(p9cVar.E.getHeight() + pl.M(56.0f) + pl.m, A0) + getTranslationY() + ((-r1.getTop()) - p9cVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + W1);
        this.a.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p9c p9cVar = this.d;
        ksb ksbVar = p9cVar.F1;
        zrb zrbVar = p9cVar.E1;
        if (zrbVar != null && ksbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + zrbVar.w());
            }
            if (zrbVar.w() && ksbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = ksbVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new oz((byte) 17));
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
        p9c p9cVar = this.d;
        p9cVar.E.setTranslationY(Math.max(p9cVar.E.getHeight() + pl.M(56.0f) + pl.m, p9cVar.A0(true)) + ((-r0.getTop()) - p9cVar.E.getHeight()) + f);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.b.setColor(wtb.v0(wtb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

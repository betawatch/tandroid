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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class haf extends FrameLayout implements xue {
    private Path a;
    public final Paint b;
    public final gc c;
    public Boolean d;
    public final /* synthetic */ qaf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public haf(qaf qafVar, Context context) {
        super(context);
        this.e = qafVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new gc(this, (byte) 12);
        paint.setColor(eve.u0(eve.b5, qafVar.K0));
        eve.m(paint);
    }

    public final void a() {
        qaf qafVar = this.e;
        if (qafVar.H != null) {
            float max = ((Math.max(qafVar.H.getHeight() + (pm.M(56.0f) + pm.m), qafVar.D0(true)) + getY()) - qafVar.H.getTop()) - qafVar.H.getHeight();
            if (Math.abs(qafVar.H.getTranslationY() - max) > 0.5f) {
                qafVar.H.setTranslationY(max);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qaf qafVar = this.e;
        float D0 = qafVar.D0(true);
        float Y1 = pm.Y1(s3i.a(D0 / pm.O(24.0f), 0.0f, 1.0f), 0, pm.M(12.0f));
        qafVar.v1.setTranslationY(Math.max(pm.m, D0));
        boolean z = D0 <= ((float) pm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            this.d = Boolean.valueOf(z);
            pm.s3(qafVar.getWindow(), pm.B(z ? eve.u0(eve.b5, qafVar.K0) : eve.s(eve.u0(eve.m8, qafVar.K0), 855638016)) > 0.721f);
        }
        a();
        this.a.rewind();
        RectF rectF = pm.P;
        rectF.set(0.0f, D0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qaf qafVar = this.e;
        pte pteVar = qafVar.I1;
        fte fteVar = qafVar.H1;
        if (fteVar != null && pteVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + fteVar.w());
            }
            if (fteVar.w() && pteVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = pteVar.b(motionEvent);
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
        getViewTreeObserver().addOnPreDrawListener(this.c);
        setTag(R.id.bulletin_delegate_tag, new j00((byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.c);
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a();
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.b.setColor(eve.u0(eve.b5, this.e.K0));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

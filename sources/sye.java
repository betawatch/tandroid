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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sye extends FrameLayout implements tie {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ yye d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sye(yye yyeVar, Context context) {
        super(context);
        this.d = yyeVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(aje.u0(aje.b5, yyeVar.K0));
        aje.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yye yyeVar = this.d;
        float C0 = yyeVar.C0(true);
        float Y1 = nm.Y1(trh.a(C0 / nm.O(24.0f), 0.0f, 1.0f), 0, nm.M(12.0f));
        yyeVar.v1.setTranslationY(Math.max(nm.m, C0));
        boolean z = C0 <= ((float) nm.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            nm.s3(yyeVar.getWindow(), nm.B(z ? aje.u0(aje.b5, yyeVar.K0) : aje.s(aje.u0(aje.m8, yyeVar.K0), 855638016)) > 0.721f);
        }
        yyeVar.H.setTranslationY(Math.max(yyeVar.H.getHeight() + nm.M(56.0f) + nm.m, C0) + getTranslationY() + ((-r1.getTop()) - yyeVar.H.getHeight()));
        this.a.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yye yyeVar = this.d;
        nhe nheVar = yyeVar.I1;
        che cheVar = yyeVar.H1;
        if (cheVar != null && nheVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + cheVar.w());
            }
            if (cheVar.w() && nheVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = nheVar.b(motionEvent);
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
        setTag(R.id.bulletin_delegate_tag, new o00((byte) 17));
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
        yye yyeVar = this.d;
        yyeVar.H.setTranslationY(Math.max(yyeVar.H.getHeight() + nm.M(56.0f) + nm.m, yyeVar.C0(true)) + ((-r0.getTop()) - yyeVar.H.getHeight()) + f);
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.b.setColor(aje.u0(aje.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

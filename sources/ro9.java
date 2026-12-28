// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ro9 extends zua {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ xo9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro9(xo9 xo9Var, Context context) {
        super(context, null);
        this.e0 = xo9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xo9 xo9Var = this.e0;
        Rect rect = xo9Var.x;
        int q1 = aje.q1(xo9Var.M, xo9Var.getThemedColor(aje.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!xo9Var.I || xo9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-nm.M(7.0f), -nm.M(7.0f));
        float V1 = nm.V1(nm.O(22.0f), 0.0f, xo9Var.M);
        nm.Z1(xo9Var.M, xo9Var.H, rectF, rectF);
        rect.set(xo9Var.y.getBounds());
        xo9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        xo9Var.y.s(V1);
        xo9Var.y.setAlpha((int) ((1.0f - xo9Var.M) * 255.0f));
        xo9Var.y.draw(canvas);
        xo9Var.y.setBounds(rect);
        rectF.inset(nm.M(7.0f), nm.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (xo9Var.w != null) {
            canvas.save();
            canvas.translate(nm.Y1(xo9Var.M, xo9Var.K[0], xo9Var.L[0]), nm.Y1(xo9Var.M, xo9Var.K[1], xo9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, xo9Var.w.getWidth(), xo9Var.w.getHeight(), (int) ((1.0f - xo9Var.M) * 255.0f), 31);
            xo9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(nm.V1(rectF.right, (xo9Var.C0.getX() + (xo9Var.e0.getX() + (xo9Var.d0.getX() + xo9Var.c0.getX()))) + xo9Var.C0.getWidth(), xo9Var.M) - xo9Var.w.s2.getWidth(), nm.V1(rectF.bottom, (xo9Var.C0.getY() + (xo9Var.e0.getY() + (xo9Var.d0.getY() + xo9Var.c0.getY()))) + xo9Var.C0.getHeight(), xo9Var.M) - xo9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-nm.M(6.0f), -nm.M(6.0f), xo9Var.w.s2.getWidth(), xo9Var.w.s2.getHeight(), (int) ((1.0f - xo9Var.M) * 255.0f), 31);
            xo9Var.w.s2.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
        canvas.save();
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        xo9 xo9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (xo9Var.A0()) {
                du2.v(null, 2131745564, new u41(xo9Var.b0, xo9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!xo9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r8.getY() < r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t54 t54Var;
        xo9 xo9Var = this.e0;
        if (!xo9Var.T.y3.w() || !xo9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!xo9Var.G0 || (t54Var = xo9Var.E0) == null) ? (getHeight() - nm.M(60.0f)) - Math.max(Math.max(xo9Var.H0, xo9Var.X0), xo9Var.Y0) : (int) t54Var.getY();
            if (motionEvent.getAction() == 0 && xo9Var.F0 && motionEvent.getY() < height) {
                xo9Var.p0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > nm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = xo9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - nm.M(60.0f)) - Math.max(Math.max(xo9Var.H0, xo9Var.X0), xo9Var.Y0)));
                }
                if (!this.a0 || !xo9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (xo9Var.T.z3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.a0) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

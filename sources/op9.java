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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class op9 extends nwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final /* synthetic */ up9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op9(up9 up9Var, Context context) {
        super(context, null);
        this.b0 = up9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        up9 up9Var = this.b0;
        Rect rect = up9Var.x;
        int p1 = eyb.p1(up9Var.J, up9Var.getThemedColor(eyb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (!up9Var.F || up9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
        float U1 = bm.U1(bm.O(22.0f), 0.0f, up9Var.J);
        bm.Y1(up9Var.J, up9Var.E, rectF, rectF);
        rect.set(up9Var.y.getBounds());
        up9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        up9Var.y.s(U1);
        up9Var.y.setAlpha((int) ((1.0f - up9Var.J) * 255.0f));
        up9Var.y.draw(canvas);
        up9Var.y.setBounds(rect);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (up9Var.w != null) {
            canvas.save();
            canvas.translate(bm.X1(up9Var.J, up9Var.H[0], up9Var.I[0]), bm.X1(up9Var.J, up9Var.H[1], up9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, up9Var.w.getWidth(), up9Var.w.getHeight(), (int) ((1.0f - up9Var.J) * 255.0f), 31);
            up9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(bm.U1(rectF.right, (up9Var.z0.getX() + (up9Var.b0.getX() + (up9Var.a0.getX() + up9Var.Z.getX()))) + up9Var.z0.getWidth(), up9Var.J) - up9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (up9Var.z0.getY() + (up9Var.b0.getY() + (up9Var.a0.getY() + up9Var.Z.getY()))) + up9Var.z0.getHeight(), up9Var.J) - up9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), up9Var.w.p2.getWidth(), up9Var.w.p2.getHeight(), (int) ((1.0f - up9Var.J) * 255.0f), 31);
            up9Var.w.p2.draw(canvas);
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
        up9 up9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (up9Var.t0()) {
                zu2.u(null, 2131745642, new m41(up9Var.Y, up9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!up9Var.Q.k3(keyEvent)) {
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
        p54 p54Var;
        up9 up9Var = this.b0;
        if (!up9Var.Q.w3.w() || !up9Var.Q.x3.onTouchEvent(motionEvent)) {
            int height = (!up9Var.D0 || (p54Var = up9Var.B0) == null) ? (getHeight() - bm.M(60.0f)) - Math.max(Math.max(up9Var.E0, up9Var.U0), up9Var.V0) : (int) p54Var.getY();
            if (motionEvent.getAction() == 0 && up9Var.C0 && motionEvent.getY() < height) {
                up9Var.i0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > bm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.U = up9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - bm.M(60.0f)) - Math.max(Math.max(up9Var.E0, up9Var.U0), up9Var.V0)));
                }
                if (!this.U || !up9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (up9Var.Q.x3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.U) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

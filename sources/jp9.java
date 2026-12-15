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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jp9 extends jwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final /* synthetic */ pp9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp9(pp9 pp9Var, Context context) {
        super(context, null);
        this.b0 = pp9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pp9 pp9Var = this.b0;
        Rect rect = pp9Var.x;
        int p1 = vxb.p1(pp9Var.J, pp9Var.getThemedColor(vxb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (!pp9Var.F || pp9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
        float U1 = bm.U1(bm.O(22.0f), 0.0f, pp9Var.J);
        bm.Y1(pp9Var.J, pp9Var.E, rectF, rectF);
        rect.set(pp9Var.y.getBounds());
        pp9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        pp9Var.y.s(U1);
        pp9Var.y.setAlpha((int) ((1.0f - pp9Var.J) * 255.0f));
        pp9Var.y.draw(canvas);
        pp9Var.y.setBounds(rect);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (pp9Var.w != null) {
            canvas.save();
            canvas.translate(bm.X1(pp9Var.J, pp9Var.H[0], pp9Var.I[0]), bm.X1(pp9Var.J, pp9Var.H[1], pp9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, pp9Var.w.getWidth(), pp9Var.w.getHeight(), (int) ((1.0f - pp9Var.J) * 255.0f), 31);
            pp9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(bm.U1(rectF.right, (pp9Var.z0.getX() + (pp9Var.b0.getX() + (pp9Var.a0.getX() + pp9Var.Z.getX()))) + pp9Var.z0.getWidth(), pp9Var.J) - pp9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (pp9Var.z0.getY() + (pp9Var.b0.getY() + (pp9Var.a0.getY() + pp9Var.Z.getY()))) + pp9Var.z0.getHeight(), pp9Var.J) - pp9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), pp9Var.w.p2.getWidth(), pp9Var.w.p2.getHeight(), (int) ((1.0f - pp9Var.J) * 255.0f), 31);
            pp9Var.w.p2.draw(canvas);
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
        pp9 pp9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (pp9Var.t0()) {
                zu2.u(null, 2131745642, new m41(pp9Var.Y, pp9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!pp9Var.Q.k3(keyEvent)) {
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
        m54 m54Var;
        pp9 pp9Var = this.b0;
        if (!pp9Var.Q.w3.w() || !pp9Var.Q.x3.onTouchEvent(motionEvent)) {
            int height = (!pp9Var.D0 || (m54Var = pp9Var.B0) == null) ? (getHeight() - bm.M(60.0f)) - Math.max(Math.max(pp9Var.E0, pp9Var.U0), pp9Var.V0) : (int) m54Var.getY();
            if (motionEvent.getAction() == 0 && pp9Var.C0 && motionEvent.getY() < height) {
                pp9Var.i0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > bm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.U = pp9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - bm.M(60.0f)) - Math.max(Math.max(pp9Var.E0, pp9Var.U0), pp9Var.V0)));
                }
                if (!this.U || !pp9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (pp9Var.Q.x3.b(motionEvent)) {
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

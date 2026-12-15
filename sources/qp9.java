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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qp9 extends pwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final /* synthetic */ wp9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp9(wp9 wp9Var, Context context) {
        super(context, null);
        this.b0 = wp9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wp9 wp9Var = this.b0;
        Rect rect = wp9Var.x;
        int p1 = gyb.p1(wp9Var.J, wp9Var.getThemedColor(gyb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (!wp9Var.F || wp9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
        float U1 = bm.U1(bm.O(22.0f), 0.0f, wp9Var.J);
        bm.Y1(wp9Var.J, wp9Var.E, rectF, rectF);
        rect.set(wp9Var.y.getBounds());
        wp9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        wp9Var.y.s(U1);
        wp9Var.y.setAlpha((int) ((1.0f - wp9Var.J) * 255.0f));
        wp9Var.y.draw(canvas);
        wp9Var.y.setBounds(rect);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (wp9Var.w != null) {
            canvas.save();
            canvas.translate(bm.X1(wp9Var.J, wp9Var.H[0], wp9Var.I[0]), bm.X1(wp9Var.J, wp9Var.H[1], wp9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, wp9Var.w.getWidth(), wp9Var.w.getHeight(), (int) ((1.0f - wp9Var.J) * 255.0f), 31);
            wp9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(bm.U1(rectF.right, (wp9Var.z0.getX() + (wp9Var.b0.getX() + (wp9Var.a0.getX() + wp9Var.Z.getX()))) + wp9Var.z0.getWidth(), wp9Var.J) - wp9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (wp9Var.z0.getY() + (wp9Var.b0.getY() + (wp9Var.a0.getY() + wp9Var.Z.getY()))) + wp9Var.z0.getHeight(), wp9Var.J) - wp9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), wp9Var.w.p2.getWidth(), wp9Var.w.p2.getHeight(), (int) ((1.0f - wp9Var.J) * 255.0f), 31);
            wp9Var.w.p2.draw(canvas);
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
        wp9 wp9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (wp9Var.t0()) {
                zu2.u(null, 2131745642, new m41(wp9Var.Y, wp9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!wp9Var.Q.k3(keyEvent)) {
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
        wp9 wp9Var = this.b0;
        if (!wp9Var.Q.w3.w() || !wp9Var.Q.x3.onTouchEvent(motionEvent)) {
            int height = (!wp9Var.D0 || (p54Var = wp9Var.B0) == null) ? (getHeight() - bm.M(60.0f)) - Math.max(Math.max(wp9Var.E0, wp9Var.U0), wp9Var.V0) : (int) p54Var.getY();
            if (motionEvent.getAction() == 0 && wp9Var.C0 && motionEvent.getY() < height) {
                wp9Var.i0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > bm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.U = wp9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - bm.M(60.0f)) - Math.max(Math.max(wp9Var.E0, wp9Var.U0), wp9Var.V0)));
                }
                if (!this.U || !wp9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (wp9Var.Q.x3.b(motionEvent)) {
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

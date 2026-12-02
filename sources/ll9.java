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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ll9 extends wra {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final /* synthetic */ rl9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll9(rl9 rl9Var, Context context) {
        super(context, null);
        this.q0 = rl9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rl9 rl9Var = this.q0;
        Rect rect = rl9Var.x;
        int p1 = etb.p1(rl9Var.J, rl9Var.getThemedColor(etb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (!rl9Var.F || rl9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-gl.M(7.0f), -gl.M(7.0f));
        float S1 = gl.S1(gl.O(22.0f), 0.0f, rl9Var.J);
        gl.W1(rl9Var.J, rl9Var.E, rectF, rectF);
        rect.set(rl9Var.y.getBounds());
        rl9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        rl9Var.y.s(S1);
        rl9Var.y.setAlpha((int) ((1.0f - rl9Var.J) * 255.0f));
        rl9Var.y.draw(canvas);
        rl9Var.y.setBounds(rect);
        rectF.inset(gl.M(7.0f), gl.M(7.0f));
        canvas.drawRoundRect(rectF, S1, S1, paint);
        if (rl9Var.w != null) {
            canvas.save();
            canvas.translate(gl.V1(rl9Var.J, rl9Var.H[0], rl9Var.I[0]), gl.V1(rl9Var.J, rl9Var.H[1], rl9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, rl9Var.w.getWidth(), rl9Var.w.getHeight(), (int) ((1.0f - rl9Var.J) * 255.0f), 31);
            rl9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(gl.S1(rectF.right, (rl9Var.z0.getX() + (rl9Var.b0.getX() + (rl9Var.a0.getX() + rl9Var.Z.getX()))) + rl9Var.z0.getWidth(), rl9Var.J) - rl9Var.w.p2.getWidth(), gl.S1(rectF.bottom, (rl9Var.z0.getY() + (rl9Var.b0.getY() + (rl9Var.a0.getY() + rl9Var.Z.getY()))) + rl9Var.z0.getHeight(), rl9Var.J) - rl9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-gl.M(6.0f), -gl.M(6.0f), rl9Var.w.p2.getWidth(), rl9Var.w.p2.getHeight(), (int) ((1.0f - rl9Var.J) * 255.0f), 31);
            rl9Var.w.p2.draw(canvas);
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
        rl9 rl9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (rl9Var.s0()) {
                et2.u(null, 2131745717, new p31(rl9Var.Y, rl9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!rl9Var.Q.j3(keyEvent)) {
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
        w34 w34Var;
        rl9 rl9Var = this.q0;
        if (!rl9Var.Q.v3.w() || !rl9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!rl9Var.D0 || (w34Var = rl9Var.B0) == null) ? (getHeight() - gl.M(60.0f)) - Math.max(Math.max(rl9Var.E0, rl9Var.U0), rl9Var.V0) : (int) w34Var.getY();
            if (motionEvent.getAction() == 0 && rl9Var.C0 && motionEvent.getY() < height) {
                rl9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > gl.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.m0 = rl9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - gl.M(60.0f)) - Math.max(Math.max(rl9Var.E0, rl9Var.U0), rl9Var.V0)));
                }
                if (!this.m0 || !rl9Var.Q.k3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (rl9Var.Q.w3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.m0) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

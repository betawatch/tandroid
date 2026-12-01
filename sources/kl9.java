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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kl9 extends vra {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final /* synthetic */ ql9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl9(ql9 ql9Var, Context context) {
        super(context, null);
        this.q0 = ql9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ql9 ql9Var = this.q0;
        Rect rect = ql9Var.x;
        int p1 = ctb.p1(ql9Var.J, ql9Var.getThemedColor(ctb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (!ql9Var.F || ql9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-gl.M(7.0f), -gl.M(7.0f));
        float S1 = gl.S1(gl.O(22.0f), 0.0f, ql9Var.J);
        gl.W1(ql9Var.J, ql9Var.E, rectF, rectF);
        rect.set(ql9Var.y.getBounds());
        ql9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ql9Var.y.s(S1);
        ql9Var.y.setAlpha((int) ((1.0f - ql9Var.J) * 255.0f));
        ql9Var.y.draw(canvas);
        ql9Var.y.setBounds(rect);
        rectF.inset(gl.M(7.0f), gl.M(7.0f));
        canvas.drawRoundRect(rectF, S1, S1, paint);
        if (ql9Var.w != null) {
            canvas.save();
            canvas.translate(gl.V1(ql9Var.J, ql9Var.H[0], ql9Var.I[0]), gl.V1(ql9Var.J, ql9Var.H[1], ql9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, ql9Var.w.getWidth(), ql9Var.w.getHeight(), (int) ((1.0f - ql9Var.J) * 255.0f), 31);
            ql9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(gl.S1(rectF.right, (ql9Var.z0.getX() + (ql9Var.b0.getX() + (ql9Var.a0.getX() + ql9Var.Z.getX()))) + ql9Var.z0.getWidth(), ql9Var.J) - ql9Var.w.p2.getWidth(), gl.S1(rectF.bottom, (ql9Var.z0.getY() + (ql9Var.b0.getY() + (ql9Var.a0.getY() + ql9Var.Z.getY()))) + ql9Var.z0.getHeight(), ql9Var.J) - ql9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-gl.M(6.0f), -gl.M(6.0f), ql9Var.w.p2.getWidth(), ql9Var.w.p2.getHeight(), (int) ((1.0f - ql9Var.J) * 255.0f), 31);
            ql9Var.w.p2.draw(canvas);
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
        ql9 ql9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ql9Var.r0()) {
                et2.u(null, 2131745722, new p31(ql9Var.Y, ql9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!ql9Var.Q.j3(keyEvent)) {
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
        x34 x34Var;
        ql9 ql9Var = this.q0;
        if (!ql9Var.Q.v3.w() || !ql9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!ql9Var.D0 || (x34Var = ql9Var.B0) == null) ? (getHeight() - gl.M(60.0f)) - Math.max(Math.max(ql9Var.E0, ql9Var.U0), ql9Var.V0) : (int) x34Var.getY();
            if (motionEvent.getAction() == 0 && ql9Var.C0 && motionEvent.getY() < height) {
                ql9Var.g0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > gl.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.m0 = ql9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - gl.M(60.0f)) - Math.max(Math.max(ql9Var.E0, ql9Var.U0), ql9Var.V0)));
                }
                if (!this.m0 || !ql9Var.Q.k3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (ql9Var.Q.w3.b(motionEvent)) {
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

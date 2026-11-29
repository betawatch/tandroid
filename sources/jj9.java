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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class jj9 extends rpa {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final /* synthetic */ qj9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj9(qj9 qj9Var, Context context) {
        super(context, null);
        this.q0 = qj9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qj9 qj9Var = this.q0;
        Rect rect = qj9Var.x;
        int p1 = brb.p1(qj9Var.J, qj9Var.getThemedColor(brb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (!qj9Var.F || qj9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-hm.L(7.0f), -hm.L(7.0f));
        float R1 = hm.R1(hm.N(22.0f), 0.0f, qj9Var.J);
        hm.X1(qj9Var.E, rectF, qj9Var.J, rectF);
        rect.set(qj9Var.y.getBounds());
        qj9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        qj9Var.y.s(R1);
        qj9Var.y.setAlpha((int) ((1.0f - qj9Var.J) * 255.0f));
        qj9Var.y.draw(canvas);
        qj9Var.y.setBounds(rect);
        rectF.inset(hm.L(7.0f), hm.L(7.0f));
        canvas.drawRoundRect(rectF, R1, R1, paint);
        if (qj9Var.w != null) {
            canvas.save();
            canvas.translate(hm.U1(qj9Var.J, qj9Var.H[0], qj9Var.I[0]), hm.U1(qj9Var.J, qj9Var.H[1], qj9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, qj9Var.w.getWidth(), qj9Var.w.getHeight(), (int) ((1.0f - qj9Var.J) * 255.0f), 31);
            qj9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(hm.R1(rectF.right, (qj9Var.z0.getX() + (qj9Var.b0.getX() + (qj9Var.a0.getX() + qj9Var.Z.getX()))) + qj9Var.z0.getWidth(), qj9Var.J) - qj9Var.w.p2.getWidth(), hm.R1(rectF.bottom, (qj9Var.z0.getY() + (qj9Var.b0.getY() + (qj9Var.a0.getY() + qj9Var.Z.getY()))) + qj9Var.z0.getHeight(), qj9Var.J) - qj9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-hm.L(6.0f), -hm.L(6.0f), qj9Var.w.p2.getWidth(), qj9Var.w.p2.getHeight(), (int) ((1.0f - qj9Var.J) * 255.0f), 31);
            qj9Var.w.p2.draw(canvas);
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
        qj9 qj9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (qj9Var.s0()) {
                ht2.v(null, 2131745698, new d41(qj9Var.Y, qj9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!qj9Var.Q.f3(keyEvent)) {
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
        t34 t34Var;
        qj9 qj9Var = this.q0;
        if (!qj9Var.Q.v3.w() || !qj9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!qj9Var.D0 || (t34Var = qj9Var.B0) == null) ? (getHeight() - hm.L(60.0f)) - Math.max(Math.max(qj9Var.E0, qj9Var.U0), qj9Var.V0) : (int) t34Var.getY();
            if (motionEvent.getAction() == 0 && qj9Var.C0 && motionEvent.getY() < height) {
                qj9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > hm.L(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.m0 = qj9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - hm.L(60.0f)) - Math.max(Math.max(qj9Var.E0, qj9Var.U0), qj9Var.V0)));
                }
                if (!this.m0 || !qj9Var.Q.g3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (qj9Var.Q.w3.b(motionEvent)) {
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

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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class am9 extends osa {
    public boolean q0;
    public final Paint r0;
    private final Path s0;
    public final RectF t0;
    public final /* synthetic */ gm9 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am9(gm9 gm9Var, Context context) {
        super(context, null);
        this.u0 = gm9Var;
        this.r0 = new Paint(1);
        this.s0 = new Path();
        this.t0 = new RectF();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gm9 gm9Var = this.u0;
        Rect rect = gm9Var.x;
        int p1 = wtb.p1(gm9Var.J, gm9Var.getThemedColor(wtb.d6));
        Paint paint = this.r0;
        paint.setColor(p1);
        if (!gm9Var.F || gm9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.t0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-ol.M(7.0f), -ol.M(7.0f));
        float S1 = ol.S1(ol.O(22.0f), 0.0f, gm9Var.J);
        ol.W1(gm9Var.J, gm9Var.E, rectF, rectF);
        rect.set(gm9Var.y.getBounds());
        gm9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        gm9Var.y.s(S1);
        gm9Var.y.setAlpha((int) ((1.0f - gm9Var.J) * 255.0f));
        gm9Var.y.draw(canvas);
        gm9Var.y.setBounds(rect);
        rectF.inset(ol.M(7.0f), ol.M(7.0f));
        canvas.drawRoundRect(rectF, S1, S1, paint);
        if (gm9Var.w != null) {
            canvas.save();
            canvas.translate(ol.V1(gm9Var.J, gm9Var.H[0], gm9Var.I[0]), ol.V1(gm9Var.J, gm9Var.H[1], gm9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, gm9Var.w.getWidth(), gm9Var.w.getHeight(), (int) ((1.0f - gm9Var.J) * 255.0f), 31);
            gm9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(ol.S1(rectF.right, (gm9Var.z0.getX() + (gm9Var.b0.getX() + (gm9Var.a0.getX() + gm9Var.Z.getX()))) + gm9Var.z0.getWidth(), gm9Var.J) - gm9Var.w.p2.getWidth(), ol.S1(rectF.bottom, (gm9Var.z0.getY() + (gm9Var.b0.getY() + (gm9Var.a0.getY() + gm9Var.Z.getY()))) + gm9Var.z0.getHeight(), gm9Var.J) - gm9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-ol.M(6.0f), -ol.M(6.0f), gm9Var.w.p2.getWidth(), gm9Var.w.p2.getHeight(), (int) ((1.0f - gm9Var.J) * 255.0f), 31);
            gm9Var.w.p2.draw(canvas);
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
        gm9 gm9Var = this.u0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (gm9Var.s0()) {
                wt2.v(null, 2131745717, new b41(gm9Var.Y, gm9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!gm9Var.Q.k3(keyEvent)) {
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
        r44 r44Var;
        gm9 gm9Var = this.u0;
        if (!gm9Var.Q.v3.w() || !gm9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!gm9Var.D0 || (r44Var = gm9Var.B0) == null) ? (getHeight() - ol.M(60.0f)) - Math.max(Math.max(gm9Var.E0, gm9Var.U0), gm9Var.V0) : (int) r44Var.getY();
            if (motionEvent.getAction() == 0 && gm9Var.C0 && motionEvent.getY() < height) {
                gm9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > ol.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.q0 = gm9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - ol.M(60.0f)) - Math.max(Math.max(gm9Var.E0, gm9Var.U0), gm9Var.V0)));
                }
                if (!this.q0 || !gm9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (gm9Var.Q.w3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.q0) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mo9 extends hva {
    public boolean T;
    public final Paint U;
    private final Path V;
    public final RectF W;
    public final /* synthetic */ so9 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo9(so9 so9Var, Context context) {
        super(context, null);
        this.a0 = so9Var;
        this.U = new Paint(1);
        this.V = new Path();
        this.W = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        so9 so9Var = this.a0;
        Rect rect = so9Var.x;
        int r1 = nwb.r1(so9Var.J, so9Var.getThemedColor(nwb.d6));
        Paint paint = this.U;
        paint.setColor(r1);
        if (!so9Var.F || so9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.W;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
        float U1 = bm.U1(bm.O(22.0f), 0.0f, so9Var.J);
        bm.Y1(so9Var.J, so9Var.E, rectF, rectF);
        rect.set(so9Var.y.getBounds());
        so9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        so9Var.y.s(U1);
        so9Var.y.setAlpha((int) ((1.0f - so9Var.J) * 255.0f));
        so9Var.y.draw(canvas);
        so9Var.y.setBounds(rect);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (so9Var.w != null) {
            canvas.save();
            canvas.translate(bm.X1(so9Var.J, so9Var.H[0], so9Var.I[0]), bm.X1(so9Var.J, so9Var.H[1], so9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, so9Var.w.getWidth(), so9Var.w.getHeight(), (int) ((1.0f - so9Var.J) * 255.0f), 31);
            so9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(bm.U1(rectF.right, (so9Var.z0.getX() + (so9Var.b0.getX() + (so9Var.a0.getX() + so9Var.Z.getX()))) + so9Var.z0.getWidth(), so9Var.J) - so9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (so9Var.z0.getY() + (so9Var.b0.getY() + (so9Var.a0.getY() + so9Var.Z.getY()))) + so9Var.z0.getHeight(), so9Var.J) - so9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), so9Var.w.p2.getWidth(), so9Var.w.p2.getHeight(), (int) ((1.0f - so9Var.J) * 255.0f), 31);
            so9Var.w.p2.draw(canvas);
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
        so9 so9Var = this.a0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (so9Var.s0()) {
                lu2.u(null, 2131745666, new m41(so9Var.Y, so9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!so9Var.Q.k3(keyEvent)) {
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
        a54 a54Var;
        so9 so9Var = this.a0;
        if (!so9Var.Q.w3.w() || !so9Var.Q.x3.onTouchEvent(motionEvent)) {
            int height = (!so9Var.D0 || (a54Var = so9Var.B0) == null) ? (getHeight() - bm.M(60.0f)) - Math.max(Math.max(so9Var.E0, so9Var.U0), so9Var.V0) : (int) a54Var.getY();
            if (motionEvent.getAction() == 0 && so9Var.C0 && motionEvent.getY() < height) {
                so9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > bm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.T = so9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - bm.M(60.0f)) - Math.max(Math.max(so9Var.E0, so9Var.U0), so9Var.V0)));
                }
                if (!this.T || !so9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (so9Var.Q.x3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.T) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

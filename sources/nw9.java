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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nw9 extends l4b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ tw9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw9(tw9 tw9Var, Context context) {
        super(context, null);
        this.e0 = tw9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tw9 tw9Var = this.e0;
        Rect rect = tw9Var.x;
        int p1 = j6c.p1(tw9Var.M, tw9Var.getThemedColor(j6c.X5));
        Paint paint = this.b0;
        paint.setColor(p1);
        if (!tw9Var.I || tw9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-cm.M(7.0f), -cm.M(7.0f));
        float U1 = cm.U1(cm.O(22.0f), 0.0f, tw9Var.M);
        cm.Y1(tw9Var.M, tw9Var.H, rectF, rectF);
        rect.set(tw9Var.y.getBounds());
        tw9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        tw9Var.y.s(U1);
        tw9Var.y.setAlpha((int) ((1.0f - tw9Var.M) * 255.0f));
        tw9Var.y.draw(canvas);
        tw9Var.y.setBounds(rect);
        rectF.inset(cm.M(7.0f), cm.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (tw9Var.w != null) {
            canvas.save();
            canvas.translate(cm.X1(tw9Var.M, tw9Var.K[0], tw9Var.L[0]), cm.X1(tw9Var.M, tw9Var.K[1], tw9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, tw9Var.w.getWidth(), tw9Var.w.getHeight(), (int) ((1.0f - tw9Var.M) * 255.0f), 31);
            tw9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(cm.U1(rectF.right, (tw9Var.C0.getX() + (tw9Var.e0.getX() + (tw9Var.d0.getX() + tw9Var.c0.getX()))) + tw9Var.C0.getWidth(), tw9Var.M) - tw9Var.w.s2.getWidth(), cm.U1(rectF.bottom, (tw9Var.C0.getY() + (tw9Var.e0.getY() + (tw9Var.d0.getY() + tw9Var.c0.getY()))) + tw9Var.C0.getHeight(), tw9Var.M) - tw9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-cm.M(6.0f), -cm.M(6.0f), tw9Var.w.s2.getWidth(), tw9Var.w.s2.getHeight(), (int) ((1.0f - tw9Var.M) * 255.0f), 31);
            tw9Var.w.s2.draw(canvas);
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
        tw9 tw9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (tw9Var.A0()) {
                xv2.v(null, 2131745606, new d51(tw9Var.b0, tw9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!tw9Var.T.k3(keyEvent)) {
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
        i84 i84Var;
        tw9 tw9Var = this.e0;
        if (!tw9Var.T.z3.w() || !tw9Var.T.A3.onTouchEvent(motionEvent)) {
            int height = (!tw9Var.G0 || (i84Var = tw9Var.E0) == null) ? (getHeight() - cm.M(60.0f)) - Math.max(Math.max(tw9Var.H0, tw9Var.X0), tw9Var.Y0) : (int) i84Var.getY();
            if (motionEvent.getAction() == 0 && tw9Var.F0 && motionEvent.getY() < height) {
                tw9Var.o0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > cm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = tw9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - cm.M(60.0f)) - Math.max(Math.max(tw9Var.H0, tw9Var.X0), tw9Var.Y0)));
                }
                if (!this.a0 || !tw9Var.T.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (tw9Var.T.A3.b(motionEvent)) {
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

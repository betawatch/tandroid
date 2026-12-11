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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class eo9 extends bva {
    public boolean T;
    public final Paint U;
    private final Path V;
    public final RectF W;
    public final /* synthetic */ ko9 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo9(ko9 ko9Var, Context context) {
        super(context, null);
        this.a0 = ko9Var;
        this.U = new Paint(1);
        this.V = new Path();
        this.W = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ko9 ko9Var = this.a0;
        Rect rect = ko9Var.x;
        int r1 = jwb.r1(ko9Var.J, ko9Var.getThemedColor(jwb.d6));
        Paint paint = this.U;
        paint.setColor(r1);
        if (!ko9Var.F || ko9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.W;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-am.M(7.0f), -am.M(7.0f));
        float U1 = am.U1(am.O(22.0f), 0.0f, ko9Var.J);
        am.Y1(ko9Var.J, ko9Var.E, rectF, rectF);
        rect.set(ko9Var.y.getBounds());
        ko9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ko9Var.y.s(U1);
        ko9Var.y.setAlpha((int) ((1.0f - ko9Var.J) * 255.0f));
        ko9Var.y.draw(canvas);
        ko9Var.y.setBounds(rect);
        rectF.inset(am.M(7.0f), am.M(7.0f));
        canvas.drawRoundRect(rectF, U1, U1, paint);
        if (ko9Var.w != null) {
            canvas.save();
            canvas.translate(am.X1(ko9Var.J, ko9Var.H[0], ko9Var.I[0]), am.X1(ko9Var.J, ko9Var.H[1], ko9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, ko9Var.w.getWidth(), ko9Var.w.getHeight(), (int) ((1.0f - ko9Var.J) * 255.0f), 31);
            ko9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(am.U1(rectF.right, (ko9Var.z0.getX() + (ko9Var.b0.getX() + (ko9Var.a0.getX() + ko9Var.Z.getX()))) + ko9Var.z0.getWidth(), ko9Var.J) - ko9Var.w.p2.getWidth(), am.U1(rectF.bottom, (ko9Var.z0.getY() + (ko9Var.b0.getY() + (ko9Var.a0.getY() + ko9Var.Z.getY()))) + ko9Var.z0.getHeight(), ko9Var.J) - ko9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-am.M(6.0f), -am.M(6.0f), ko9Var.w.p2.getWidth(), ko9Var.w.p2.getHeight(), (int) ((1.0f - ko9Var.J) * 255.0f), 31);
            ko9Var.w.p2.draw(canvas);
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
        ko9 ko9Var = this.a0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ko9Var.t0()) {
                ku2.u(null, 2131745658, new m41(ko9Var.Y, ko9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!ko9Var.Q.k3(keyEvent)) {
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
        y44 y44Var;
        ko9 ko9Var = this.a0;
        if (!ko9Var.Q.w3.w() || !ko9Var.Q.x3.onTouchEvent(motionEvent)) {
            int height = (!ko9Var.D0 || (y44Var = ko9Var.B0) == null) ? (getHeight() - am.M(60.0f)) - Math.max(Math.max(ko9Var.E0, ko9Var.U0), ko9Var.V0) : (int) y44Var.getY();
            if (motionEvent.getAction() == 0 && ko9Var.C0 && motionEvent.getY() < height) {
                ko9Var.i0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > am.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.T = ko9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - am.M(60.0f)) - Math.max(Math.max(ko9Var.E0, ko9Var.U0), ko9Var.V0)));
                }
                if (!this.T || !ko9Var.Q.l3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (ko9Var.Q.x3.b(motionEvent)) {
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

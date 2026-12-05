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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hn9 extends bua {
    public boolean q0;
    public final Paint r0;
    private final Path s0;
    public final RectF t0;
    public final /* synthetic */ nn9 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn9(nn9 nn9Var, Context context) {
        super(context, null);
        this.u0 = nn9Var;
        this.r0 = new Paint(1);
        this.s0 = new Path();
        this.t0 = new RectF();
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nn9 nn9Var = this.u0;
        Rect rect = nn9Var.x;
        int p1 = lvb.p1(nn9Var.J, nn9Var.getThemedColor(lvb.d6));
        Paint paint = this.r0;
        paint.setColor(p1);
        if (!nn9Var.F || nn9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.t0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-pl.M(7.0f), -pl.M(7.0f));
        float T1 = pl.T1(pl.O(22.0f), 0.0f, nn9Var.J);
        pl.X1(nn9Var.J, nn9Var.E, rectF, rectF);
        rect.set(nn9Var.y.getBounds());
        nn9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        nn9Var.y.s(T1);
        nn9Var.y.setAlpha((int) ((1.0f - nn9Var.J) * 255.0f));
        nn9Var.y.draw(canvas);
        nn9Var.y.setBounds(rect);
        rectF.inset(pl.M(7.0f), pl.M(7.0f));
        canvas.drawRoundRect(rectF, T1, T1, paint);
        if (nn9Var.w != null) {
            canvas.save();
            canvas.translate(pl.W1(nn9Var.J, nn9Var.H[0], nn9Var.I[0]), pl.W1(nn9Var.J, nn9Var.H[1], nn9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, nn9Var.w.getWidth(), nn9Var.w.getHeight(), (int) ((1.0f - nn9Var.J) * 255.0f), 31);
            nn9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(pl.T1(rectF.right, (nn9Var.z0.getX() + (nn9Var.b0.getX() + (nn9Var.a0.getX() + nn9Var.Z.getX()))) + nn9Var.z0.getWidth(), nn9Var.J) - nn9Var.w.p2.getWidth(), pl.T1(rectF.bottom, (nn9Var.z0.getY() + (nn9Var.b0.getY() + (nn9Var.a0.getY() + nn9Var.Z.getY()))) + nn9Var.z0.getHeight(), nn9Var.J) - nn9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-pl.M(6.0f), -pl.M(6.0f), nn9Var.w.p2.getWidth(), nn9Var.w.p2.getHeight(), (int) ((1.0f - nn9Var.J) * 255.0f), 31);
            nn9Var.w.p2.draw(canvas);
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
        nn9 nn9Var = this.u0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (nn9Var.s0()) {
                zt2.u(null, 2131745674, new c41(nn9Var.Y, nn9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!nn9Var.Q.j3(keyEvent)) {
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
        s44 s44Var;
        nn9 nn9Var = this.u0;
        if (!nn9Var.Q.v3.w() || !nn9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!nn9Var.D0 || (s44Var = nn9Var.B0) == null) ? (getHeight() - pl.M(60.0f)) - Math.max(Math.max(nn9Var.E0, nn9Var.U0), nn9Var.V0) : (int) s44Var.getY();
            if (motionEvent.getAction() == 0 && nn9Var.C0 && motionEvent.getY() < height) {
                nn9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > pl.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.q0 = nn9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - pl.M(60.0f)) - Math.max(Math.max(nn9Var.E0, nn9Var.U0), nn9Var.V0)));
                }
                if (!this.q0 || !nn9Var.Q.k3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (nn9Var.Q.w3.b(motionEvent)) {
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

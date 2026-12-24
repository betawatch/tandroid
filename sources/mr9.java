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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class mr9 extends oya {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final /* synthetic */ sr9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr9(sr9 sr9Var, Context context) {
        super(context, null);
        this.b0 = sr9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sr9 sr9Var = this.b0;
        Rect rect = sr9Var.x;
        int p1 = p0c.p1(sr9Var.J, sr9Var.getThemedColor(p0c.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (!sr9Var.F || sr9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
        float V1 = bm.V1(bm.O(22.0f), 0.0f, sr9Var.J);
        bm.Z1(sr9Var.J, sr9Var.E, rectF, rectF);
        rect.set(sr9Var.y.getBounds());
        sr9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        sr9Var.y.s(V1);
        sr9Var.y.setAlpha((int) ((1.0f - sr9Var.J) * 255.0f));
        sr9Var.y.draw(canvas);
        sr9Var.y.setBounds(rect);
        rectF.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (sr9Var.w != null) {
            canvas.save();
            canvas.translate(bm.Y1(sr9Var.J, sr9Var.H[0], sr9Var.I[0]), bm.Y1(sr9Var.J, sr9Var.H[1], sr9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, sr9Var.w.getWidth(), sr9Var.w.getHeight(), (int) ((1.0f - sr9Var.J) * 255.0f), 31);
            sr9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(bm.V1(rectF.right, (sr9Var.z0.getX() + (sr9Var.b0.getX() + (sr9Var.a0.getX() + sr9Var.Z.getX()))) + sr9Var.z0.getWidth(), sr9Var.J) - sr9Var.w.p2.getWidth(), bm.V1(rectF.bottom, (sr9Var.z0.getY() + (sr9Var.b0.getY() + (sr9Var.a0.getY() + sr9Var.Z.getY()))) + sr9Var.z0.getHeight(), sr9Var.J) - sr9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), sr9Var.w.p2.getWidth(), sr9Var.w.p2.getHeight(), (int) ((1.0f - sr9Var.J) * 255.0f), 31);
            sr9Var.w.p2.draw(canvas);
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
        sr9 sr9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (sr9Var.t0()) {
                xu2.u(null, 2131745592, new j41(sr9Var.Y, sr9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!sr9Var.Q.l3(keyEvent)) {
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
        n54 n54Var;
        sr9 sr9Var = this.b0;
        if (!sr9Var.Q.v3.w() || !sr9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!sr9Var.D0 || (n54Var = sr9Var.B0) == null) ? (getHeight() - bm.M(60.0f)) - Math.max(Math.max(sr9Var.E0, sr9Var.U0), sr9Var.V0) : (int) n54Var.getY();
            if (motionEvent.getAction() == 0 && sr9Var.C0 && motionEvent.getY() < height) {
                sr9Var.h0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > bm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.U = sr9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - bm.M(60.0f)) - Math.max(Math.max(sr9Var.E0, sr9Var.U0), sr9Var.V0)));
                }
                if (!this.U || !sr9Var.Q.m3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (sr9Var.Q.w3.b(motionEvent)) {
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

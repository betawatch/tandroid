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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tk9 extends cqa {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ zk9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk9(zk9 zk9Var, Context context) {
        super(context, null);
        this.e0 = zk9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zk9 zk9Var = this.e0;
        Rect rect = zk9Var.x;
        int q1 = ave.q1(zk9Var.M, zk9Var.getThemedColor(ave.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!zk9Var.I || zk9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-pm.M(7.0f), -pm.M(7.0f));
        float V1 = pm.V1(pm.O(22.0f), 0.0f, zk9Var.M);
        pm.Z1(zk9Var.M, zk9Var.H, rectF, rectF);
        rect.set(zk9Var.y.getBounds());
        zk9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        zk9Var.y.s(V1);
        zk9Var.y.setAlpha((int) ((1.0f - zk9Var.M) * 255.0f));
        zk9Var.y.draw(canvas);
        zk9Var.y.setBounds(rect);
        rectF.inset(pm.M(7.0f), pm.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (zk9Var.w != null) {
            canvas.save();
            canvas.translate(pm.Y1(zk9Var.M, zk9Var.K[0], zk9Var.L[0]), pm.Y1(zk9Var.M, zk9Var.K[1], zk9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, zk9Var.w.getWidth(), zk9Var.w.getHeight(), (int) ((1.0f - zk9Var.M) * 255.0f), 31);
            zk9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(pm.V1(rectF.right, (zk9Var.C0.getX() + (zk9Var.e0.getX() + (zk9Var.d0.getX() + zk9Var.c0.getX()))) + zk9Var.C0.getWidth(), zk9Var.M) - zk9Var.w.s2.getWidth(), pm.V1(rectF.bottom, (zk9Var.C0.getY() + (zk9Var.e0.getY() + (zk9Var.d0.getY() + zk9Var.c0.getY()))) + zk9Var.C0.getHeight(), zk9Var.M) - zk9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-pm.M(6.0f), -pm.M(6.0f), zk9Var.w.s2.getWidth(), zk9Var.w.s2.getHeight(), (int) ((1.0f - zk9Var.M) * 255.0f), 31);
            zk9Var.w.s2.draw(canvas);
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
        zk9 zk9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (zk9Var.z0()) {
                os2.v(null, 2131745531, new j41(zk9Var.b0, zk9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!zk9Var.T.m3(keyEvent)) {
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
        zk9 zk9Var = this.e0;
        if (!zk9Var.T.y3.w() || !zk9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!zk9Var.G0 || (w34Var = zk9Var.E0) == null) ? (getHeight() - pm.M(60.0f)) - Math.max(Math.max(zk9Var.H0, zk9Var.X0), zk9Var.Y0) : (int) w34Var.getY();
            if (motionEvent.getAction() == 0 && zk9Var.F0 && motionEvent.getY() < height) {
                zk9Var.o0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > pm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = zk9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - pm.M(60.0f)) - Math.max(Math.max(zk9Var.H0, zk9Var.X0), zk9Var.Y0)));
                }
                if (!this.a0 || !zk9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (zk9Var.T.z3.b(motionEvent)) {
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

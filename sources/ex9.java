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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ex9 extends j5b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ kx9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex9(kx9 kx9Var, Context context) {
        super(context, null);
        this.e0 = kx9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kx9 kx9Var = this.e0;
        Rect rect = kx9Var.x;
        int q1 = d7c.q1(kx9Var.M, kx9Var.getThemedColor(d7c.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!kx9Var.I || kx9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-cn.M(7.0f), -cn.M(7.0f));
        float V1 = cn.V1(cn.O(22.0f), 0.0f, kx9Var.M);
        cn.Z1(kx9Var.M, kx9Var.H, rectF, rectF);
        rect.set(kx9Var.y.getBounds());
        kx9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        kx9Var.y.s(V1);
        kx9Var.y.setAlpha((int) ((1.0f - kx9Var.M) * 255.0f));
        kx9Var.y.draw(canvas);
        kx9Var.y.setBounds(rect);
        rectF.inset(cn.M(7.0f), cn.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (kx9Var.w != null) {
            canvas.save();
            canvas.translate(cn.Y1(kx9Var.M, kx9Var.K[0], kx9Var.L[0]), cn.Y1(kx9Var.M, kx9Var.K[1], kx9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, kx9Var.w.getWidth(), kx9Var.w.getHeight(), (int) ((1.0f - kx9Var.M) * 255.0f), 31);
            kx9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(cn.V1(rectF.right, (kx9Var.C0.getX() + (kx9Var.e0.getX() + (kx9Var.d0.getX() + kx9Var.c0.getX()))) + kx9Var.C0.getWidth(), kx9Var.M) - kx9Var.w.s2.getWidth(), cn.V1(rectF.bottom, (kx9Var.C0.getY() + (kx9Var.e0.getY() + (kx9Var.d0.getY() + kx9Var.c0.getY()))) + kx9Var.C0.getHeight(), kx9Var.M) - kx9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-cn.M(6.0f), -cn.M(6.0f), kx9Var.w.s2.getWidth(), kx9Var.w.s2.getHeight(), (int) ((1.0f - kx9Var.M) * 255.0f), 31);
            kx9Var.w.s2.draw(canvas);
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
        kx9 kx9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (kx9Var.A0()) {
                yw2.v(null, 2131745564, new b61(kx9Var.b0, kx9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!kx9Var.T.m3(keyEvent)) {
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
        n94 n94Var;
        kx9 kx9Var = this.e0;
        if (!kx9Var.T.y3.w() || !kx9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!kx9Var.G0 || (n94Var = kx9Var.E0) == null) ? (getHeight() - cn.M(60.0f)) - Math.max(Math.max(kx9Var.H0, kx9Var.X0), kx9Var.Y0) : (int) n94Var.getY();
            if (motionEvent.getAction() == 0 && kx9Var.F0 && motionEvent.getY() < height) {
                kx9Var.o0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > cn.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = kx9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - cn.M(60.0f)) - Math.max(Math.max(kx9Var.H0, kx9Var.X0), kx9Var.Y0)));
                }
                if (!this.a0 || !kx9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (kx9Var.T.z3.b(motionEvent)) {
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

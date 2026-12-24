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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ey9 extends i6b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ ly9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey9(ly9 ly9Var, Context context) {
        super(context, null);
        this.e0 = ly9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ly9 ly9Var = this.e0;
        Rect rect = ly9Var.x;
        int q1 = l8c.q1(ly9Var.M, ly9Var.getThemedColor(l8c.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!ly9Var.I || ly9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-cn.M(7.0f), -cn.M(7.0f));
        float V1 = cn.V1(cn.O(22.0f), 0.0f, ly9Var.M);
        cn.Z1(ly9Var.M, ly9Var.H, rectF, rectF);
        rect.set(ly9Var.y.getBounds());
        ly9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ly9Var.y.s(V1);
        ly9Var.y.setAlpha((int) ((1.0f - ly9Var.M) * 255.0f));
        ly9Var.y.draw(canvas);
        ly9Var.y.setBounds(rect);
        rectF.inset(cn.M(7.0f), cn.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (ly9Var.w != null) {
            canvas.save();
            canvas.translate(cn.Y1(ly9Var.M, ly9Var.K[0], ly9Var.L[0]), cn.Y1(ly9Var.M, ly9Var.K[1], ly9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, ly9Var.w.getWidth(), ly9Var.w.getHeight(), (int) ((1.0f - ly9Var.M) * 255.0f), 31);
            ly9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(cn.V1(rectF.right, (ly9Var.C0.getX() + (ly9Var.e0.getX() + (ly9Var.d0.getX() + ly9Var.c0.getX()))) + ly9Var.C0.getWidth(), ly9Var.M) - ly9Var.w.s2.getWidth(), cn.V1(rectF.bottom, (ly9Var.C0.getY() + (ly9Var.e0.getY() + (ly9Var.d0.getY() + ly9Var.c0.getY()))) + ly9Var.C0.getHeight(), ly9Var.M) - ly9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-cn.M(6.0f), -cn.M(6.0f), ly9Var.w.s2.getWidth(), ly9Var.w.s2.getHeight(), (int) ((1.0f - ly9Var.M) * 255.0f), 31);
            ly9Var.w.s2.draw(canvas);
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
        ly9 ly9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ly9Var.A0()) {
                ax2.v(null, 2131745561, new d61(ly9Var.b0, ly9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!ly9Var.T.l3(keyEvent)) {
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
        p94 p94Var;
        ly9 ly9Var = this.e0;
        if (!ly9Var.T.y3.w() || !ly9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!ly9Var.G0 || (p94Var = ly9Var.E0) == null) ? (getHeight() - cn.M(60.0f)) - Math.max(Math.max(ly9Var.H0, ly9Var.X0), ly9Var.Y0) : (int) p94Var.getY();
            if (motionEvent.getAction() == 0 && ly9Var.F0 && motionEvent.getY() < height) {
                ly9Var.o0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > cn.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = ly9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - cn.M(60.0f)) - Math.max(Math.max(ly9Var.H0, ly9Var.X0), ly9Var.Y0)));
                }
                if (!this.a0 || !ly9Var.T.m3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (ly9Var.T.z3.b(motionEvent)) {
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

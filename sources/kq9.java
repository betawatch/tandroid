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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class kq9 extends uwa {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final /* synthetic */ qq9 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq9(qq9 qq9Var, Context context) {
        super(context, null);
        this.e0 = qq9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qq9 qq9Var = this.e0;
        Rect rect = qq9Var.x;
        int q1 = yle.q1(qq9Var.M, qq9Var.getThemedColor(yle.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (!qq9Var.I || qq9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-nm.M(7.0f), -nm.M(7.0f));
        float V1 = nm.V1(nm.O(22.0f), 0.0f, qq9Var.M);
        nm.Z1(qq9Var.M, qq9Var.H, rectF, rectF);
        rect.set(qq9Var.y.getBounds());
        qq9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        qq9Var.y.s(V1);
        qq9Var.y.setAlpha((int) ((1.0f - qq9Var.M) * 255.0f));
        qq9Var.y.draw(canvas);
        qq9Var.y.setBounds(rect);
        rectF.inset(nm.M(7.0f), nm.M(7.0f));
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (qq9Var.w != null) {
            canvas.save();
            canvas.translate(nm.Y1(qq9Var.M, qq9Var.K[0], qq9Var.L[0]), nm.Y1(qq9Var.M, qq9Var.K[1], qq9Var.L[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, qq9Var.w.getWidth(), qq9Var.w.getHeight(), (int) ((1.0f - qq9Var.M) * 255.0f), 31);
            qq9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(nm.V1(rectF.right, (qq9Var.C0.getX() + (qq9Var.e0.getX() + (qq9Var.d0.getX() + qq9Var.c0.getX()))) + qq9Var.C0.getWidth(), qq9Var.M) - qq9Var.w.s2.getWidth(), nm.V1(rectF.bottom, (qq9Var.C0.getY() + (qq9Var.e0.getY() + (qq9Var.d0.getY() + qq9Var.c0.getY()))) + qq9Var.C0.getHeight(), qq9Var.M) - qq9Var.w.s2.getHeight());
            canvas.saveLayerAlpha(-nm.M(6.0f), -nm.M(6.0f), qq9Var.w.s2.getWidth(), qq9Var.w.s2.getHeight(), (int) ((1.0f - qq9Var.M) * 255.0f), 31);
            qq9Var.w.s2.draw(canvas);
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
        qq9 qq9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (qq9Var.A0()) {
                eu2.v(null, 2131745531, new v41(qq9Var.b0, qq9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!qq9Var.T.m3(keyEvent)) {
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
        u54 u54Var;
        qq9 qq9Var = this.e0;
        if (!qq9Var.T.y3.w() || !qq9Var.T.z3.onTouchEvent(motionEvent)) {
            int height = (!qq9Var.G0 || (u54Var = qq9Var.E0) == null) ? (getHeight() - nm.M(60.0f)) - Math.max(Math.max(qq9Var.H0, qq9Var.X0), qq9Var.Y0) : (int) u54Var.getY();
            if (motionEvent.getAction() == 0 && qq9Var.F0 && motionEvent.getY() < height) {
                qq9Var.p0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > nm.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.a0 = qq9Var.e0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - nm.M(60.0f)) - Math.max(Math.max(qq9Var.H0, qq9Var.X0), qq9Var.Y0)));
                }
                if (!this.a0 || !qq9Var.T.n3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (qq9Var.T.z3.b(motionEvent)) {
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

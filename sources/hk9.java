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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hk9 extends rqa {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final /* synthetic */ nk9 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk9(nk9 nk9Var, Context context) {
        super(context, null);
        this.q0 = nk9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nk9 nk9Var = this.q0;
        Rect rect = nk9Var.x;
        int p1 = xrb.p1(nk9Var.J, nk9Var.getThemedColor(xrb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (!nk9Var.F || nk9Var.y == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            super.dispatchDraw(canvas);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, width, height);
        rectF.inset(-hl.M(7.0f), -hl.M(7.0f));
        float S1 = hl.S1(hl.O(22.0f), 0.0f, nk9Var.J);
        hl.W1(nk9Var.J, nk9Var.E, rectF, rectF);
        rect.set(nk9Var.y.getBounds());
        nk9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        nk9Var.y.s(S1);
        nk9Var.y.setAlpha((int) ((1.0f - nk9Var.J) * 255.0f));
        nk9Var.y.draw(canvas);
        nk9Var.y.setBounds(rect);
        rectF.inset(hl.M(7.0f), hl.M(7.0f));
        canvas.drawRoundRect(rectF, S1, S1, paint);
        if (nk9Var.w != null) {
            canvas.save();
            canvas.translate(hl.V1(nk9Var.J, nk9Var.H[0], nk9Var.I[0]), hl.V1(nk9Var.J, nk9Var.H[1], nk9Var.I[1]));
            canvas.saveLayerAlpha(0.0f, 0.0f, nk9Var.w.getWidth(), nk9Var.w.getHeight(), (int) ((1.0f - nk9Var.J) * 255.0f), 31);
            nk9Var.w.draw(canvas);
            canvas.restore();
            canvas.restore();
            canvas.save();
            canvas.translate(hl.S1(rectF.right, (nk9Var.z0.getX() + (nk9Var.b0.getX() + (nk9Var.a0.getX() + nk9Var.Z.getX()))) + nk9Var.z0.getWidth(), nk9Var.J) - nk9Var.w.p2.getWidth(), hl.S1(rectF.bottom, (nk9Var.z0.getY() + (nk9Var.b0.getY() + (nk9Var.a0.getY() + nk9Var.Z.getY()))) + nk9Var.z0.getHeight(), nk9Var.J) - nk9Var.w.p2.getHeight());
            canvas.saveLayerAlpha(-hl.M(6.0f), -hl.M(6.0f), nk9Var.w.p2.getWidth(), nk9Var.w.p2.getHeight(), (int) ((1.0f - nk9Var.J) * 255.0f), 31);
            nk9Var.w.p2.draw(canvas);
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
        nk9 nk9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (nk9Var.r0()) {
                ls2.u(null, 2131745722, new e31(nk9Var.Y, nk9Var.getResourceProvider()), R.raw.contact_check, 36);
                return true;
            }
        } else if (!nk9Var.Q.g3(keyEvent)) {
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
        a34 a34Var;
        nk9 nk9Var = this.q0;
        if (!nk9Var.Q.v3.w() || !nk9Var.Q.w3.onTouchEvent(motionEvent)) {
            int height = (!nk9Var.D0 || (a34Var = nk9Var.B0) == null) ? (getHeight() - hl.M(60.0f)) - Math.max(Math.max(nk9Var.E0, nk9Var.U0), nk9Var.V0) : (int) a34Var.getY();
            if (motionEvent.getAction() == 0 && nk9Var.C0 && motionEvent.getY() < height) {
                nk9Var.g0(true);
            }
            if (motionEvent.getAction() == 0) {
                if (motionEvent.getY() > hl.M(60.0f) + getPaddingTop()) {
                }
                if (motionEvent.getAction() == 0) {
                    this.m0 = nk9Var.b0.getVisibility() == 0 && motionEvent.getY() >= ((float) ((getHeight() - hl.M(60.0f)) - Math.max(Math.max(nk9Var.E0, nk9Var.U0), nk9Var.V0)));
                }
                if (!this.m0 || !nk9Var.Q.h3(motionEvent)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
            }
            if (nk9Var.Q.w3.b(motionEvent)) {
                motionEvent.setAction(3);
            }
            if (motionEvent.getAction() == 0) {
            }
            if (!this.m0) {
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}

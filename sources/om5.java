// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class om5 extends RecyclerView {
    public final lm5 W0;
    public final Paint X0;
    public RenderNode Y0;
    public float Z0;
    public View a1;
    public nm5 b1;
    public dm5 c1;
    public int d1;
    public int e1;
    public int f1;

    public om5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.X0 = paint;
        this.e1 = TLObject.FLAG_31;
        this.f1 = TLObject.FLAG_31;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new au((byte) 7, 1, 1 == true ? 1 : 0));
        i(new wm3((byte) 6));
        lm5 lm5Var = new lm5(this);
        this.W0 = lm5Var;
        setAdapter(lm5Var);
        mm5 mm5Var = new mm5(this);
        mm5Var.m = false;
        mm5Var.C = false;
        mm5Var.o(k93.h);
        mm5Var.n(320L);
        setItemAnimator(mm5Var);
    }

    private float getMinChildY() {
        int childCount = getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                f = Math.min(f, childAt.getY());
            }
        }
        return f;
    }

    public final void J0(int i, TLRPC.InputGroupCall inputGroupCall) {
        int i2;
        lm5 lm5Var = this.W0;
        if (lm5Var.d && (i2 = lm5Var.e) != -1 && lm5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(lm5Var.f.id, lm5Var);
        }
        lm5Var.e = i;
        lm5Var.f = inputGroupCall;
        if (lm5Var.d) {
            lm5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(lm5Var.f.id);
            lm5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(lm5Var.f.id, lm5Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.d1;
        int M = cn.M(16.0f);
        int i = measuredHeight + M;
        int measuredHeight2 = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f = i;
        if (f < getMinChildY()) {
            super.dispatchDraw(canvas);
            return;
        }
        float f2 = measuredHeight;
        float f3 = measuredWidth;
        int saveLayer = canvas.saveLayer(0.0f, f2, f3, f, null);
        canvas.clipRect(0, measuredHeight, measuredWidth, i);
        this.e1 = measuredHeight;
        this.f1 = i;
        super.dispatchDraw(canvas);
        canvas.translate(0.0f, f2);
        canvas.drawRect(0.0f, 0.0f, f3, M, this.X0);
        canvas.restoreToCount(saveLayer);
        canvas.save();
        canvas.clipRect(0, i, measuredWidth, measuredHeight2);
        this.e1 = i;
        this.f1 = getMeasuredHeight();
        super.dispatchDraw(canvas);
        canvas.restore();
        this.e1 = TLObject.FLAG_31;
        this.f1 = TLObject.FLAG_31;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (y >= getMeasuredHeight() - this.d1) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof gm5) {
                        gm5 gm5Var = (gm5) childAt;
                        if (gm5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            em5 em5Var = gm5Var.x;
                            if (!(em5Var == null ? false : em5Var.c.contains(x2, y2))) {
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.e1 != Integer.MIN_VALUE && view.getY() + view.getHeight() < this.e1) {
            return true;
        }
        if (this.f1 == Integer.MIN_VALUE || view.getY() <= this.f1) {
            return super.drawChild(canvas, view, j);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lm5 lm5Var = this.W0;
        lm5Var.d = true;
        int i = lm5Var.e;
        if (i == -1 || lm5Var.f == null) {
            return;
        }
        lm5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(lm5Var.f.id);
        lm5Var.f();
        GroupCallMessagesController.getInstance(lm5Var.e).subscribeToCallMessages(lm5Var.f.id, lm5Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lm5 lm5Var = this.W0;
        lm5Var.d = false;
        int i = lm5Var.e;
        if (i == -1 || lm5Var.f == null) {
            return;
        }
        GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(lm5Var.f.id, lm5Var);
    }

    public void setBlurRoot(View view) {
        this.a1 = view;
    }

    public void setClickCellDelegate(dm5 dm5Var) {
        this.c1 = dm5Var;
    }

    public void setDelegate(nm5 nm5Var) {
        this.b1 = nm5Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            invalidate();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).invalidate();
            }
        }
    }

    public void setVisibleHeight(int i) {
        if (this.d1 != i) {
            this.d1 = i;
            invalidate();
        }
    }
}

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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oc5 extends RecyclerView {
    public final lc5 W0;
    public final Paint X0;
    public RenderNode Y0;
    public float Z0;
    public View a1;
    public nc5 b1;
    public dc5 c1;
    public int d1;
    public int e1;
    public int f1;

    public oc5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.X0 = paint;
        this.e1 = TLObject.FLAG_31;
        this.f1 = TLObject.FLAG_31;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        byte b = 7;
        setLayoutManager(new nt(b, 1, 1 == true ? 1 : 0));
        i(new ah3(b));
        lc5 lc5Var = new lc5(this);
        this.W0 = lc5Var;
        setAdapter(lc5Var);
        mc5 mc5Var = new mc5(this);
        mc5Var.m = false;
        mc5Var.C = false;
        mc5Var.o(q33.h);
        mc5Var.n(320L);
        setItemAnimator(mc5Var);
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

    public final void J0(int i, j0c j0cVar) {
        int i2;
        lc5 lc5Var = this.W0;
        if (lc5Var.d && (i2 = lc5Var.e) != -1 && lc5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(lc5Var.f.id, lc5Var);
        }
        lc5Var.e = i;
        lc5Var.f = j0cVar;
        if (lc5Var.d) {
            lc5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(lc5Var.f.id);
            lc5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(lc5Var.f.id, lc5Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.d1;
        int M = pm.M(16.0f);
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
                    if (childAt instanceof gc5) {
                        gc5 gc5Var = (gc5) childAt;
                        if (gc5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            ec5 ec5Var = gc5Var.x;
                            if (!(ec5Var == null ? false : ec5Var.c.contains(x2, y2))) {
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
        lc5 lc5Var = this.W0;
        lc5Var.d = true;
        int i = lc5Var.e;
        if (i == -1 || lc5Var.f == null) {
            return;
        }
        lc5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(lc5Var.f.id);
        lc5Var.f();
        GroupCallMessagesController.getInstance(lc5Var.e).subscribeToCallMessages(lc5Var.f.id, lc5Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lc5 lc5Var = this.W0;
        lc5Var.d = false;
        int i = lc5Var.e;
        if (i == -1 || lc5Var.f == null) {
            return;
        }
        GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(lc5Var.f.id, lc5Var);
    }

    public void setBlurRoot(View view) {
        this.a1 = view;
    }

    public void setClickCellDelegate(dc5 dc5Var) {
        this.c1 = dc5Var;
    }

    public void setDelegate(nc5 nc5Var) {
        this.b1 = nc5Var;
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

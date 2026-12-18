// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class abb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final /* synthetic */ pcb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abb(pcb pcbVar, Context context) {
        super(context);
        this.d = pcbVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        pcb pcbVar = this.d;
        return (pcbVar.a3.a(3) * pcbVar.A2.getMeasuredHeight()) + (pcbVar.a3.a(2) * pcbVar.y2.getMeasuredHeight()) + (pcbVar.a3.a(1) * pcbVar.p2.getMeasuredHeight()) + (pcbVar.a3.a(0) * pcbVar.a2.getMeasuredHeight()) + pcbVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        rbb rbbVar;
        float max = Math.max(0.0f, getHeight() - a());
        pcb pcbVar = this.d;
        bn9 bn9Var = pcbVar.m1;
        int childCount = bn9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = bn9Var.getChildAt(childCount);
            bn9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                }
                if (U == 1) {
                    max = childAt.getY();
                    break;
                }
                if (U == 0) {
                    max = childAt.getY() - pcbVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (pcbVar.a3.a(4) * pcbVar.I()) + max;
        Float f = pcbVar.Z2;
        return (f == null || (rbbVar = pcbVar.a3) == null || rbbVar.c >= 1.0f) ? a : cm.U1(f.floatValue(), a, pcbVar.a3.c);
    }

    public final void c() {
        float b = b();
        pcb pcbVar = this.d;
        yab yabVar = pcbVar.Y1;
        yabVar.setTranslationY(b - yabVar.getHeight());
        float l = Utilities.l(cm.A1(b - yabVar.getHeight(), 0.0f, cm.M(32.0f)));
        yabVar.setAlpha(pcbVar.a3.a(0) * l);
        yabVar.setScaleX(cm.U1(0.5f, 1.0f, l));
        yabVar.setScaleY(cm.U1(0.5f, 1.0f, l));
        lcb lcbVar = pcbVar.Z1;
        lcbVar.setTranslationY(b);
        pcbVar.a2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.p2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.y2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.A2.setTranslationY(lcbVar.getRealHeight() + b);
        FrameLayout frameLayout = pcbVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cm.n);
        }
        cm.U3(pcbVar.l2, pcbVar.m1.canScrollVertically(1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pcb pcbVar = this.d;
        g01 g01Var = pcbVar.n1;
        FrameLayout frameLayout = pcbVar.i2;
        pcbVar.M0(canvas, this);
        canvas.save();
        float b = b();
        lcb lcbVar = pcbVar.Z1;
        float M = cm.M((lcbVar == null || !lcbVar.S) ? 12.0f : 20.0f);
        RectF rectF = this.a;
        rectF.set(pcbVar.v0, b, getWidth() - pcbVar.v0, getHeight() + M);
        int u0 = j6c.u0(j6c.b5, pcbVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(pcbVar.v0, getHeight() - getPaddingBottom(), getWidth() - pcbVar.v0, getHeight(), paint);
            paint.setAlpha(v18.d4);
        }
        c();
        canvas.restore();
        if (g01Var != null && g01Var.getVisibility() == 0 && g01Var.getAlpha() > 0.0f) {
            if (g01Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(g01Var.getX(), g01Var.getY(), g01Var.getMeasuredWidth() + g01Var.getX(), g01Var.getMeasuredHeight() + g01Var.getY(), (int) (g01Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(g01Var.getX(), g01Var.getY(), g01Var.getX() + g01Var.getMeasuredWidth(), g01Var.getY() + g01Var.getMeasuredHeight());
            }
            canvas.translate(g01Var.getX(), g01Var.getY());
            g01Var.draw(canvas);
            canvas.restore();
        }
        pcbVar.L0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            pcb pcbVar = this.d;
            if (pcbVar.b.isAttachedToWindow()) {
                pcbVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pcb pcbVar = this.d;
        if (view == pcbVar.n1) {
            return false;
        }
        if (view == pcbVar.Y1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipPath(this.c);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        pcb pcbVar = this.d;
        FrameLayout frameLayout = pcbVar.k2;
        kz0 kz0Var = pcbVar.S2;
        if (kz0Var != null) {
            kz0Var.H(pcbVar.Z1.getFinalHeight(), pcbVar.m1() + ((pcbVar.a3.d(1) && frameLayout.getVisibility() == 0) ? frameLayout.getMeasuredHeight() : 0));
        }
        pcbVar.M1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        pcb pcbVar = this.d;
        FrameLayout frameLayout = pcbVar.k2;
        int I = pcbVar.I();
        int i3 = 0;
        setPadding(0, 0, 0, I);
        lcb lcbVar = pcbVar.Z1;
        lcbVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        pcbVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof pr5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), TLObject.FLAG_30));
            } else if (childAt == pcbVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, TLObject.FLAG_30));
            } else {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec((childAt.getLayoutParams() == null || childAt.getLayoutParams().height != -1) ? 9999 : size, TLObject.FLAG_31));
            }
        }
        setMeasuredDimension(size2, size);
        kz0 kz0Var = pcbVar.S2;
        if (kz0Var != null) {
            int finalHeight = lcbVar.getFinalHeight();
            int m1 = pcbVar.m1();
            if (pcbVar.a3.d(1) && frameLayout.getVisibility() == 0) {
                i3 = frameLayout.getMeasuredHeight();
            }
            kz0Var.H(finalHeight, m1 + i3);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cm.n);
        }
    }
}

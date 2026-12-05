// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rbb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ zbb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbb(zbb zbbVar, Context context) {
        super(context);
        this.e = zbbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        zbb zbbVar = this.e;
        int M = pl.M(6.0f) + (zbbVar.U1 - zbbVar.r0);
        int M2 = (zbbVar.U1 - zbbVar.r0) - pl.M(13.0f);
        int i2 = pl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = zbbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / pl.m);
            } else {
                f = 1.0f;
            }
            int i7 = zbbVar.r0;
            int i8 = i3 + i7;
            int i9 = pl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        zbbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        zbbVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            lvb.s0.setColor(lvb.v0(lvb.h5, zbbVar.H0));
            rectF.set(zbbVar.s0, zbbVar.r0 + i3, getMeasuredWidth() - zbbVar.s0, pl.M(24.0f) + zbbVar.r0 + i3);
            canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
        }
        int M3 = pl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, pl.M(4.0f) + i4);
        lvb.s0.setColor(lvb.v0(lvb.zj, zbbVar.H0));
        lvb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - pl.m) / pl.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
        boolean z = i > pl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pl.B(lvb.v0(lvb.h5, zbbVar.H0)) > 0.721f;
            boolean z3 = pl.B(lvb.v(lvb.v0(lvb.s8, zbbVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pl.p3(zbbVar.getWindow(), z2);
        }
        if (i > 0) {
            lvb.s0.setColor(lvb.v0(lvb.h5, zbbVar.H0));
            canvas.drawRect(zbbVar.s0, pl.m - i, getMeasuredWidth() - zbbVar.s0, pl.m, lvb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zbb zbbVar = this.e;
            if (zbbVar.U1 != 0 && motionEvent.getY() < zbbVar.U1) {
                zbbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        zbb zbbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            vbb vbbVar = zbbVar.j1;
            if (vbbVar != null && zbbVar.M1 != null) {
                vbbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        zbbVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        zbb zbbVar = this.e;
        ArrayList arrayList = zbbVar.N1;
        zbbVar.W1 = true;
        int i5 = zbbVar.s0;
        setPadding(i5, pl.m, i5, 0);
        zbbVar.W1 = false;
        if (zbbVar.F0()) {
            int measuredWidth = zbbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pl.q.x;
            }
            zbbVar.j1.d = Math.max(1, measuredWidth / pl.M(pl.Q1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - pl.M(36.0f)) / zbbVar.j1.d;
            zbbVar.E1 = size2;
            zbbVar.F1 = size2;
        } else {
            zbbVar.j1.d = 5;
            zbbVar.E1 = (View.MeasureSpec.getSize(i) - pl.M(36.0f)) / zbbVar.j1.d;
            zbbVar.F1 = pl.M(82.0f);
        }
        float f = zbbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zbbVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * zbbVar.F1) + pl.M(48.0f) + marginLayoutParams.bottomMargin + zbbVar.r0 + pl.m;
        } else {
            if (zbbVar.M1 != null) {
                i3 = (zbbVar.j1.n * zbbVar.F1) + (zbbVar.M1.size() * pl.M(60.0f)) + pl.M(8.0f) + marginLayoutParams.bottomMargin + zbbVar.r0;
                max = pl.M(24.0f);
            } else {
                max = (Math.max(zbbVar.F0() ? 2 : 3, zbbVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * zbbVar.F1) + pl.M(48.0f) + marginLayoutParams.bottomMargin + zbbVar.r0;
                i3 = pl.m;
            }
            i4 = i3 + max;
        }
        if (zbbVar.F0()) {
            i4 = (int) ((zbbVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = zbbVar.r0;
        }
        if (zbbVar.M1 != null) {
            i6 += pl.M(8.0f);
        }
        if (zbbVar.i1.getPaddingTop() != i6) {
            zbbVar.W1 = true;
            zbbVar.i1.setPadding(pl.M(10.0f), i6, pl.M(10.0f), pl.M(8.0f));
            zbbVar.A1.setPadding(0, i6, 0, 0);
            zbbVar.W1 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}

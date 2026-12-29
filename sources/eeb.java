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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eeb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ meb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eeb(meb mebVar, Context context) {
        super(context);
        this.e = mebVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        meb mebVar = this.e;
        int M = nm.M(6.0f) + (mebVar.X1 - mebVar.u0);
        int M2 = (mebVar.X1 - mebVar.u0) - nm.M(13.0f);
        int i2 = nm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = mebVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / nm.m);
            } else {
                f = 1.0f;
            }
            int i7 = mebVar.u0;
            int i8 = i3 + i7;
            int i9 = nm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        mebVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        mebVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            yle.q0.setColor(yle.u0(yle.b5, mebVar.K0));
            rectF.set(mebVar.v0, mebVar.u0 + i3, getMeasuredWidth() - mebVar.v0, nm.M(24.0f) + mebVar.u0 + i3);
            canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
        }
        int M3 = nm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, nm.M(4.0f) + i4);
        yle.q0.setColor(yle.u0(yle.rj, mebVar.K0));
        yle.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - nm.m) / nm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
        boolean z = i > nm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = nm.B(yle.u0(yle.b5, mebVar.K0)) > 0.721f;
            boolean z3 = nm.B(yle.s(yle.u0(yle.m8, mebVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(mebVar.getWindow(), z2);
        }
        if (i > 0) {
            yle.q0.setColor(yle.u0(yle.b5, mebVar.K0));
            canvas.drawRect(mebVar.v0, nm.m - i, getMeasuredWidth() - mebVar.v0, nm.m, yle.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            meb mebVar = this.e;
            if (mebVar.X1 != 0 && motionEvent.getY() < mebVar.X1) {
                mebVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        meb mebVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            ieb iebVar = mebVar.m1;
            if (iebVar != null && mebVar.P1 != null) {
                iebVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        mebVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        meb mebVar = this.e;
        ArrayList arrayList = mebVar.Q1;
        mebVar.Z1 = true;
        int i5 = mebVar.v0;
        setPadding(i5, nm.m, i5, 0);
        mebVar.Z1 = false;
        if (mebVar.G0()) {
            int measuredWidth = mebVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            mebVar.m1.d = Math.max(1, measuredWidth / nm.M(nm.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / mebVar.m1.d;
            mebVar.H1 = size2;
            mebVar.I1 = size2;
        } else {
            mebVar.m1.d = 5;
            mebVar.H1 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / mebVar.m1.d;
            mebVar.I1 = nm.M(82.0f);
        }
        float f = mebVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mebVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * mebVar.I1) + nm.M(48.0f) + marginLayoutParams.bottomMargin + mebVar.u0 + nm.m;
        } else {
            if (mebVar.P1 != null) {
                i3 = (mebVar.m1.n * mebVar.I1) + (mebVar.P1.size() * nm.M(60.0f)) + nm.M(8.0f) + marginLayoutParams.bottomMargin + mebVar.u0;
                max = nm.M(24.0f);
            } else {
                max = (Math.max(mebVar.G0() ? 2 : 3, mebVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * mebVar.I1) + nm.M(48.0f) + marginLayoutParams.bottomMargin + mebVar.u0;
                i3 = nm.m;
            }
            i4 = i3 + max;
        }
        if (mebVar.G0()) {
            i4 = (int) ((mebVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = mebVar.u0;
        }
        if (mebVar.P1 != null) {
            i6 += nm.M(8.0f);
        }
        if (mebVar.l1.getPaddingTop() != i6) {
            mebVar.Z1 = true;
            mebVar.l1.setPadding(nm.M(10.0f), i6, nm.M(10.0f), nm.M(8.0f));
            mebVar.D1.setPadding(0, i6, 0, 0);
            mebVar.Z1 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.Z1) {
            return;
        }
        super.requestLayout();
    }
}

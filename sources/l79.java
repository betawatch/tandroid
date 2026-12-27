// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l79 extends c5b implements py7 {
    public final bh9 a0;
    public final /* synthetic */ ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final ev7 g0;
    public final /* synthetic */ ProfileActivity h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l79(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new bh9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new ev7((byte) 11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.h0;
        n69 n69Var = profileActivity.B0;
        Paint paint = profileActivity.u2;
        Paint paint2 = profileActivity.C0;
        float f = profileActivity.M1 == 0 ? 1.0f : profileActivity.W1;
        Paint paint3 = this.d0;
        if (f > 0.0f) {
            paint3.setColor(fqd.q1(Math.min(1.0f, f), fqd.u0(fqd.U6, profileActivity.D0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i = fqd.U6;
        paint.setColor(fqd.u0(i, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(fqd.u0(i, profileActivity.D0));
            if (profileActivity.K1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.K1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.f0;
            arrayList.clear();
            boolean z = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = profileActivity.a.getChildAt(i2);
                profileActivity.a.getClass();
                if (RecyclerView.U(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i2));
                } else {
                    z = true;
                }
            }
            Collections.sort(arrayList, this.g0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.J1 && size > 0 && !z) {
                ((View) arrayList.get(0)).getY();
            }
            boolean z2 = false;
            for (int i3 = 0; i3 < size; i3++) {
                View view = (View) arrayList.get(i3);
                boolean z3 = view.getBackground() != null;
                profileActivity.a.getY();
                view.getY();
                if (z2 == z3) {
                    view.getAlpha();
                } else {
                    view.getAlpha();
                    z2 = z3;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (n69Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.B0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.A0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.A0.getLeft(), profileActivity.A0.getTop());
            View view2 = profileActivity.A0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int max = Math.max(profileActivity.A0.getMeasuredWidth(), profileActivity.A0.getMeasuredHeight()) / 2;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((n69Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f2 = max;
                canvas2.drawCircle(f2, f2, 0.7f * f2, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        v69 v69Var = profileActivity.X;
        if (v69Var != null && v69Var.getVisibility() == 0) {
            float alpha2 = profileActivity.X.getAlpha();
            v69 v69Var2 = profileActivity.X;
            if (alpha2 == 1.0f) {
                v69Var2.draw(canvas2);
            } else if (v69Var2.getAlpha() != 0.0f) {
                canvas2.saveLayerAlpha(profileActivity.X.getLeft(), profileActivity.X.getTop(), profileActivity.X.getRight(), profileActivity.X.getBottom(), (int) (profileActivity.X.getAlpha() * 255.0f), 31);
                canvas2.translate(profileActivity.X.getLeft(), profileActivity.X.getTop());
                profileActivity.X.draw(canvas2);
                canvas2.restore();
            }
        }
        if (profileActivity.M0) {
            return;
        }
        canvas2.save();
        d69 d69Var = profileActivity.a;
        canvas2.translate(d69Var != null ? d69Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = fqd.u0(fqd.X5, profileActivity.D0);
        int i4 = profileActivity.e7;
        d69 d69Var2 = profileActivity.a;
        an.P(canvas2, this, u0, i4, d69Var2 != null ? d69Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        boolean z2;
        sa9 sa9Var;
        boolean z3;
        n99 n99Var;
        float f;
        float f2;
        float f3;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.u6;
        u69 u69Var = profileActivity.h5;
        if (u69Var.n) {
            return u69Var.h(motionEvent);
        }
        b69 b69Var = profileActivity.R;
        if (b69Var != null && b69Var.t0()) {
            b69 b69Var2 = profileActivity.R;
            if (b69Var2.a) {
                return b69Var2.K(motionEvent);
            }
        }
        sa9 sa9Var2 = profileActivity.z0;
        if (sa9Var2 != null) {
            int i2 = 0;
            boolean z4 = sa9Var2.A0 || sa9Var2.B0;
            profileActivity.p2(fArr);
            sa9 sa9Var3 = profileActivity.z0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            o99 o99Var = sa9Var3.W;
            float f4 = an.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (sa9Var3.A0 || sa9Var3.B0) {
                                i2 = 1;
                            }
                        }
                    } else if (sa9Var3.A0 || sa9Var3.B0 || sa9Var3.C0) {
                        VelocityTracker velocityTracker = sa9Var3.F0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - sa9Var3.D0;
                        float f6 = y - sa9Var3.E0;
                        if (sa9Var3.C0) {
                            float scaledTouchSlop = ViewConfiguration.get(sa9Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) <= scaledTouchSlop || Math.abs(f5) <= Math.abs(f6) * 1.2f) {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    sa9Var3.C0 = false;
                                }
                                z = z4;
                                i = 3;
                                z2 = true;
                            } else {
                                sa9Var3.C0 = false;
                                sa9Var3.B0 = true;
                                o99Var.n = (byte) 1;
                                o99Var.o = null;
                                ArrayList arrayList = o99Var.m;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    ((n99) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                o99Var.s = 0.0d;
                                o99Var.r = 0.0d;
                                o99Var.q = 0.0d;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        o99Var.q = d;
                        o99Var.r = f3 / f4;
                        if (o99Var.n == 1) {
                            double d2 = (d - o99Var.s) / (o99Var.d * 138.0d);
                            ArrayList arrayList2 = o99Var.m;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ((n99) obj2).e -= d2;
                            }
                        }
                        o99Var.s = d;
                        sa9Var3.invalidate();
                        z = z4;
                        i = 3;
                        z2 = true;
                        i2 = 1;
                    }
                    z = z4;
                    z2 = true;
                    i = 3;
                }
                int i4 = (sa9Var3.A0 || sa9Var3.B0) ? 1 : 0;
                if (i4 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = sa9Var3.F0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            sa9Var3.F0.computeCurrentVelocity(1000);
                            f = sa9Var3.F0.getXVelocity() / f4;
                            f2 = sa9Var3.F0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        n99 n99Var2 = sa9Var3.A0 ? o99Var.o : null;
                        double d3 = (x - sa9Var3.D0) / f4;
                        z = z4;
                        double d4 = (y - sa9Var3.E0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z5 = sa9Var3.b;
                        double[] dArr = o99Var.t;
                        double[] dArr2 = o99Var.x;
                        byte b = o99Var.n;
                        n99 n99Var3 = o99Var.o;
                        o99Var.n = (byte) 0;
                        o99Var.o = null;
                        if (b != 2 || n99Var3 == null) {
                            sa9Var = sa9Var3;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (o99Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList3 = o99Var.m;
                                int size3 = arrayList3.size();
                                int i5 = 0;
                                while (i5 < size3) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    ((n99) obj3).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    o99Var.i = min <= 0.0d ? -1.0d : 1.0d;
                                }
                            }
                        } else {
                            jc6 jc6Var = n99Var3.c;
                            boolean z6 = Math.hypot(d3, d4) < 8.0d;
                            double d7 = o99Var.d(n99Var3.c, n99Var3.A, n99Var3.B);
                            n99Var3.e = d7;
                            o99Var.f(jc6Var, d7, dArr);
                            n99Var3.g = n99Var3.A - dArr[0];
                            n99Var3.h = n99Var3.B - dArr[1];
                            n99Var3.i = n99Var3.C - dArr[2];
                            o99Var.i(jc6Var, n99Var3.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            n99Var3.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            n99Var3.j = d10;
                            n99Var3.k = d11;
                            n99Var3.l = 0.0d;
                            n99Var3.K = true;
                            if (uptimeMillis - o99Var.p < 0.5d && z6) {
                                if (!z5) {
                                    n99Var3.o = uptimeMillis;
                                }
                                if (n99Var2 != null) {
                                    sa9Var = sa9Var3;
                                    ArrayList arrayList4 = sa9Var.P;
                                    int size4 = arrayList4.size();
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= size4) {
                                            break;
                                        }
                                        Object obj4 = arrayList4.get(i6);
                                        i6++;
                                        qa9 qa9Var = (qa9) obj4;
                                        if (qa9Var.a == n99Var2.a) {
                                            f31.u(sa9Var.getContext(), "https://t.me/nft/" + qa9Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            sa9Var = sa9Var3;
                        }
                        z3 = false;
                    } else {
                        sa9Var = sa9Var3;
                        z = z4;
                        double[] dArr3 = o99Var.t;
                        if (o99Var.n == 2 && (n99Var = o99Var.o) != null) {
                            double d13 = o99Var.d(n99Var.c, n99Var.A, n99Var.B);
                            n99Var.e = d13;
                            o99Var.f(n99Var.c, d13, dArr3);
                            n99Var.g = n99Var.A - dArr3[0];
                            n99Var.h = n99Var.B - dArr3[1];
                            n99Var.i = n99Var.C - dArr3[2];
                            n99Var.l = 0.0d;
                            n99Var.k = 0.0d;
                            n99Var.j = 0.0d;
                            n99Var.f = 0.0d;
                        }
                        o99Var.o = null;
                        z3 = false;
                        o99Var.n = (byte) 0;
                    }
                    sa9Var.invalidate();
                } else {
                    sa9Var = sa9Var3;
                    z = z4;
                    z3 = false;
                }
                sa9Var.C0 = z3;
                sa9Var.B0 = z3;
                sa9Var.A0 = z3;
                VelocityTracker velocityTracker3 = sa9Var.F0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    sa9Var.F0 = null;
                }
                i2 = i4;
                i = 3;
                z2 = true;
            } else {
                z = z4;
                n99 n99Var4 = null;
                sa9Var3.C0 = false;
                sa9Var3.B0 = false;
                sa9Var3.A0 = false;
                if (sa9Var3.b(x, y)) {
                    sa9Var3.D0 = x;
                    sa9Var3.E0 = y;
                    VelocityTracker velocityTracker4 = sa9Var3.F0;
                    if (velocityTracker4 == null) {
                        sa9Var3.F0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    sa9Var3.F0.addMovement(motionEvent);
                    if (sa9Var3.getParent() != null) {
                        sa9Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d14 = x / f4;
                    double d15 = y / f4;
                    boolean z7 = Math.hypot(d14 - o99Var.a, d15 - o99Var.b) < o99Var.c;
                    ArrayList arrayList5 = o99Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        n99 n99Var5 = (n99) obj5;
                        double d16 = d15;
                        if (!n99Var5.N && n99Var5.L > 0.5d && ((!z7 || n99Var5.C >= 0.0d) && Math.hypot(d14 - n99Var5.A, d16 - n99Var5.B) < n99Var5.E * 1.1d && (n99Var4 == null || n99Var5.C > n99Var4.C))) {
                            n99Var4 = n99Var5;
                        }
                        d15 = d16;
                    }
                    if (n99Var4 != null) {
                        o99Var.n = (byte) 2;
                        o99Var.o = n99Var4;
                        o99Var.p = uptimeMillis;
                        n99Var4.f = 0.0d;
                        n99Var4.K = false;
                        o99Var.s = 0.0d;
                        o99Var.r = 0.0d;
                        o99Var.q = 0.0d;
                        z2 = true;
                        sa9Var3.A0 = true;
                        i = 3;
                        sa9Var3.performHapticFeedback(3);
                        sa9Var3.invalidate();
                        i2 = 1;
                    } else {
                        i = 3;
                        z2 = true;
                        sa9Var3.C0 = true;
                        i2 = 0;
                    }
                } else {
                    i = 3;
                    z2 = true;
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                if (!z) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(i);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                return z2;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.h0;
        if (profileActivity.h5.n) {
            if (view == profileActivity.c0) {
                return true;
            }
            aVar = ((e) profileActivity).actionBar;
            if (view == aVar || view == profileActivity.s) {
                return true;
            }
        }
        if (view == profileActivity.X) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // oy7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.b0;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.T) {
                pn9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            lk4.g(th, true);
            an.h3(new k79(this, b));
        }
    }

    @Override // oy7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b0.V4 != -1 && i == 2;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = true;
        nn nnVar = profileActivity.J;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = profileActivity.K;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        nn nnVar = profileActivity.J;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = profileActivity.K;
        if (nnVar2 != null) {
            nnVar2.b();
        }
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        profileActivity.F6 = -1;
        profileActivity.f5 = false;
        profileActivity.g5 = false;
        profileActivity.T1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03b2  */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v49 */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        a aVar;
        boolean z;
        int measuredWidth;
        int max;
        int i3;
        View view;
        a aVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        ?? r8;
        int measuredWidth2;
        int max2;
        a aVar3;
        a aVar4;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        ProfileActivity profileActivity = this.h0;
        HashMap hashMap = profileActivity.c2;
        aVar = ((e) profileActivity).actionBar;
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? an.m : 0);
        d69 d69Var = profileActivity.a;
        if (d69Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d69Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        pn9 pn9Var = profileActivity.b;
        if (pn9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pn9Var.getLayoutParams();
            if (layoutParams2.topMargin != i8) {
                layoutParams2.topMargin = i8;
            }
        }
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        if (profileActivity.G0 == getMeasuredWidth() && profileActivity.H0 == getMeasuredHeight()) {
            z = false;
        } else {
            int i9 = profileActivity.G0;
            z = (i9 == 0 || i9 == getMeasuredWidth()) ? false : true;
            profileActivity.I0 = 0;
            int i10 = profileActivity.d.e.R2;
            profileActivity.G0 = getMeasuredWidth();
            profileActivity.H0 = getMeasuredHeight();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(profileActivity.a.getMeasuredHeight(), 0);
            hashMap.clear();
            for (int i11 = 0; i11 < i10; i11++) {
                int d = profileActivity.d.d(i11);
                hashMap.put(Integer.valueOf(i11), Integer.valueOf(profileActivity.I0));
                if (d == 13) {
                    profileActivity.I0 = profileActivity.a.getMeasuredHeight() + profileActivity.I0;
                } else {
                    qo9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.I0 = view2.getMeasuredHeight() + profileActivity.I0;
                }
            }
            ilb ilbVar = profileActivity.S;
            if (ilbVar != null) {
                ((FrameLayout.LayoutParams) ilbVar.getLayoutParams()).topMargin = profileActivity.r2() + an.m;
            }
        }
        boolean z3 = profileActivity.A5;
        if (!z3 && ((z2 = profileActivity.q1) || (profileActivity.J1 && profileActivity.M1 == 2))) {
            this.c0 = true;
            if (z2) {
                v3b v3bVar = profileActivity.X0;
                if (v3bVar != null) {
                    v3bVar.setAlpha(0.0f);
                    profileActivity.X0.setEnabled(false);
                    profileActivity.X0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                vaa vaaVar = profileActivity.O;
                if (vaaVar != null) {
                    vaaVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                w83 w83Var = profileActivity.M;
                if (w83Var != null) {
                    w83Var.a(1.0f);
                }
                w83 w83Var2 = profileActivity.N;
                if (w83Var2 != null) {
                    w83Var2.a(1.0f);
                }
                profileActivity.k4(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.K(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.L(-1, false);
                d89 d89Var = profileActivity.Q;
                d89Var.I = true;
                d89Var.setVisibility(0);
                profileActivity.Q.e(false, 1.0f);
                profileActivity.i0.setForegroundAlpha(1.0f);
                profileActivity.b0.setVisibility(4);
                profileActivity.r0.L();
                profileActivity.r0.setVisibility(0);
                o89 o89Var = profileActivity.U6;
                if (o89Var != null) {
                    o89Var.a(603979775);
                }
                r69 r69Var = profileActivity.y0;
                if (r69Var != null) {
                    r69Var.setExpandProgress(1.0f);
                }
                sa9 sa9Var = profileActivity.z0;
                if (sa9Var != null) {
                    sa9Var.setExpandProgress(1.0f);
                }
                b59 b59Var = profileActivity.d0;
                if (b59Var != null) {
                    b59Var.setParentExpanded(1.0f);
                }
                profileActivity.N3(1.0f);
                ib9 ib9Var = profileActivity.f0;
                if (ib9Var != null) {
                    ib9Var.setParentExpanded(1.0f);
                }
                tdb tdbVar = profileActivity.W;
                if (tdbVar != null) {
                    tdbVar.setParentExpanded(1.0f);
                }
                r8 = 0;
                profileActivity.q1 = false;
                profileActivity.h4();
            } else {
                r8 = 0;
            }
            profileActivity.R1();
            profileActivity.s2 = true;
            profileActivity.t2 = true;
            q28 e = q28.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(q28.A4, objArr);
            profileActivity.u4(r8);
            if (profileActivity.W0 != null) {
                boolean K2 = profileActivity.K2();
                v3b v3bVar2 = profileActivity.W0;
                if (K2) {
                    v3bVar2.u(21);
                } else {
                    v3bVar2.S(21);
                }
                if (profileActivity.u0 != null) {
                    profileActivity.W0.S(34);
                    profileActivity.W0.S(35);
                    profileActivity.W0.u(31);
                }
            }
            profileActivity.p2 = 1.0f;
            if (profileActivity.r2) {
                measuredWidth2 = profileActivity.r2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.k2();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.r2() + profileActivity.I0) + i8));
            }
            if (profileActivity.H1 != 0) {
                max2 += an.M(48.0f) + an.n;
                profileActivity.a.setBottomGlowOffset(an.M(48.0f) + an.n);
            } else {
                profileActivity.a.setBottomGlowOffset(0);
            }
            float f = measuredWidth2 - i8;
            profileActivity.V1 = f;
            if (profileActivity.M1 == 0) {
                profileActivity.T1 = f;
            }
            profileActivity.c.g1(0, -i8);
            profileActivity.a.setPadding(0, measuredWidth2, 0, max2);
            measureChildWithMargins(profileActivity.a, i, 0, i2, 0);
            d69 d69Var2 = profileActivity.a;
            d69Var2.layout(0, i8, d69Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.c0 = false;
        } else if (z3 && !profileActivity.J1 && !profileActivity.f5) {
            this.c0 = true;
            if (profileActivity.M0 || !(profileActivity.r2 || an.S1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.k2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.r2() + profileActivity.I0) + i8));
            } else {
                measuredWidth = profileActivity.r2();
                max = 0;
            }
            if (profileActivity.H1 != 0) {
                max += an.M(48.0f) + an.n;
                profileActivity.a.setBottomGlowOffset(an.M(48.0f) + an.n);
            } else {
                profileActivity.a.setBottomGlowOffset(0);
            }
            int paddingTop = profileActivity.a.getPaddingTop();
            int i12 = 0;
            while (true) {
                if (i12 >= profileActivity.a.getChildCount()) {
                    i3 = -1;
                    view = null;
                    break;
                } else {
                    i3 = RecyclerView.U(profileActivity.a.getChildAt(i12));
                    if (i3 != -1) {
                        view = profileActivity.a.getChildAt(i12);
                        break;
                    }
                    i12++;
                }
            }
            if (view == null && (view = profileActivity.a.getChildAt(0)) != null) {
                d69 d69Var3 = profileActivity.a;
                View I = d69Var3.I(view);
                qo9 W = I != null ? d69Var3.W(I) : null;
                i3 = W.b();
                if (i3 == -1 && (i3 = W.g) == -1) {
                    i3 = W.c;
                }
            }
            int top = view != null ? view.getTop() : measuredWidth;
            aVar2 = ((e) profileActivity).actionBar;
            if ((aVar2.r0 || profileActivity.u1) && (i4 = profileActivity.V4) >= 0) {
                profileActivity.c.g1(i4, -measuredWidth);
            } else {
                if (profileActivity.g5 || paddingTop != measuredWidth) {
                    int i13 = profileActivity.F6;
                    if (i13 >= 0) {
                        profileActivity.c.g1(i13, profileActivity.G6 - measuredWidth);
                    } else if ((z && profileActivity.s2) || view == null) {
                        i6 = 0;
                        profileActivity.c.g1(0, profileActivity.r2() - measuredWidth);
                        i5 = i6;
                        if (paddingTop == measuredWidth || profileActivity.a.getPaddingBottom() != max) {
                            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
                            i7 = 1;
                        } else {
                            i7 = i5;
                        }
                        if (i7 != 0) {
                            measureChildWithMargins(profileActivity.a, i, 0, i2, 0);
                            try {
                                d69 d69Var4 = profileActivity.a;
                                d69Var4.layout(0, i8, d69Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                        }
                        this.c0 = false;
                    } else {
                        if (i3 == 0 && !profileActivity.s2 && top > profileActivity.r2()) {
                            top = profileActivity.r2();
                        }
                        profileActivity.c.g1(i3, top - measuredWidth);
                    }
                }
                i6 = 0;
                i5 = i6;
                if (paddingTop == measuredWidth) {
                }
                profileActivity.a.setPadding(i6, measuredWidth, i6, max);
                i7 = 1;
                if (i7 != 0) {
                }
                this.c0 = false;
            }
            i5 = 1;
            i6 = 0;
            if (paddingTop == measuredWidth) {
            }
            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
            i7 = 1;
            if (i7 != 0) {
            }
            this.c0 = false;
        }
        boolean z4 = size > View.MeasureSpec.getSize(i);
        if (z4 != this.e0) {
            post(new k79(this, (byte) 0));
            this.e0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        rn0.d(profileActivity.f7, profileActivity.fragmentView);
        profileActivity.g7.d();
    }

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // oy7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        pn9 currentListView;
        int K0;
        ProfileActivity profileActivity = this.b0;
        if (view == profileActivity.a) {
            if (profileActivity.V4 == -1 || !profileActivity.T) {
                return;
            }
            aVar = ((e) profileActivity).actionBar;
            boolean z = aVar.r0;
            int top = profileActivity.R.getTop();
            boolean z2 = false;
            if (i2 >= 0) {
                if (z) {
                    pn9 currentListView2 = profileActivity.R.getCurrentListView();
                    iArr[1] = i2;
                    if (top > 0) {
                        iArr[1] = 0;
                    }
                    if (currentListView2 == null || (i4 = iArr[1]) <= 0) {
                        return;
                    }
                    currentListView2.scrollBy(0, i4);
                    return;
                }
                return;
            }
            if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((vh6) currentListView.getLayoutManager()).K0()) != -1) {
                qo9 N = currentListView.N(K0);
                int top2 = N != null ? N.a.getTop() : -1;
                int paddingTop = currentListView.getPaddingTop();
                if (top2 != paddingTop || K0 != 0) {
                    iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                    currentListView.scrollBy(0, i2);
                    z2 = true;
                }
            }
            if (z) {
                if (z2 || top >= 0) {
                    iArr[1] = i2;
                } else {
                    iArr[1] = i2 - Math.max(top, i2);
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

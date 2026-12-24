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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v19 extends oya implements us7 {
    public final mb9 U;
    public final /* synthetic */ ProfileActivity V;
    public boolean W;
    public final Paint a0;
    public boolean b0;
    public final ArrayList c0;
    public final wt7 d0;
    public final /* synthetic */ ProfileActivity e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v19(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.e0 = profileActivity;
        this.V = profileActivity;
        this.U = new mb9((byte) 3);
        this.a0 = new Paint();
        this.c0 = new ArrayList();
        this.d0 = new wt7((byte) 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.e0;
        y09 y09Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        float f = profileActivity.J1 == 0 ? 1.0f : profileActivity.T1;
        Paint paint3 = this.a0;
        if (f > 0.0f) {
            paint3.setColor(p0c.p1(Math.min(1.0f, f), p0c.u0(p0c.U6, profileActivity.A0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i = p0c.U6;
        paint.setColor(p0c.u0(i, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(p0c.u0(i, profileActivity.A0));
            if (profileActivity.H1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.H1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.c0;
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
            Collections.sort(arrayList, this.d0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.G1 && size > 0 && !z) {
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
        if (y09Var.getAlpha() > 0) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.y0);
        } else {
            canvas2 = canvas;
        }
        if (profileActivity.x0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.x0.getLeft(), profileActivity.x0.getTop());
            View view2 = profileActivity.x0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int max = Math.max(profileActivity.x0.getMeasuredWidth(), profileActivity.x0.getMeasuredHeight()) / 2;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((y09Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f2 = max;
                canvas2.drawCircle(f2, f2, 0.7f * f2, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        g19 g19Var = profileActivity.U;
        if (g19Var != null && g19Var.getVisibility() == 0) {
            float alpha2 = profileActivity.U.getAlpha();
            g19 g19Var2 = profileActivity.U;
            if (alpha2 == 1.0f) {
                g19Var2.draw(canvas2);
            } else if (g19Var2.getAlpha() != 0.0f) {
                canvas2.saveLayerAlpha(profileActivity.U.getLeft(), profileActivity.U.getTop(), profileActivity.U.getRight(), profileActivity.U.getBottom(), (int) (profileActivity.U.getAlpha() * 255.0f), 31);
                canvas2.translate(profileActivity.U.getLeft(), profileActivity.U.getTop());
                profileActivity.U.draw(canvas2);
                canvas2.restore();
            }
        }
        if (profileActivity.J0) {
            return;
        }
        canvas2.save();
        q09 q09Var = profileActivity.a;
        canvas2.translate(q09Var != null ? q09Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = p0c.u0(p0c.X5, profileActivity.A0);
        int i4 = profileActivity.W6;
        q09 q09Var2 = profileActivity.a;
        bm.P(canvas2, this, u0, i4, q09Var2 != null ? q09Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        boolean z2;
        e59 e59Var;
        boolean z3;
        z39 z39Var;
        float f;
        float f2;
        float f3;
        ProfileActivity profileActivity = this.e0;
        float[] fArr = profileActivity.m6;
        f19 f19Var = profileActivity.Z4;
        if (f19Var.n) {
            return f19Var.h(motionEvent);
        }
        o09 o09Var = profileActivity.O;
        if (o09Var != null && o09Var.t0()) {
            o09 o09Var2 = profileActivity.O;
            if (o09Var2.a) {
                return o09Var2.K(motionEvent);
            }
        }
        e59 e59Var2 = profileActivity.w0;
        if (e59Var2 != null) {
            int i2 = 0;
            boolean z4 = e59Var2.x0 || e59Var2.y0;
            profileActivity.h2(fArr);
            e59 e59Var3 = profileActivity.w0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            a49 a49Var = e59Var3.T;
            float f4 = bm.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (e59Var3.x0 || e59Var3.y0) {
                                i2 = 1;
                            }
                        }
                    } else if (e59Var3.x0 || e59Var3.y0 || e59Var3.z0) {
                        VelocityTracker velocityTracker = e59Var3.C0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - e59Var3.A0;
                        float f6 = y - e59Var3.B0;
                        if (e59Var3.z0) {
                            float scaledTouchSlop = ViewConfiguration.get(e59Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) <= scaledTouchSlop || Math.abs(f5) <= Math.abs(f6) * 1.2f) {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    e59Var3.z0 = false;
                                }
                                z = z4;
                                i = 3;
                                z2 = true;
                            } else {
                                e59Var3.z0 = false;
                                e59Var3.y0 = true;
                                a49Var.n = (byte) 1;
                                a49Var.o = null;
                                ArrayList arrayList = a49Var.m;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    ((z39) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                a49Var.s = 0.0d;
                                a49Var.r = 0.0d;
                                a49Var.q = 0.0d;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        a49Var.q = d;
                        a49Var.r = f3 / f4;
                        if (a49Var.n == 1) {
                            double d2 = (d - a49Var.s) / (a49Var.d * 138.0d);
                            ArrayList arrayList2 = a49Var.m;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ((z39) obj2).e -= d2;
                            }
                        }
                        a49Var.s = d;
                        e59Var3.invalidate();
                        z = z4;
                        i = 3;
                        z2 = true;
                        i2 = 1;
                    }
                    z = z4;
                    z2 = true;
                    i = 3;
                }
                int i4 = (e59Var3.x0 || e59Var3.y0) ? 1 : 0;
                if (i4 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = e59Var3.C0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            e59Var3.C0.computeCurrentVelocity(1000);
                            f = e59Var3.C0.getXVelocity() / f4;
                            f2 = e59Var3.C0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        z39 z39Var2 = e59Var3.x0 ? a49Var.o : null;
                        double d3 = (x - e59Var3.A0) / f4;
                        z = z4;
                        double d4 = (y - e59Var3.B0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z5 = e59Var3.b;
                        double[] dArr = a49Var.t;
                        double[] dArr2 = a49Var.x;
                        byte b = a49Var.n;
                        z39 z39Var3 = a49Var.o;
                        a49Var.n = (byte) 0;
                        a49Var.o = null;
                        if (b != 2 || z39Var3 == null) {
                            e59Var = e59Var3;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (a49Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList3 = a49Var.m;
                                int size3 = arrayList3.size();
                                int i5 = 0;
                                while (i5 < size3) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    ((z39) obj3).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    a49Var.i = min <= 0.0d ? -1.0d : 1.0d;
                                }
                            }
                        } else {
                            r66 r66Var = z39Var3.c;
                            boolean z6 = Math.hypot(d3, d4) < 8.0d;
                            double d7 = a49Var.d(z39Var3.c, z39Var3.A, z39Var3.B);
                            z39Var3.e = d7;
                            a49Var.f(r66Var, d7, dArr);
                            z39Var3.g = z39Var3.A - dArr[0];
                            z39Var3.h = z39Var3.B - dArr[1];
                            z39Var3.i = z39Var3.C - dArr[2];
                            a49Var.i(r66Var, z39Var3.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            z39Var3.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            z39Var3.j = d10;
                            z39Var3.k = d11;
                            z39Var3.l = 0.0d;
                            z39Var3.K = true;
                            if (uptimeMillis - a49Var.p < 0.5d && z6) {
                                if (!z5) {
                                    z39Var3.o = uptimeMillis;
                                }
                                if (z39Var2 != null) {
                                    e59Var = e59Var3;
                                    ArrayList arrayList4 = e59Var.M;
                                    int size4 = arrayList4.size();
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= size4) {
                                            break;
                                        }
                                        Object obj4 = arrayList4.get(i6);
                                        i6++;
                                        c59 c59Var = (c59) obj4;
                                        if (c59Var.a == z39Var2.a) {
                                            s11.u(e59Var.getContext(), "https://t.me/nft/" + c59Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            e59Var = e59Var3;
                        }
                        z3 = false;
                    } else {
                        e59Var = e59Var3;
                        z = z4;
                        double[] dArr3 = a49Var.t;
                        if (a49Var.n == 2 && (z39Var = a49Var.o) != null) {
                            double d13 = a49Var.d(z39Var.c, z39Var.A, z39Var.B);
                            z39Var.e = d13;
                            a49Var.f(z39Var.c, d13, dArr3);
                            z39Var.g = z39Var.A - dArr3[0];
                            z39Var.h = z39Var.B - dArr3[1];
                            z39Var.i = z39Var.C - dArr3[2];
                            z39Var.l = 0.0d;
                            z39Var.k = 0.0d;
                            z39Var.j = 0.0d;
                            z39Var.f = 0.0d;
                        }
                        a49Var.o = null;
                        z3 = false;
                        a49Var.n = (byte) 0;
                    }
                    e59Var.invalidate();
                } else {
                    e59Var = e59Var3;
                    z = z4;
                    z3 = false;
                }
                e59Var.z0 = z3;
                e59Var.y0 = z3;
                e59Var.x0 = z3;
                VelocityTracker velocityTracker3 = e59Var.C0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    e59Var.C0 = null;
                }
                i2 = i4;
                i = 3;
                z2 = true;
            } else {
                z = z4;
                z39 z39Var4 = null;
                e59Var3.z0 = false;
                e59Var3.y0 = false;
                e59Var3.x0 = false;
                if (e59Var3.b(x, y)) {
                    e59Var3.A0 = x;
                    e59Var3.B0 = y;
                    VelocityTracker velocityTracker4 = e59Var3.C0;
                    if (velocityTracker4 == null) {
                        e59Var3.C0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    e59Var3.C0.addMovement(motionEvent);
                    if (e59Var3.getParent() != null) {
                        e59Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d14 = x / f4;
                    double d15 = y / f4;
                    boolean z7 = Math.hypot(d14 - a49Var.a, d15 - a49Var.b) < a49Var.c;
                    ArrayList arrayList5 = a49Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        z39 z39Var5 = (z39) obj5;
                        double d16 = d15;
                        if (!z39Var5.N && z39Var5.L > 0.5d && ((!z7 || z39Var5.C >= 0.0d) && Math.hypot(d14 - z39Var5.A, d16 - z39Var5.B) < z39Var5.E * 1.1d && (z39Var4 == null || z39Var5.C > z39Var4.C))) {
                            z39Var4 = z39Var5;
                        }
                        d15 = d16;
                    }
                    if (z39Var4 != null) {
                        a49Var.n = (byte) 2;
                        a49Var.o = z39Var4;
                        a49Var.p = uptimeMillis;
                        z39Var4.f = 0.0d;
                        z39Var4.K = false;
                        a49Var.s = 0.0d;
                        a49Var.r = 0.0d;
                        a49Var.q = 0.0d;
                        z2 = true;
                        e59Var3.x0 = true;
                        i = 3;
                        e59Var3.performHapticFeedback(3);
                        e59Var3.invalidate();
                        i2 = 1;
                    } else {
                        i = 3;
                        z2 = true;
                        e59Var3.z0 = true;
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
        ProfileActivity profileActivity = this.e0;
        if (profileActivity.Z4.n) {
            if (view == profileActivity.Z) {
                return true;
            }
            aVar = ((e) profileActivity).actionBar;
            if (view == aVar || view == profileActivity.s) {
                return true;
            }
        }
        if (view == profileActivity.U) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // ts7
    public final void k(int i, View view) {
        this.U.b = 0;
    }

    @Override // us7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.V;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                bi9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
            bm.g3(new u19(this, b));
        }
    }

    @Override // ts7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.V.N4 != -1 && i == 2;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = true;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.e0;
        profileActivity.H0 = false;
        om omVar = profileActivity.G;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = profileActivity.H;
        if (omVar2 != null) {
            omVar2.b();
        }
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        profileActivity.x6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.L1();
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
        ProfileActivity profileActivity = this.e0;
        HashMap hashMap = profileActivity.Z1;
        aVar = ((e) profileActivity).actionBar;
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0);
        q09 q09Var = profileActivity.a;
        if (q09Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) q09Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        bi9 bi9Var = profileActivity.b;
        if (bi9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bi9Var.getLayoutParams();
            if (layoutParams2.topMargin != i8) {
                layoutParams2.topMargin = i8;
            }
        }
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        if (profileActivity.D0 == getMeasuredWidth() && profileActivity.E0 == getMeasuredHeight()) {
            z = false;
        } else {
            int i9 = profileActivity.D0;
            z = (i9 == 0 || i9 == getMeasuredWidth()) ? false : true;
            profileActivity.F0 = 0;
            int i10 = profileActivity.d.e.O2;
            profileActivity.D0 = getMeasuredWidth();
            profileActivity.E0 = getMeasuredHeight();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(profileActivity.a.getMeasuredHeight(), 0);
            hashMap.clear();
            for (int i11 = 0; i11 < i10; i11++) {
                int d = profileActivity.d.d(i11);
                hashMap.put(Integer.valueOf(i11), Integer.valueOf(profileActivity.F0));
                if (d == 13) {
                    profileActivity.F0 = profileActivity.a.getMeasuredHeight() + profileActivity.F0;
                } else {
                    cj9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.F0 = view2.getMeasuredHeight() + profileActivity.F0;
                }
            }
            teb tebVar = profileActivity.P;
            if (tebVar != null) {
                ((FrameLayout.LayoutParams) tebVar.getLayoutParams()).topMargin = profileActivity.j2() + bm.m;
            }
        }
        boolean z3 = profileActivity.s5;
        if (!z3 && ((z2 = profileActivity.n1) || (profileActivity.G1 && profileActivity.J1 == 2))) {
            this.W = true;
            if (z2) {
                kxa kxaVar = profileActivity.U0;
                if (kxaVar != null) {
                    kxaVar.setAlpha(0.0f);
                    profileActivity.U0.setEnabled(false);
                    profileActivity.U0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                s4a s4aVar = profileActivity.L;
                if (s4aVar != null) {
                    s4aVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                u63 u63Var = profileActivity.J;
                if (u63Var != null) {
                    u63Var.a(1.0f);
                }
                u63 u63Var2 = profileActivity.K;
                if (u63Var2 != null) {
                    u63Var2.a(1.0f);
                }
                profileActivity.a4(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.J(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.K(-1, false);
                p29 p29Var = profileActivity.N;
                p29Var.F = true;
                p29Var.setVisibility(0);
                profileActivity.N.e(false, 1.0f);
                profileActivity.f0.setForegroundAlpha(1.0f);
                profileActivity.Y.setVisibility(4);
                profileActivity.o0.L();
                profileActivity.o0.setVisibility(0);
                z29 z29Var = profileActivity.M6;
                if (z29Var != null) {
                    z29Var.a(603979775);
                }
                c19 c19Var = profileActivity.v0;
                if (c19Var != null) {
                    c19Var.setExpandProgress(1.0f);
                }
                e59 e59Var = profileActivity.w0;
                if (e59Var != null) {
                    e59Var.setExpandProgress(1.0f);
                }
                nz8 nz8Var = profileActivity.a0;
                if (nz8Var != null) {
                    nz8Var.setParentExpanded(1.0f);
                }
                profileActivity.D3(1.0f);
                v59 v59Var = profileActivity.c0;
                if (v59Var != null) {
                    v59Var.setParentExpanded(1.0f);
                }
                a7b a7bVar = profileActivity.T;
                if (a7bVar != null) {
                    a7bVar.setParentExpanded(1.0f);
                }
                r8 = 0;
                profileActivity.n1 = false;
                profileActivity.X3();
            } else {
                r8 = 0;
            }
            profileActivity.J1();
            profileActivity.p2 = true;
            profileActivity.q2 = true;
            xw7 e = xw7.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(xw7.z4, objArr);
            profileActivity.k4(r8);
            if (profileActivity.T0 != null) {
                boolean B2 = profileActivity.B2();
                kxa kxaVar2 = profileActivity.T0;
                if (B2) {
                    kxaVar2.u(21);
                } else {
                    kxaVar2.S(21);
                }
                if (profileActivity.r0 != null) {
                    profileActivity.T0.S(34);
                    profileActivity.T0.S(35);
                    profileActivity.T0.u(31);
                }
            }
            profileActivity.m2 = 1.0f;
            if (profileActivity.o2) {
                measuredWidth2 = profileActivity.j2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.c2();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.j2() + profileActivity.F0) + i8));
            }
            if (profileActivity.E1 != 0) {
                max2 += bm.M(48.0f) + bm.n;
                profileActivity.a.setBottomGlowOffset(bm.M(48.0f) + bm.n);
            } else {
                profileActivity.a.setBottomGlowOffset(0);
            }
            float f = measuredWidth2 - i8;
            profileActivity.S1 = f;
            if (profileActivity.J1 == 0) {
                profileActivity.Q1 = f;
            }
            profileActivity.c.g1(0, -i8);
            profileActivity.a.setPadding(0, measuredWidth2, 0, max2);
            measureChildWithMargins(profileActivity.a, i, 0, i2, 0);
            q09 q09Var2 = profileActivity.a;
            q09Var2.layout(0, i8, q09Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.W = false;
        } else if (z3 && !profileActivity.G1 && !profileActivity.X4) {
            this.W = true;
            if (profileActivity.J0 || !(profileActivity.o2 || bm.S1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.c2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.j2() + profileActivity.F0) + i8));
            } else {
                measuredWidth = profileActivity.j2();
                max = 0;
            }
            if (profileActivity.E1 != 0) {
                max += bm.M(48.0f) + bm.n;
                profileActivity.a.setBottomGlowOffset(bm.M(48.0f) + bm.n);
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
                q09 q09Var3 = profileActivity.a;
                View I = q09Var3.I(view);
                cj9 W = I != null ? q09Var3.W(I) : null;
                i3 = W.b();
                if (i3 == -1 && (i3 = W.g) == -1) {
                    i3 = W.c;
                }
            }
            int top = view != null ? view.getTop() : measuredWidth;
            aVar2 = ((e) profileActivity).actionBar;
            if ((aVar2.o0 || profileActivity.r1) && (i4 = profileActivity.N4) >= 0) {
                profileActivity.c.g1(i4, -measuredWidth);
            } else {
                if (profileActivity.Y4 || paddingTop != measuredWidth) {
                    int i13 = profileActivity.x6;
                    if (i13 >= 0) {
                        profileActivity.c.g1(i13, profileActivity.y6 - measuredWidth);
                    } else if ((z && profileActivity.p2) || view == null) {
                        i6 = 0;
                        profileActivity.c.g1(0, profileActivity.j2() - measuredWidth);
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
                                q09 q09Var4 = profileActivity.a;
                                q09Var4.layout(0, i8, q09Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                        this.W = false;
                    } else {
                        if (i3 == 0 && !profileActivity.p2 && top > profileActivity.j2()) {
                            top = profileActivity.j2();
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
                this.W = false;
            }
            i5 = 1;
            i6 = 0;
            if (paddingTop == measuredWidth) {
            }
            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
            i7 = 1;
            if (i7 != 0) {
            }
            this.W = false;
        }
        boolean z4 = size > View.MeasureSpec.getSize(i);
        if (z4 != this.b0) {
            post(new u19(this, (byte) 0));
            this.b0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        dm0.d(profileActivity.X6, profileActivity.fragmentView);
        profileActivity.Y6.d();
    }

    @Override // ts7
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override // ts7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        bi9 currentListView;
        int K0;
        ProfileActivity profileActivity = this.V;
        if (view == profileActivity.a) {
            if (profileActivity.N4 == -1 || !profileActivity.Q) {
                return;
            }
            aVar = ((e) profileActivity).actionBar;
            boolean z = aVar.o0;
            int top = profileActivity.O.getTop();
            boolean z2 = false;
            if (i2 >= 0) {
                if (z) {
                    bi9 currentListView2 = profileActivity.O.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((cc6) currentListView.getLayoutManager()).K0()) != -1) {
                cj9 N = currentListView.N(K0);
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
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // ts7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m89 extends i6b implements gz7 {
    public final gi9 a0;
    public final /* synthetic */ ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final wv7 g0;
    public final /* synthetic */ ProfileActivity h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m89(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new gi9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new wv7((byte) 11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.h0;
        p79 p79Var = profileActivity.B0;
        Paint paint = profileActivity.u2;
        Paint paint2 = profileActivity.C0;
        float f = profileActivity.M1 == 0 ? 1.0f : profileActivity.W1;
        Paint paint3 = this.d0;
        if (f > 0.0f) {
            paint3.setColor(l8c.q1(Math.min(1.0f, f), l8c.u0(l8c.U6, profileActivity.D0)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
        }
        int i = l8c.U6;
        paint.setColor(l8c.u0(i, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(l8c.u0(i, profileActivity.D0));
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
        if (p79Var.getAlpha() > 0) {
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
                paint2.setAlpha((int) (((p79Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f2 = max;
                canvas2.drawCircle(f2, f2, 0.7f * f2, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        x79 x79Var = profileActivity.X;
        if (x79Var != null && x79Var.getVisibility() == 0) {
            float alpha2 = profileActivity.X.getAlpha();
            x79 x79Var2 = profileActivity.X;
            if (alpha2 == 1.0f) {
                x79Var2.draw(canvas2);
            } else if (x79Var2.getAlpha() != 0.0f) {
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
        h79 h79Var = profileActivity.a;
        canvas2.translate(h79Var != null ? h79Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = l8c.u0(l8c.X5, profileActivity.D0);
        int i4 = profileActivity.e7;
        h79 h79Var2 = profileActivity.a;
        cn.P(canvas2, this, u0, i4, h79Var2 != null ? h79Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        boolean z2;
        vb9 vb9Var;
        boolean z3;
        qa9 qa9Var;
        float f;
        float f2;
        float f3;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.u6;
        w79 w79Var = profileActivity.h5;
        if (w79Var.n) {
            return w79Var.h(motionEvent);
        }
        f79 f79Var = profileActivity.R;
        if (f79Var != null && f79Var.t0()) {
            f79 f79Var2 = profileActivity.R;
            if (f79Var2.a) {
                return f79Var2.K(motionEvent);
            }
        }
        vb9 vb9Var2 = profileActivity.z0;
        if (vb9Var2 != null) {
            int i2 = 0;
            boolean z4 = vb9Var2.A0 || vb9Var2.B0;
            profileActivity.p2(fArr);
            vb9 vb9Var3 = profileActivity.z0;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            ra9 ra9Var = vb9Var3.W;
            float f4 = cn.p;
            double uptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (vb9Var3.A0 || vb9Var3.B0) {
                                i2 = 1;
                            }
                        }
                    } else if (vb9Var3.A0 || vb9Var3.B0 || vb9Var3.C0) {
                        VelocityTracker velocityTracker = vb9Var3.F0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        float f5 = x - vb9Var3.D0;
                        float f6 = y - vb9Var3.E0;
                        if (vb9Var3.C0) {
                            float scaledTouchSlop = ViewConfiguration.get(vb9Var3.getContext()).getScaledTouchSlop();
                            if (Math.abs(f5) <= scaledTouchSlop || Math.abs(f5) <= Math.abs(f6) * 1.2f) {
                                if (Math.abs(f6) > scaledTouchSlop) {
                                    vb9Var3.C0 = false;
                                }
                                z = z4;
                                i = 3;
                                z2 = true;
                            } else {
                                vb9Var3.C0 = false;
                                vb9Var3.B0 = true;
                                ra9Var.n = (byte) 1;
                                ra9Var.o = null;
                                ArrayList arrayList = ra9Var.m;
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    ((qa9) obj).f = 0.0d;
                                    f6 = f6;
                                }
                                f3 = f6;
                                ra9Var.s = 0.0d;
                                ra9Var.r = 0.0d;
                                ra9Var.q = 0.0d;
                            }
                        } else {
                            f3 = f6;
                        }
                        double d = f5 / f4;
                        ra9Var.q = d;
                        ra9Var.r = f3 / f4;
                        if (ra9Var.n == 1) {
                            double d2 = (d - ra9Var.s) / (ra9Var.d * 138.0d);
                            ArrayList arrayList2 = ra9Var.m;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ((qa9) obj2).e -= d2;
                            }
                        }
                        ra9Var.s = d;
                        vb9Var3.invalidate();
                        z = z4;
                        i = 3;
                        z2 = true;
                        i2 = 1;
                    }
                    z = z4;
                    z2 = true;
                    i = 3;
                }
                int i4 = (vb9Var3.A0 || vb9Var3.B0) ? 1 : 0;
                if (i4 != 0) {
                    if (motionEvent.getActionMasked() == 1) {
                        VelocityTracker velocityTracker2 = vb9Var3.F0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            vb9Var3.F0.computeCurrentVelocity(1000);
                            f = vb9Var3.F0.getXVelocity() / f4;
                            f2 = vb9Var3.F0.getYVelocity() / f4;
                        } else {
                            f = 0.0f;
                            f2 = 0.0f;
                        }
                        qa9 qa9Var2 = vb9Var3.A0 ? ra9Var.o : null;
                        double d3 = (x - vb9Var3.D0) / f4;
                        z = z4;
                        double d4 = (y - vb9Var3.E0) / f4;
                        double d5 = f;
                        double d6 = f2;
                        boolean z5 = vb9Var3.b;
                        double[] dArr = ra9Var.t;
                        double[] dArr2 = ra9Var.x;
                        byte b = ra9Var.n;
                        qa9 qa9Var3 = ra9Var.o;
                        ra9Var.n = (byte) 0;
                        ra9Var.o = null;
                        if (b != 2 || qa9Var3 == null) {
                            vb9Var = vb9Var3;
                            if (b == 1) {
                                double min = Math.min(Math.max((-d5) / (ra9Var.d * 138.0d), -8.0d), 8.0d);
                                ArrayList arrayList3 = ra9Var.m;
                                int size3 = arrayList3.size();
                                int i5 = 0;
                                while (i5 < size3) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    ((qa9) obj3).f = min;
                                }
                                if (Math.abs(min) > 0.25d) {
                                    ra9Var.i = min <= 0.0d ? -1.0d : 1.0d;
                                }
                            }
                        } else {
                            tc6 tc6Var = qa9Var3.c;
                            boolean z6 = Math.hypot(d3, d4) < 8.0d;
                            double d7 = ra9Var.d(qa9Var3.c, qa9Var3.A, qa9Var3.B);
                            qa9Var3.e = d7;
                            ra9Var.f(tc6Var, d7, dArr);
                            qa9Var3.g = qa9Var3.A - dArr[0];
                            qa9Var3.h = qa9Var3.B - dArr[1];
                            qa9Var3.i = qa9Var3.C - dArr[2];
                            ra9Var.i(tc6Var, qa9Var3.e, dArr2);
                            double d8 = dArr2[0];
                            double d9 = dArr2[1];
                            double max = ((d6 * d9) + (d5 * d8)) / Math.max((d9 * d9) + (d8 * d8), 1.0d);
                            qa9Var3.f = Math.min(Math.max(max, -8.0d), 8.0d);
                            double d10 = d5 - (dArr2[0] * max);
                            double d11 = d6 - (dArr2[1] * max);
                            double hypot = Math.hypot(d10, d11);
                            if (hypot > 1500.0d) {
                                double d12 = 1500.0d / hypot;
                                d10 *= d12;
                                d11 *= d12;
                            }
                            qa9Var3.j = d10;
                            qa9Var3.k = d11;
                            qa9Var3.l = 0.0d;
                            qa9Var3.K = true;
                            if (uptimeMillis - ra9Var.p < 0.5d && z6) {
                                if (!z5) {
                                    qa9Var3.o = uptimeMillis;
                                }
                                if (qa9Var2 != null) {
                                    vb9Var = vb9Var3;
                                    ArrayList arrayList4 = vb9Var.P;
                                    int size4 = arrayList4.size();
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= size4) {
                                            break;
                                        }
                                        Object obj4 = arrayList4.get(i6);
                                        i6++;
                                        tb9 tb9Var = (tb9) obj4;
                                        if (tb9Var.a == qa9Var2.a) {
                                            m31.u(vb9Var.getContext(), "https://t.me/nft/" + tb9Var.e);
                                            break;
                                        }
                                    }
                                }
                            }
                            vb9Var = vb9Var3;
                        }
                        z3 = false;
                    } else {
                        vb9Var = vb9Var3;
                        z = z4;
                        double[] dArr3 = ra9Var.t;
                        if (ra9Var.n == 2 && (qa9Var = ra9Var.o) != null) {
                            double d13 = ra9Var.d(qa9Var.c, qa9Var.A, qa9Var.B);
                            qa9Var.e = d13;
                            ra9Var.f(qa9Var.c, d13, dArr3);
                            qa9Var.g = qa9Var.A - dArr3[0];
                            qa9Var.h = qa9Var.B - dArr3[1];
                            qa9Var.i = qa9Var.C - dArr3[2];
                            qa9Var.l = 0.0d;
                            qa9Var.k = 0.0d;
                            qa9Var.j = 0.0d;
                            qa9Var.f = 0.0d;
                        }
                        ra9Var.o = null;
                        z3 = false;
                        ra9Var.n = (byte) 0;
                    }
                    vb9Var.invalidate();
                } else {
                    vb9Var = vb9Var3;
                    z = z4;
                    z3 = false;
                }
                vb9Var.C0 = z3;
                vb9Var.B0 = z3;
                vb9Var.A0 = z3;
                VelocityTracker velocityTracker3 = vb9Var.F0;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    vb9Var.F0 = null;
                }
                i2 = i4;
                i = 3;
                z2 = true;
            } else {
                z = z4;
                qa9 qa9Var4 = null;
                vb9Var3.C0 = false;
                vb9Var3.B0 = false;
                vb9Var3.A0 = false;
                if (vb9Var3.b(x, y)) {
                    vb9Var3.D0 = x;
                    vb9Var3.E0 = y;
                    VelocityTracker velocityTracker4 = vb9Var3.F0;
                    if (velocityTracker4 == null) {
                        vb9Var3.F0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker4.clear();
                    }
                    vb9Var3.F0.addMovement(motionEvent);
                    if (vb9Var3.getParent() != null) {
                        vb9Var3.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    double d14 = x / f4;
                    double d15 = y / f4;
                    boolean z7 = Math.hypot(d14 - ra9Var.a, d15 - ra9Var.b) < ra9Var.c;
                    ArrayList arrayList5 = ra9Var.m;
                    int size5 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        qa9 qa9Var5 = (qa9) obj5;
                        double d16 = d15;
                        if (!qa9Var5.N && qa9Var5.L > 0.5d && ((!z7 || qa9Var5.C >= 0.0d) && Math.hypot(d14 - qa9Var5.A, d16 - qa9Var5.B) < qa9Var5.E * 1.1d && (qa9Var4 == null || qa9Var5.C > qa9Var4.C))) {
                            qa9Var4 = qa9Var5;
                        }
                        d15 = d16;
                    }
                    if (qa9Var4 != null) {
                        ra9Var.n = (byte) 2;
                        ra9Var.o = qa9Var4;
                        ra9Var.p = uptimeMillis;
                        qa9Var4.f = 0.0d;
                        qa9Var4.K = false;
                        ra9Var.s = 0.0d;
                        ra9Var.r = 0.0d;
                        ra9Var.q = 0.0d;
                        z2 = true;
                        vb9Var3.A0 = true;
                        i = 3;
                        vb9Var3.performHapticFeedback(3);
                        vb9Var3.invalidate();
                        i2 = 1;
                    } else {
                        i = 3;
                        z2 = true;
                        vb9Var3.C0 = true;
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

    @Override // fz7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // gz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.b0;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.T) {
                uo9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            tk4.g(th, true);
            cn.g3(new l89(this, b));
        }
    }

    @Override // fz7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b0.V4 != -1 && i == 2;
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = true;
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = profileActivity.K;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = profileActivity.K;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cn.m : 0);
        h79 h79Var = profileActivity.a;
        if (h79Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h79Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        uo9 uo9Var = profileActivity.b;
        if (uo9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) uo9Var.getLayoutParams();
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
                    vp9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.I0 = view2.getMeasuredHeight() + profileActivity.I0;
                }
            }
            omb ombVar = profileActivity.S;
            if (ombVar != null) {
                ((FrameLayout.LayoutParams) ombVar.getLayoutParams()).topMargin = profileActivity.r2() + cn.m;
            }
        }
        boolean z3 = profileActivity.A5;
        if (!z3 && ((z2 = profileActivity.q1) || (profileActivity.J1 && profileActivity.M1 == 2))) {
            this.c0 = true;
            if (z2) {
                c5b c5bVar = profileActivity.X0;
                if (c5bVar != null) {
                    c5bVar.setAlpha(0.0f);
                    profileActivity.X0.setEnabled(false);
                    profileActivity.X0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                cca ccaVar = profileActivity.O;
                if (ccaVar != null) {
                    ccaVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                g93 g93Var = profileActivity.M;
                if (g93Var != null) {
                    g93Var.a(1.0f);
                }
                g93 g93Var2 = profileActivity.N;
                if (g93Var2 != null) {
                    g93Var2.a(1.0f);
                }
                profileActivity.k4(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.K(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.L(-1, false);
                g99 g99Var = profileActivity.Q;
                g99Var.I = true;
                g99Var.setVisibility(0);
                profileActivity.Q.e(false, 1.0f);
                profileActivity.i0.setForegroundAlpha(1.0f);
                profileActivity.b0.setVisibility(4);
                profileActivity.r0.L();
                profileActivity.r0.setVisibility(0);
                r99 r99Var = profileActivity.U6;
                if (r99Var != null) {
                    r99Var.a(603979775);
                }
                t79 t79Var = profileActivity.y0;
                if (t79Var != null) {
                    t79Var.setExpandProgress(1.0f);
                }
                vb9 vb9Var = profileActivity.z0;
                if (vb9Var != null) {
                    vb9Var.setExpandProgress(1.0f);
                }
                f69 f69Var = profileActivity.d0;
                if (f69Var != null) {
                    f69Var.setParentExpanded(1.0f);
                }
                profileActivity.N3(1.0f);
                lc9 lc9Var = profileActivity.f0;
                if (lc9Var != null) {
                    lc9Var.setParentExpanded(1.0f);
                }
                yeb yebVar = profileActivity.W;
                if (yebVar != null) {
                    yebVar.setParentExpanded(1.0f);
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
            j38 e = j38.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(j38.A4, objArr);
            profileActivity.u4(r8);
            if (profileActivity.W0 != null) {
                boolean K2 = profileActivity.K2();
                c5b c5bVar2 = profileActivity.W0;
                if (K2) {
                    c5bVar2.u(21);
                } else {
                    c5bVar2.S(21);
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
                max2 += cn.M(48.0f) + cn.n;
                profileActivity.a.setBottomGlowOffset(cn.M(48.0f) + cn.n);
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
            h79 h79Var2 = profileActivity.a;
            h79Var2.layout(0, i8, h79Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.c0 = false;
        } else if (z3 && !profileActivity.J1 && !profileActivity.f5) {
            this.c0 = true;
            if (profileActivity.M0 || !(profileActivity.r2 || cn.S1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.k2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.r2() + profileActivity.I0) + i8));
            } else {
                measuredWidth = profileActivity.r2();
                max = 0;
            }
            if (profileActivity.H1 != 0) {
                max += cn.M(48.0f) + cn.n;
                profileActivity.a.setBottomGlowOffset(cn.M(48.0f) + cn.n);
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
                h79 h79Var3 = profileActivity.a;
                View I = h79Var3.I(view);
                vp9 W = I != null ? h79Var3.W(I) : null;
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
                                h79 h79Var4 = profileActivity.a;
                                h79Var4.layout(0, i8, h79Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                tk4.g(e2, true);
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
            post(new l89(this, (byte) 0));
            this.e0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        vn0.d(profileActivity.f7, profileActivity.fragmentView);
        profileActivity.g7.d();
    }

    @Override // fz7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // fz7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        uo9 currentListView;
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
                    uo9 currentListView2 = profileActivity.R.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((di6) currentListView.getLayoutManager()).K0()) != -1) {
                vp9 N = currentListView.N(K0);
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

    @Override // fz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

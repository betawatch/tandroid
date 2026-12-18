// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b79 extends l4b implements vx7 {
    public final mg9 a0;
    public final /* synthetic */ ProfileActivity b0;
    public boolean c0;
    public final Paint d0;
    public boolean e0;
    public final ArrayList f0;
    public final ku7 g0;
    public final /* synthetic */ ProfileActivity h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b79(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.h0 = profileActivity;
        this.b0 = profileActivity;
        this.a0 = new mg9((byte) 3);
        this.d0 = new Paint();
        this.f0 = new ArrayList();
        this.g0 = new ku7((byte) 11);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0060  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.h0;
        b69 b69Var = profileActivity.B0;
        Paint paint = profileActivity.u2;
        Paint paint2 = profileActivity.C0;
        byte b = profileActivity.M1;
        i89 i89Var = profileActivity.J5;
        float f = b == 0 ? 1.0f : profileActivity.W1;
        Paint paint3 = this.d0;
        if (f <= 0.0f) {
            canvas2 = canvas;
        } else {
            float f2 = i89Var.a != null ? profileActivity.L5 : 0.0f;
            if (f2 < 1.0f) {
                float l = Utilities.l((f - f2) / (1.0f - f2));
                if (l > 0.0f) {
                    paint3.setColor(j6c.p1(l, j6c.u0(j6c.U6, profileActivity.D0)));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
                    if (f2 > 0.0f) {
                        i89Var.a(canvas2, f2);
                    }
                }
            }
            canvas2 = canvas;
            if (f2 > 0.0f) {
            }
        }
        int i = j6c.U6;
        paint.setColor(j6c.u0(i, profileActivity.D0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(j6c.u0(i, profileActivity.D0));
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
            boolean z2 = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = profileActivity.a.getChildAt(i2);
                profileActivity.a.getClass();
                if (RecyclerView.U(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i2));
                } else {
                    z2 = true;
                }
            }
            Collections.sort(arrayList, this.g0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.J1 && size > 0 && !z2) {
                ((View) arrayList.get(0)).getY();
            }
            int i3 = 0;
            boolean z3 = false;
            while (i3 < size) {
                View view = (View) arrayList.get(i3);
                boolean z4 = view.getBackground() != null ? true : z;
                profileActivity.a.getY();
                view.getY();
                if (z3 == z4) {
                    view.getAlpha();
                } else {
                    view.getAlpha();
                    z3 = z4;
                }
                i3++;
                z = false;
            }
        }
        super.dispatchDraw(canvas);
        if (b69Var.getAlpha() > 0) {
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.B0);
        }
        if (profileActivity.A0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.A0.getLeft(), profileActivity.A0.getTop());
            View view2 = profileActivity.A0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int max = Math.max(profileActivity.A0.getMeasuredWidth(), profileActivity.A0.getMeasuredHeight()) / 2;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((b69Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f3 = max;
                canvas2.drawCircle(f3, f3, 0.7f * f3, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.A0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        l69 l69Var = profileActivity.X;
        if (l69Var != null && l69Var.getVisibility() == 0) {
            float alpha2 = profileActivity.X.getAlpha();
            l69 l69Var2 = profileActivity.X;
            if (alpha2 == 1.0f) {
                l69Var2.draw(canvas2);
            } else if (l69Var2.getAlpha() != 0.0f) {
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
        u59 u59Var = profileActivity.a;
        canvas2.translate(u59Var != null ? u59Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = j6c.u0(j6c.X5, profileActivity.D0);
        int i4 = profileActivity.l7;
        u59 u59Var2 = profileActivity.a;
        cm.P(canvas2, this, u0, i4, u59Var2 != null ? u59Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        ProfileActivity profileActivity = this.h0;
        float[] fArr = profileActivity.C6;
        j69 j69Var = profileActivity.c5;
        if (j69Var.n) {
            return j69Var.h(motionEvent);
        }
        s59 s59Var = profileActivity.R;
        if (s59Var != null && s59Var.s0()) {
            s59 s59Var2 = profileActivity.R;
            if (s59Var2.a) {
                return s59Var2.J(motionEvent);
            }
        }
        ga9 ga9Var = profileActivity.z0;
        if (ga9Var != null) {
            boolean z = ga9Var.j0;
            profileActivity.s2(fArr);
            ga9 ga9Var2 = profileActivity.z0;
            boolean z2 = false;
            float x = motionEvent.getX() - fArr[0];
            float y = motionEvent.getY() - fArr[1];
            ga9Var2.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            z2 = ga9Var2.j0;
                        }
                    } else if (ga9Var2.i0) {
                        VelocityTracker velocityTracker = ga9Var2.q0;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (ga9Var2.j0) {
                            float f2 = (-(x - ga9Var2.m0)) / ga9Var2.d0;
                            ga9Var2.a0 += f2;
                            long eventTime = motionEvent.getEventTime() - ga9Var2.n0;
                            if (eventTime > 0) {
                                float f3 = eventTime;
                                ga9Var2.o0 = cm.U1(ga9Var2.o0, f2 / f3, Math.min(1.0f, f3 / 60.0f));
                            }
                            ga9Var2.m0 = x;
                            ga9Var2.n0 = motionEvent.getEventTime();
                            ga9Var2.invalidate();
                        } else {
                            float f4 = x - ga9Var2.k0;
                            float f5 = y - ga9Var2.l0;
                            float scaledTouchSlop = ViewConfiguration.get(ga9Var2.getContext()).getScaledTouchSlop();
                            if (Math.abs(f4) > scaledTouchSlop && Math.abs(f4) > Math.abs(f5) * 1.2f) {
                                ga9Var2.j0 = true;
                                ga9Var2.o0 = (fk6.e(131072) ? 2.4166098E-4f : 0.0f) + ga9Var2.c0;
                                ga9Var2.c0 = 0.0f;
                                ga9Var2.m0 = x;
                                ga9Var2.n0 = motionEvent.getEventTime();
                                ga9Var2.invalidate();
                            } else if (Math.abs(f5) > scaledTouchSlop) {
                                ga9Var2.i0 = false;
                            }
                        }
                        z2 = true;
                    }
                }
                boolean z3 = ga9Var2.j0;
                if (z3) {
                    if (ga9Var2.q0 == null || motionEvent.getActionMasked() != 1) {
                        f = 0.0f;
                    } else {
                        ga9Var2.q0.addMovement(motionEvent);
                        ga9Var2.q0.computeCurrentVelocity(1);
                        f = (-ga9Var2.q0.getXVelocity()) / ga9Var2.d0;
                    }
                    ga9Var2.c0 = Utilities.i(f, 0.015707964f, -0.015707964f) - (fk6.e(131072) ? 2.4166098E-4f : 0.0f);
                    ga9Var2.b0 = AnimationUtils.currentAnimationTimeMillis();
                    ga9Var2.invalidate();
                }
                ga9Var2.j0 = false;
                ga9Var2.i0 = false;
                VelocityTracker velocityTracker2 = ga9Var2.q0;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    ga9Var2.q0 = null;
                }
                z2 = z3;
            } else {
                ga9Var2.j0 = false;
                boolean b = ga9Var2.b(x, y);
                ga9Var2.i0 = b;
                if (b) {
                    ga9Var2.k0 = x;
                    ga9Var2.l0 = y;
                    VelocityTracker velocityTracker3 = ga9Var2.q0;
                    if (velocityTracker3 == null) {
                        ga9Var2.q0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    ga9Var2.q0.addMovement(motionEvent);
                    if (ga9Var2.getParent() != null) {
                        ga9Var2.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            if (z2) {
                if (!z) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        ProfileActivity profileActivity = this.h0;
        if (profileActivity.c5.n) {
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

    @Override // ux7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // vx7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.b0;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.T) {
                bn9 currentListView = profileActivity.R.getCurrentListView();
                if (profileActivity.R.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            pj4.g(th, true);
            cm.f3(new a79(this, b));
        }
    }

    @Override // ux7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b0.Q4 != -1 && i == 2;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = true;
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            pmVar.a();
        }
        pm pmVar2 = profileActivity.K;
        if (pmVar2 != null) {
            pmVar2.a();
        }
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.h0;
        profileActivity.K0 = false;
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            pmVar.b();
        }
        pm pmVar2 = profileActivity.K;
        if (pmVar2 != null) {
            pmVar2.b();
        }
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        profileActivity.M6 = -1;
        profileActivity.a5 = false;
        profileActivity.b5 = false;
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
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cm.m : 0);
        u59 u59Var = profileActivity.a;
        if (u59Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u59Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        bn9 bn9Var = profileActivity.b;
        if (bn9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bn9Var.getLayoutParams();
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
            int i10 = profileActivity.d.f.R2;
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
                    co9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.I0 = view2.getMeasuredHeight() + profileActivity.I0;
                }
            }
            rkb rkbVar = profileActivity.S;
            if (rkbVar != null) {
                ((FrameLayout.LayoutParams) rkbVar.getLayoutParams()).topMargin = profileActivity.v2() + cm.m;
            }
        }
        boolean z3 = profileActivity.u5;
        if (!z3 && ((z2 = profileActivity.q1) || (profileActivity.J1 && profileActivity.M1 == 2))) {
            this.c0 = true;
            if (z2) {
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null) {
                    g3bVar.setAlpha(0.0f);
                    profileActivity.X0.setEnabled(false);
                    profileActivity.X0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                oaa oaaVar = profileActivity.O;
                if (oaaVar != null) {
                    oaaVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                c83 c83Var = profileActivity.M;
                if (c83Var != null) {
                    c83Var.a(1.0f);
                }
                c83 c83Var2 = profileActivity.N;
                if (c83Var2 != null) {
                    c83Var2.a(1.0f);
                }
                profileActivity.f4(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.I(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.J(-1, false);
                u79 u79Var = profileActivity.Q;
                u79Var.I = true;
                u79Var.setVisibility(0);
                profileActivity.Q.e(false, 1.0f);
                profileActivity.i0.setForegroundAlpha(1.0f);
                profileActivity.b0.setVisibility(4);
                profileActivity.r0.L();
                profileActivity.r0.setVisibility(0);
                f89 f89Var = profileActivity.b7;
                if (f89Var != null) {
                    f89Var.a(603979775);
                }
                g69 g69Var = profileActivity.y0;
                if (g69Var != null) {
                    g69Var.setExpandProgress(1.0f);
                }
                ga9 ga9Var = profileActivity.z0;
                if (ga9Var != null) {
                    ga9Var.setExpandProgress(1.0f);
                }
                r49 r49Var = profileActivity.d0;
                if (r49Var != null) {
                    r49Var.setParentExpanded(1.0f);
                }
                profileActivity.I3(1.0f);
                ta9 ta9Var = profileActivity.f0;
                if (ta9Var != null) {
                    ta9Var.setParentExpanded(1.0f);
                }
                bdb bdbVar = profileActivity.W;
                if (bdbVar != null) {
                    bdbVar.setParentExpanded(1.0f);
                }
                r8 = 0;
                profileActivity.q1 = false;
                profileActivity.c4();
            } else {
                r8 = 0;
            }
            profileActivity.R1();
            profileActivity.s2 = true;
            profileActivity.t2 = true;
            v18 e = v18.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(v18.w4, objArr);
            profileActivity.p4(r8);
            if (profileActivity.W0 != null) {
                boolean I2 = profileActivity.I2();
                g3b g3bVar2 = profileActivity.W0;
                if (I2) {
                    g3bVar2.u(21);
                } else {
                    g3bVar2.S(21);
                }
                if (profileActivity.u0 != null) {
                    profileActivity.W0.S(34);
                    profileActivity.W0.S(35);
                    profileActivity.W0.u(31);
                }
            }
            profileActivity.p2 = 1.0f;
            if (profileActivity.r2) {
                measuredWidth2 = profileActivity.v2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.l2();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.v2() + profileActivity.I0) + i8));
            }
            if (profileActivity.H1 != 0) {
                max2 += cm.M(48.0f) + cm.n;
                profileActivity.a.setBottomGlowOffset(cm.M(48.0f) + cm.n);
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
            u59 u59Var2 = profileActivity.a;
            u59Var2.layout(0, i8, u59Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.c0 = false;
        } else if (z3 && !profileActivity.J1 && !profileActivity.a5) {
            this.c0 = true;
            if (profileActivity.M0 || !(profileActivity.r2 || cm.R1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.l2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.v2() + profileActivity.I0) + i8));
            } else {
                measuredWidth = profileActivity.v2();
                max = 0;
            }
            if (profileActivity.H1 != 0) {
                max += cm.M(48.0f) + cm.n;
                profileActivity.a.setBottomGlowOffset(cm.M(48.0f) + cm.n);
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
                u59 u59Var3 = profileActivity.a;
                View I = u59Var3.I(view);
                co9 W = I != null ? u59Var3.W(I) : null;
                i3 = W.b();
                if (i3 == -1 && (i3 = W.g) == -1) {
                    i3 = W.c;
                }
            }
            int top = view != null ? view.getTop() : measuredWidth;
            aVar2 = ((e) profileActivity).actionBar;
            if ((aVar2.r0 || profileActivity.u1) && (i4 = profileActivity.Q4) >= 0) {
                profileActivity.c.g1(i4, -measuredWidth);
            } else {
                if (profileActivity.b5 || paddingTop != measuredWidth) {
                    int i13 = profileActivity.M6;
                    if (i13 >= 0) {
                        profileActivity.c.g1(i13, profileActivity.N6 - measuredWidth);
                    } else if ((z && profileActivity.s2) || view == null) {
                        i6 = 0;
                        profileActivity.c.g1(0, profileActivity.v2() - measuredWidth);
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
                                u59 u59Var4 = profileActivity.a;
                                u59Var4.layout(0, i8, u59Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                pj4.g(e2, true);
                            }
                        }
                        this.c0 = false;
                    } else {
                        if (i3 == 0 && !profileActivity.s2 && top > profileActivity.v2()) {
                            top = profileActivity.v2();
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
            post(new a79(this, (byte) 0));
            this.e0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.h0;
        um0.d(profileActivity.m7, profileActivity.fragmentView);
        profileActivity.n7.d();
    }

    @Override // ux7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override // ux7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        bn9 currentListView;
        int K0;
        ProfileActivity profileActivity = this.b0;
        if (view == profileActivity.a) {
            if (profileActivity.Q4 == -1 || !profileActivity.T) {
                return;
            }
            aVar = ((e) profileActivity).actionBar;
            boolean z = aVar.r0;
            int top = profileActivity.R.getTop();
            boolean z2 = false;
            if (i2 >= 0) {
                if (z) {
                    bn9 currentListView2 = profileActivity.R.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.R.getCurrentListView()) != null && (K0 = ((ug6) currentListView.getLayoutManager()).K0()) != -1) {
                co9 N = currentListView.N(K0);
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

    @Override // ux7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

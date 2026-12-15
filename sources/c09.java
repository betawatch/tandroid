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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c09 extends jwa implements mr7 {
    public final l99 U;
    public final /* synthetic */ ProfileActivity V;
    public boolean W;
    public final Paint a0;
    public boolean b0;
    public final ArrayList c0;
    public final ks7 d0;
    public final /* synthetic */ ProfileActivity e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c09(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.e0 = profileActivity;
        this.V = profileActivity;
        this.U = new l99((byte) 3);
        this.a0 = new Paint();
        this.c0 = new ArrayList();
        this.d0 = new ks7((byte) 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0060  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.e0;
        bz8 bz8Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        byte b = profileActivity.J1;
        k19 k19Var = profileActivity.G5;
        float f = b == 0 ? 1.0f : profileActivity.T1;
        Paint paint3 = this.a0;
        if (f <= 0.0f) {
            canvas2 = canvas;
        } else {
            float f2 = k19Var.a != null ? profileActivity.I5 : 0.0f;
            if (f2 < 1.0f) {
                float l = Utilities.l((f - f2) / (1.0f - f2));
                if (l > 0.0f) {
                    paint3.setColor(vxb.p1(l, vxb.u0(vxb.U6, profileActivity.A0)));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
                    if (f2 > 0.0f) {
                        k19Var.a(canvas2, f2);
                    }
                }
            }
            canvas2 = canvas;
            if (f2 > 0.0f) {
            }
        }
        int i = vxb.U6;
        paint.setColor(vxb.u0(i, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(vxb.u0(i, profileActivity.A0));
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
            boolean z2 = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = profileActivity.a.getChildAt(i2);
                profileActivity.a.getClass();
                if (RecyclerView.T(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i2));
                } else {
                    z2 = true;
                }
            }
            Collections.sort(arrayList, this.d0);
            profileActivity.a.getY();
            int size = arrayList.size();
            if (!profileActivity.G1 && size > 0 && !z2) {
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
        if (bz8Var.getAlpha() > 0) {
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), profileActivity.y0);
        }
        if (profileActivity.x0 != null) {
            int save = canvas2.save();
            canvas2.translate(profileActivity.x0.getLeft(), profileActivity.x0.getTop());
            View view2 = profileActivity.x0;
            aVar = ((e) profileActivity).actionBar;
            if (view2 == aVar.getBackButton()) {
                int max = Math.max(profileActivity.x0.getMeasuredWidth(), profileActivity.x0.getMeasuredHeight()) / 2;
                int alpha = paint2.getAlpha();
                paint2.setAlpha((int) (((bz8Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f3 = max;
                canvas2.drawCircle(f3, f3, 0.7f * f3, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        lz8 lz8Var = profileActivity.U;
        if (lz8Var != null && lz8Var.getVisibility() == 0) {
            float alpha2 = profileActivity.U.getAlpha();
            lz8 lz8Var2 = profileActivity.U;
            if (alpha2 == 1.0f) {
                lz8Var2.draw(canvas2);
            } else if (lz8Var2.getAlpha() != 0.0f) {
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
        uy8 uy8Var = profileActivity.a;
        canvas2.translate(uy8Var != null ? uy8Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = vxb.u0(vxb.X5, profileActivity.A0);
        int i4 = profileActivity.i7;
        uy8 uy8Var2 = profileActivity.a;
        bm.P(canvas2, this, u0, i4, uy8Var2 != null ? uy8Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        gra[] graVarArr;
        gra graVar;
        ProfileActivity profileActivity = this.e0;
        float[] fArr = profileActivity.z6;
        jz8 jz8Var = profileActivity.Z4;
        if (jz8Var.n) {
            return jz8Var.h(motionEvent);
        }
        sy8 sy8Var = profileActivity.O;
        boolean z = false;
        if (sy8Var != null && (graVar = (graVarArr = sy8Var.n0)[0]) != null && graVar.h.getFastScroll() != null && graVarArr[0].h.getFastScroll().n) {
            sy8 sy8Var2 = profileActivity.O;
            if (sy8Var2.d) {
                return sy8Var2.K(motionEvent);
            }
        }
        sy8 sy8Var3 = profileActivity.O;
        if (sy8Var3 == null || !sy8Var3.B(motionEvent)) {
            i39 i39Var = profileActivity.w0;
            if (i39Var != null) {
                boolean z2 = i39Var.g0;
                profileActivity.l2(fArr);
                i39 i39Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                i39Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = i39Var2.g0;
                            }
                        } else if (i39Var2.f0) {
                            VelocityTracker velocityTracker = i39Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (i39Var2.g0) {
                                float f2 = (-(x - i39Var2.j0)) / i39Var2.a0;
                                i39Var2.U += f2;
                                long eventTime = motionEvent.getEventTime() - i39Var2.k0;
                                if (eventTime > 0) {
                                    float f3 = eventTime;
                                    i39Var2.l0 = bm.U1(i39Var2.l0, f2 / f3, Math.min(1.0f, f3 / 60.0f));
                                }
                                i39Var2.j0 = x;
                                i39Var2.k0 = motionEvent.getEventTime();
                                i39Var2.invalidate();
                            } else {
                                float f4 = x - i39Var2.h0;
                                float f5 = y - i39Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(i39Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f4) > scaledTouchSlop && Math.abs(f4) > Math.abs(f5) * 1.2f) {
                                    i39Var2.g0 = true;
                                    i39Var2.l0 = (we6.e(131072) ? 2.4166098E-4f : 0.0f) + i39Var2.W;
                                    i39Var2.W = 0.0f;
                                    i39Var2.j0 = x;
                                    i39Var2.k0 = motionEvent.getEventTime();
                                    i39Var2.invalidate();
                                } else if (Math.abs(f5) > scaledTouchSlop) {
                                    i39Var2.f0 = false;
                                }
                            }
                            z = true;
                        }
                    }
                    boolean z3 = i39Var2.g0;
                    if (z3) {
                        if (i39Var2.n0 == null || motionEvent.getActionMasked() != 1) {
                            f = 0.0f;
                        } else {
                            i39Var2.n0.addMovement(motionEvent);
                            i39Var2.n0.computeCurrentVelocity(1);
                            f = (-i39Var2.n0.getXVelocity()) / i39Var2.a0;
                        }
                        i39Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - (we6.e(131072) ? 2.4166098E-4f : 0.0f);
                        i39Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        i39Var2.invalidate();
                    }
                    i39Var2.g0 = false;
                    i39Var2.f0 = false;
                    VelocityTracker velocityTracker2 = i39Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        i39Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    i39Var2.g0 = false;
                    boolean b = i39Var2.b(x, y);
                    i39Var2.f0 = b;
                    if (b) {
                        i39Var2.h0 = x;
                        i39Var2.i0 = y;
                        VelocityTracker velocityTracker3 = i39Var2.n0;
                        if (velocityTracker3 == null) {
                            i39Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        i39Var2.n0.addMovement(motionEvent);
                        if (i39Var2.getParent() != null) {
                            i39Var2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (z) {
                    if (!z2) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setAction(3);
                        super.dispatchTouchEvent(obtain);
                        obtain.recycle();
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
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

    @Override // lr7
    public final void k(int i, View view) {
        this.U.b = 0;
    }

    @Override // mr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.V;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                ag9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
            bm.f3(new b09(this, b));
        }
    }

    @Override // lr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.V.N4 != -1 && i == 2;
    }

    @Override // jwa, android.view.ViewGroup, android.view.View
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

    @Override // jwa, android.view.ViewGroup, android.view.View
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

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        profileActivity.J6 = -1;
        profileActivity.X4 = false;
        profileActivity.Y4 = false;
        profileActivity.M1();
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
        uy8 uy8Var = profileActivity.a;
        if (uy8Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uy8Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        ag9 ag9Var = profileActivity.b;
        if (ag9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ag9Var.getLayoutParams();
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
            int i10 = profileActivity.d.f.O2;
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
                    bh9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.F0 = view2.getMeasuredHeight() + profileActivity.F0;
                }
            }
            tcb tcbVar = profileActivity.P;
            if (tcbVar != null) {
                ((FrameLayout.LayoutParams) tcbVar.getLayoutParams()).topMargin = profileActivity.o2() + bm.m;
            }
        }
        boolean z3 = profileActivity.r5;
        if (!z3 && ((z2 = profileActivity.n1) || (profileActivity.G1 && profileActivity.J1 == 2))) {
            this.W = true;
            if (z2) {
                fva fvaVar = profileActivity.U0;
                if (fvaVar != null) {
                    fvaVar.setAlpha(0.0f);
                    profileActivity.U0.setEnabled(false);
                    profileActivity.U0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                s2a s2aVar = profileActivity.L;
                if (s2aVar != null) {
                    s2aVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                z63 z63Var = profileActivity.J;
                if (z63Var != null) {
                    z63Var.a(1.0f);
                }
                z63 z63Var2 = profileActivity.K;
                if (z63Var2 != null) {
                    z63Var2.a(1.0f);
                }
                profileActivity.Y3(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.K(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.L(-1, false);
                x09 x09Var = profileActivity.N;
                x09Var.F = true;
                x09Var.setVisibility(0);
                profileActivity.N.e(false, 1.0f);
                profileActivity.f0.setForegroundAlpha(1.0f);
                profileActivity.Y.setVisibility(4);
                profileActivity.o0.L();
                profileActivity.o0.setVisibility(0);
                h19 h19Var = profileActivity.Y6;
                if (h19Var != null) {
                    h19Var.a(603979775);
                }
                gz8 gz8Var = profileActivity.v0;
                if (gz8Var != null) {
                    gz8Var.setExpandProgress(1.0f);
                }
                i39 i39Var = profileActivity.w0;
                if (i39Var != null) {
                    i39Var.setExpandProgress(1.0f);
                }
                sx8 sx8Var = profileActivity.a0;
                if (sx8Var != null) {
                    sx8Var.setParentExpanded(1.0f);
                }
                profileActivity.B3(1.0f);
                v39 v39Var = profileActivity.c0;
                if (v39Var != null) {
                    v39Var.setParentExpanded(1.0f);
                }
                b5b b5bVar = profileActivity.T;
                if (b5bVar != null) {
                    b5bVar.setParentExpanded(1.0f);
                }
                r8 = 0;
                profileActivity.n1 = false;
                profileActivity.V3();
            } else {
                r8 = 0;
            }
            profileActivity.K1();
            profileActivity.p2 = true;
            profileActivity.q2 = true;
            ov7 e = ov7.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(ov7.w4, objArr);
            profileActivity.i4(r8);
            if (profileActivity.T0 != null) {
                boolean B2 = profileActivity.B2();
                fva fvaVar2 = profileActivity.T0;
                if (B2) {
                    fvaVar2.u(21);
                } else {
                    fvaVar2.S(21);
                }
                if (profileActivity.r0 != null) {
                    profileActivity.T0.S(34);
                    profileActivity.T0.S(35);
                    profileActivity.T0.u(31);
                }
            }
            profileActivity.m2 = 1.0f;
            if (profileActivity.o2) {
                measuredWidth2 = profileActivity.o2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.e2();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.o2() + profileActivity.F0) + i8));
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
            uy8 uy8Var2 = profileActivity.a;
            uy8Var2.layout(0, i8, uy8Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.W = false;
        } else if (z3 && !profileActivity.G1 && !profileActivity.X4) {
            this.W = true;
            if (profileActivity.J0 || !(profileActivity.o2 || bm.R1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.e2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.o2() + profileActivity.F0) + i8));
            } else {
                measuredWidth = profileActivity.o2();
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
                    i3 = RecyclerView.T(profileActivity.a.getChildAt(i12));
                    if (i3 != -1) {
                        view = profileActivity.a.getChildAt(i12);
                        break;
                    }
                    i12++;
                }
            }
            if (view == null && (view = profileActivity.a.getChildAt(0)) != null) {
                uy8 uy8Var3 = profileActivity.a;
                View H = uy8Var3.H(view);
                bh9 V = H != null ? uy8Var3.V(H) : null;
                i3 = V.b();
                if (i3 == -1 && (i3 = V.g) == -1) {
                    i3 = V.c;
                }
            }
            int top = view != null ? view.getTop() : measuredWidth;
            aVar2 = ((e) profileActivity).actionBar;
            if ((aVar2.o0 || profileActivity.r1) && (i4 = profileActivity.N4) >= 0) {
                profileActivity.c.g1(i4, -measuredWidth);
            } else {
                if (profileActivity.Y4 || paddingTop != measuredWidth) {
                    int i13 = profileActivity.J6;
                    if (i13 >= 0) {
                        profileActivity.c.g1(i13, profileActivity.K6 - measuredWidth);
                    } else if ((z && profileActivity.p2) || view == null) {
                        i6 = 0;
                        profileActivity.c.g1(0, profileActivity.o2() - measuredWidth);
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
                                uy8 uy8Var4 = profileActivity.a;
                                uy8Var4.layout(0, i8, uy8Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                        this.W = false;
                    } else {
                        if (i3 == 0 && !profileActivity.p2 && top > profileActivity.o2()) {
                            top = profileActivity.o2();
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
            post(new b09(this, (byte) 0));
            this.b0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.e0;
        em0.d(profileActivity.j7, profileActivity.fragmentView);
        profileActivity.k7.d();
    }

    @Override // lr7
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override // lr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        ag9 currentListView;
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
                    ag9 currentListView2 = profileActivity.O.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((lb6) currentListView.getLayoutManager()).K0()) != -1) {
                bh9 M = currentListView.M(K0);
                int top2 = M != null ? M.a.getTop() : -1;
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

    @Override // lr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k09 extends pwa implements sr7 {
    public final r99 U;
    public final /* synthetic */ ProfileActivity V;
    public boolean W;
    public final Paint a0;
    public boolean b0;
    public final ArrayList c0;
    public final qs7 d0;
    public final /* synthetic */ ProfileActivity e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k09(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.e0 = profileActivity;
        this.V = profileActivity;
        this.U = new r99((byte) 3);
        this.a0 = new Paint();
        this.c0 = new ArrayList();
        this.d0 = new qs7((byte) 10);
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
        iz8 iz8Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        byte b = profileActivity.J1;
        q19 q19Var = profileActivity.G5;
        float f = b == 0 ? 1.0f : profileActivity.T1;
        Paint paint3 = this.a0;
        if (f <= 0.0f) {
            canvas2 = canvas;
        } else {
            float f2 = q19Var.a != null ? profileActivity.I5 : 0.0f;
            if (f2 < 1.0f) {
                float l = Utilities.l((f - f2) / (1.0f - f2));
                if (l > 0.0f) {
                    paint3.setColor(gyb.p1(l, gyb.u0(gyb.U6, profileActivity.A0)));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
                    if (f2 > 0.0f) {
                        q19Var.a(canvas2, f2);
                    }
                }
            }
            canvas2 = canvas;
            if (f2 > 0.0f) {
            }
        }
        int i = gyb.U6;
        paint.setColor(gyb.u0(i, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(gyb.u0(i, profileActivity.A0));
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
        if (iz8Var.getAlpha() > 0) {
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
                paint2.setAlpha((int) (((iz8Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f3 = max;
                canvas2.drawCircle(f3, f3, 0.7f * f3, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        sz8 sz8Var = profileActivity.U;
        if (sz8Var != null && sz8Var.getVisibility() == 0) {
            float alpha2 = profileActivity.U.getAlpha();
            sz8 sz8Var2 = profileActivity.U;
            if (alpha2 == 1.0f) {
                sz8Var2.draw(canvas2);
            } else if (sz8Var2.getAlpha() != 0.0f) {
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
        bz8 bz8Var = profileActivity.a;
        canvas2.translate(bz8Var != null ? bz8Var.getTranslationX() : 0.0f, 0.0f);
        int u0 = gyb.u0(gyb.X5, profileActivity.A0);
        int i4 = profileActivity.i7;
        bz8 bz8Var2 = profileActivity.a;
        bm.P(canvas2, this, u0, i4, bz8Var2 != null ? bz8Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        nra[] nraVarArr;
        nra nraVar;
        ProfileActivity profileActivity = this.e0;
        float[] fArr = profileActivity.z6;
        qz8 qz8Var = profileActivity.Z4;
        if (qz8Var.n) {
            return qz8Var.h(motionEvent);
        }
        zy8 zy8Var = profileActivity.O;
        boolean z = false;
        if (zy8Var != null && (nraVar = (nraVarArr = zy8Var.n0)[0]) != null && nraVar.h.getFastScroll() != null && nraVarArr[0].h.getFastScroll().n) {
            zy8 zy8Var2 = profileActivity.O;
            if (zy8Var2.d) {
                return zy8Var2.K(motionEvent);
            }
        }
        zy8 zy8Var3 = profileActivity.O;
        if (zy8Var3 == null || !zy8Var3.B(motionEvent)) {
            o39 o39Var = profileActivity.w0;
            if (o39Var != null) {
                boolean z2 = o39Var.g0;
                profileActivity.l2(fArr);
                o39 o39Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                o39Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = o39Var2.g0;
                            }
                        } else if (o39Var2.f0) {
                            VelocityTracker velocityTracker = o39Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (o39Var2.g0) {
                                float f2 = (-(x - o39Var2.j0)) / o39Var2.a0;
                                o39Var2.U += f2;
                                long eventTime = motionEvent.getEventTime() - o39Var2.k0;
                                if (eventTime > 0) {
                                    float f3 = eventTime;
                                    o39Var2.l0 = bm.U1(o39Var2.l0, f2 / f3, Math.min(1.0f, f3 / 60.0f));
                                }
                                o39Var2.j0 = x;
                                o39Var2.k0 = motionEvent.getEventTime();
                                o39Var2.invalidate();
                            } else {
                                float f4 = x - o39Var2.h0;
                                float f5 = y - o39Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(o39Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f4) > scaledTouchSlop && Math.abs(f4) > Math.abs(f5) * 1.2f) {
                                    o39Var2.g0 = true;
                                    o39Var2.l0 = (bf6.e(131072) ? 2.4166098E-4f : 0.0f) + o39Var2.W;
                                    o39Var2.W = 0.0f;
                                    o39Var2.j0 = x;
                                    o39Var2.k0 = motionEvent.getEventTime();
                                    o39Var2.invalidate();
                                } else if (Math.abs(f5) > scaledTouchSlop) {
                                    o39Var2.f0 = false;
                                }
                            }
                            z = true;
                        }
                    }
                    boolean z3 = o39Var2.g0;
                    if (z3) {
                        if (o39Var2.n0 == null || motionEvent.getActionMasked() != 1) {
                            f = 0.0f;
                        } else {
                            o39Var2.n0.addMovement(motionEvent);
                            o39Var2.n0.computeCurrentVelocity(1);
                            f = (-o39Var2.n0.getXVelocity()) / o39Var2.a0;
                        }
                        o39Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - (bf6.e(131072) ? 2.4166098E-4f : 0.0f);
                        o39Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        o39Var2.invalidate();
                    }
                    o39Var2.g0 = false;
                    o39Var2.f0 = false;
                    VelocityTracker velocityTracker2 = o39Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        o39Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    o39Var2.g0 = false;
                    boolean b = o39Var2.b(x, y);
                    o39Var2.f0 = b;
                    if (b) {
                        o39Var2.h0 = x;
                        o39Var2.i0 = y;
                        VelocityTracker velocityTracker3 = o39Var2.n0;
                        if (velocityTracker3 == null) {
                            o39Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        o39Var2.n0.addMovement(motionEvent);
                        if (o39Var2.getParent() != null) {
                            o39Var2.getParent().requestDisallowInterceptTouchEvent(true);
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

    @Override // rr7
    public final void k(int i, View view) {
        this.U.b = 0;
    }

    @Override // sr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.V;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                gg9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            cg4.g(th, true);
            bm.f3(new j09(this, b));
        }
    }

    @Override // rr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.V.N4 != -1 && i == 2;
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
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

    @Override // pwa, android.view.ViewGroup, android.view.View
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

    @Override // pwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        bz8 bz8Var = profileActivity.a;
        if (bz8Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bz8Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        gg9 gg9Var = profileActivity.b;
        if (gg9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gg9Var.getLayoutParams();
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
                    hh9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.F0 = view2.getMeasuredHeight() + profileActivity.F0;
                }
            }
            zcb zcbVar = profileActivity.P;
            if (zcbVar != null) {
                ((FrameLayout.LayoutParams) zcbVar.getLayoutParams()).topMargin = profileActivity.o2() + bm.m;
            }
        }
        boolean z3 = profileActivity.r5;
        if (!z3 && ((z2 = profileActivity.n1) || (profileActivity.G1 && profileActivity.J1 == 2))) {
            this.W = true;
            if (z2) {
                lva lvaVar = profileActivity.U0;
                if (lvaVar != null) {
                    lvaVar.setAlpha(0.0f);
                    profileActivity.U0.setEnabled(false);
                    profileActivity.U0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                y2a y2aVar = profileActivity.L;
                if (y2aVar != null) {
                    y2aVar.b(-1275068417);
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
                d19 d19Var = profileActivity.N;
                d19Var.F = true;
                d19Var.setVisibility(0);
                profileActivity.N.e(false, 1.0f);
                profileActivity.f0.setForegroundAlpha(1.0f);
                profileActivity.Y.setVisibility(4);
                profileActivity.o0.L();
                profileActivity.o0.setVisibility(0);
                n19 n19Var = profileActivity.Y6;
                if (n19Var != null) {
                    n19Var.a(603979775);
                }
                nz8 nz8Var = profileActivity.v0;
                if (nz8Var != null) {
                    nz8Var.setExpandProgress(1.0f);
                }
                o39 o39Var = profileActivity.w0;
                if (o39Var != null) {
                    o39Var.setExpandProgress(1.0f);
                }
                yx8 yx8Var = profileActivity.a0;
                if (yx8Var != null) {
                    yx8Var.setParentExpanded(1.0f);
                }
                profileActivity.B3(1.0f);
                b49 b49Var = profileActivity.c0;
                if (b49Var != null) {
                    b49Var.setParentExpanded(1.0f);
                }
                h5b h5bVar = profileActivity.T;
                if (h5bVar != null) {
                    h5bVar.setParentExpanded(1.0f);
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
            uv7 e = uv7.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(uv7.w4, objArr);
            profileActivity.i4(r8);
            if (profileActivity.T0 != null) {
                boolean B2 = profileActivity.B2();
                lva lvaVar2 = profileActivity.T0;
                if (B2) {
                    lvaVar2.u(21);
                } else {
                    lvaVar2.S(21);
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
            bz8 bz8Var2 = profileActivity.a;
            bz8Var2.layout(0, i8, bz8Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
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
                bz8 bz8Var3 = profileActivity.a;
                View H = bz8Var3.H(view);
                hh9 V = H != null ? bz8Var3.V(H) : null;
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
                                bz8 bz8Var4 = profileActivity.a;
                                bz8Var4.layout(0, i8, bz8Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                cg4.g(e2, true);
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
            post(new j09(this, (byte) 0));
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

    @Override // rr7
    public final void q(View view, View view2, int i, int i2) {
        this.U.b = i;
    }

    @Override // rr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        gg9 currentListView;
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
                    gg9 currentListView2 = profileActivity.O.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((qb6) currentListView.getLayoutManager()).K0()) != -1) {
                hh9 M = currentListView.M(K0);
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

    @Override // rr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

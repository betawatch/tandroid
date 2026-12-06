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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ey8 extends kua implements vp7 {
    public final n79 T;
    public final /* synthetic */ ProfileActivity U;
    public boolean V;
    public final Paint W;
    public boolean a0;
    public final ArrayList b0;
    public final ir7 c0;
    public final /* synthetic */ ProfileActivity d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey8(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.d0 = profileActivity;
        this.U = profileActivity;
        this.T = new n79((byte) 3);
        this.W = new Paint();
        this.b0 = new ArrayList();
        this.c0 = new ir7((byte) 9);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0060  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        a aVar;
        ProfileActivity profileActivity = this.d0;
        ex8 ex8Var = profileActivity.y0;
        Paint paint = profileActivity.r2;
        Paint paint2 = profileActivity.z0;
        byte b = profileActivity.J1;
        kz8 kz8Var = profileActivity.G5;
        float f = b == 0 ? 1.0f : profileActivity.T1;
        Paint paint3 = this.W;
        if (f <= 0.0f) {
            canvas2 = canvas;
        } else {
            float f2 = kz8Var.a != null ? profileActivity.I5 : 0.0f;
            if (f2 < 1.0f) {
                float l = Utilities.l((f - f2) / (1.0f - f2));
                if (l > 0.0f) {
                    paint3.setColor(svb.r1(l, svb.w0(svb.a7, profileActivity.A0)));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint3);
                    if (f2 > 0.0f) {
                        kz8Var.a(canvas2, f2);
                    }
                }
            }
            canvas2 = canvas;
            if (f2 > 0.0f) {
            }
        }
        int i = svb.a7;
        paint.setColor(svb.w0(i, profileActivity.A0));
        if (profileActivity.a.getVisibility() == 0) {
            paint3.setColor(svb.w0(i, profileActivity.A0));
            if (profileActivity.H1) {
                paint.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            if (profileActivity.H1) {
                paint3.setAlpha((int) (profileActivity.a.getAlpha() * 255.0f));
            }
            int childCount = profileActivity.a.getChildCount();
            ArrayList arrayList = this.b0;
            arrayList.clear();
            boolean z = false;
            boolean z2 = false;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = profileActivity.a.getChildAt(i2);
                profileActivity.a.getClass();
                if (RecyclerView.S(childAt) != -1) {
                    arrayList.add(profileActivity.a.getChildAt(i2));
                } else {
                    z2 = true;
                }
            }
            Collections.sort(arrayList, this.c0);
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
        if (ex8Var.getAlpha() > 0) {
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
                paint2.setAlpha((int) (((ex8Var.getAlpha() / 255.0f) * alpha) / 0.3f));
                float f3 = max;
                canvas2.drawCircle(f3, f3, 0.7f * f3, paint2);
                paint2.setAlpha(alpha);
            }
            profileActivity.x0.draw(canvas2);
            canvas2.restoreToCount(save);
        }
        ox8 ox8Var = profileActivity.U;
        if (ox8Var != null && ox8Var.getVisibility() == 0) {
            float alpha2 = profileActivity.U.getAlpha();
            ox8 ox8Var2 = profileActivity.U;
            if (alpha2 == 1.0f) {
                ox8Var2.draw(canvas2);
            } else if (ox8Var2.getAlpha() != 0.0f) {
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
        xw8 xw8Var = profileActivity.a;
        canvas2.translate(xw8Var != null ? xw8Var.getTranslationX() : 0.0f, 0.0f);
        int w0 = svb.w0(svb.d6, profileActivity.A0);
        int i4 = profileActivity.i7;
        xw8 xw8Var2 = profileActivity.a;
        ul.P(canvas2, this, w0, i4, xw8Var2 != null ? xw8Var2.getAlpha() : 0.0f);
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        jpa[] jpaVarArr;
        jpa jpaVar;
        ProfileActivity profileActivity = this.d0;
        float[] fArr = profileActivity.z6;
        mx8 mx8Var = profileActivity.Z4;
        if (mx8Var.n) {
            return mx8Var.h(motionEvent);
        }
        vw8 vw8Var = profileActivity.O;
        boolean z = false;
        if (vw8Var != null && (jpaVar = (jpaVarArr = vw8Var.n0)[0]) != null && jpaVar.h.getFastScroll() != null && jpaVarArr[0].h.getFastScroll().n) {
            vw8 vw8Var2 = profileActivity.O;
            if (vw8Var2.d) {
                return vw8Var2.K(motionEvent);
            }
        }
        vw8 vw8Var3 = profileActivity.O;
        if (vw8Var3 == null || !vw8Var3.B(motionEvent)) {
            h19 h19Var = profileActivity.w0;
            if (h19Var != null) {
                boolean z2 = h19Var.g0;
                profileActivity.k2(fArr);
                h19 h19Var2 = profileActivity.w0;
                float x = motionEvent.getX() - fArr[0];
                float y = motionEvent.getY() - fArr[1];
                h19Var2.getClass();
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                z = h19Var2.g0;
                            }
                        } else if (h19Var2.f0) {
                            VelocityTracker velocityTracker = h19Var2.n0;
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            if (h19Var2.g0) {
                                float f2 = (-(x - h19Var2.j0)) / h19Var2.a0;
                                h19Var2.U += f2;
                                long eventTime = motionEvent.getEventTime() - h19Var2.k0;
                                if (eventTime > 0) {
                                    float f3 = eventTime;
                                    h19Var2.l0 = ul.T1(h19Var2.l0, f2 / f3, Math.min(1.0f, f3 / 60.0f));
                                }
                                h19Var2.j0 = x;
                                h19Var2.k0 = motionEvent.getEventTime();
                                h19Var2.invalidate();
                            } else {
                                float f4 = x - h19Var2.h0;
                                float f5 = y - h19Var2.i0;
                                float scaledTouchSlop = ViewConfiguration.get(h19Var2.getContext()).getScaledTouchSlop();
                                if (Math.abs(f4) > scaledTouchSlop && Math.abs(f4) > Math.abs(f5) * 1.2f) {
                                    h19Var2.g0 = true;
                                    h19Var2.l0 = (wc6.e(131072) ? 2.4166098E-4f : 0.0f) + h19Var2.W;
                                    h19Var2.W = 0.0f;
                                    h19Var2.j0 = x;
                                    h19Var2.k0 = motionEvent.getEventTime();
                                    h19Var2.invalidate();
                                } else if (Math.abs(f5) > scaledTouchSlop) {
                                    h19Var2.f0 = false;
                                }
                            }
                            z = true;
                        }
                    }
                    boolean z3 = h19Var2.g0;
                    if (z3) {
                        if (h19Var2.n0 == null || motionEvent.getActionMasked() != 1) {
                            f = 0.0f;
                        } else {
                            h19Var2.n0.addMovement(motionEvent);
                            h19Var2.n0.computeCurrentVelocity(1);
                            f = (-h19Var2.n0.getXVelocity()) / h19Var2.a0;
                        }
                        h19Var2.W = Utilities.i(f, 0.015707964f, -0.015707964f) - (wc6.e(131072) ? 2.4166098E-4f : 0.0f);
                        h19Var2.V = AnimationUtils.currentAnimationTimeMillis();
                        h19Var2.invalidate();
                    }
                    h19Var2.g0 = false;
                    h19Var2.f0 = false;
                    VelocityTracker velocityTracker2 = h19Var2.n0;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        h19Var2.n0 = null;
                    }
                    z = z3;
                } else {
                    h19Var2.g0 = false;
                    boolean b = h19Var2.b(x, y);
                    h19Var2.f0 = b;
                    if (b) {
                        h19Var2.h0 = x;
                        h19Var2.i0 = y;
                        VelocityTracker velocityTracker3 = h19Var2.n0;
                        if (velocityTracker3 == null) {
                            h19Var2.n0 = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        h19Var2.n0.addMovement(motionEvent);
                        if (h19Var2.getParent() != null) {
                            h19Var2.getParent().requestDisallowInterceptTouchEvent(true);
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
        ProfileActivity profileActivity = this.d0;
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

    @Override // up7
    public final void k(int i, View view) {
        this.T.b = 0;
    }

    @Override // vp7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ProfileActivity profileActivity = this.U;
        byte b = 1;
        try {
            if (view == profileActivity.a && profileActivity.Q) {
                ce9 currentListView = profileActivity.O.getCurrentListView();
                if (profileActivity.O.getTop() == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
            ul.e3(new dy8(this, b));
        }
    }

    @Override // up7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.U.N4 != -1 && i == 2;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ProfileActivity profileActivity = this.d0;
        profileActivity.H0 = true;
        hm hmVar = profileActivity.G;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = profileActivity.H;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProfileActivity profileActivity = this.d0;
        profileActivity.H0 = false;
        hm hmVar = profileActivity.G;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = profileActivity.H;
        if (hmVar2 != null) {
            hmVar2.b();
        }
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        profileActivity.J6 = -1;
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
        ProfileActivity profileActivity = this.d0;
        HashMap hashMap = profileActivity.Z1;
        aVar = ((e) profileActivity).actionBar;
        int i8 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? ul.m : 0);
        xw8 xw8Var = profileActivity.a;
        if (xw8Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xw8Var.getLayoutParams();
            if (layoutParams.topMargin != i8) {
                layoutParams.topMargin = i8;
            }
        }
        ce9 ce9Var = profileActivity.b;
        if (ce9Var != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ce9Var.getLayoutParams();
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
                    ef9 a = profileActivity.d.a(null, d);
                    View view2 = a.a;
                    profileActivity.d.t(a, i11);
                    view2.measure(makeMeasureSpec, makeMeasureSpec2);
                    profileActivity.F0 = view2.getMeasuredHeight() + profileActivity.F0;
                }
            }
            pab pabVar = profileActivity.P;
            if (pabVar != null) {
                ((FrameLayout.LayoutParams) pabVar.getLayoutParams()).topMargin = profileActivity.n2() + ul.m;
            }
        }
        boolean z3 = profileActivity.r5;
        if (!z3 && ((z2 = profileActivity.n1) || (profileActivity.G1 && profileActivity.J1 == 2))) {
            this.V = true;
            if (z2) {
                hta htaVar = profileActivity.U0;
                if (htaVar != null) {
                    htaVar.setAlpha(0.0f);
                    profileActivity.U0.setEnabled(false);
                    profileActivity.U0.setVisibility(8);
                }
                profileActivity.f.setTextColor(-1);
                profileActivity.f.setPivotY(r4.getMeasuredHeight());
                profileActivity.f.setScaleX(1.38f);
                profileActivity.f.setScaleY(1.38f);
                a1a a1aVar = profileActivity.L;
                if (a1aVar != null) {
                    a1aVar.b(-1275068417);
                }
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    drawable.setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
                }
                h63 h63Var = profileActivity.J;
                if (h63Var != null) {
                    h63Var.a(1.0f);
                }
                h63 h63Var2 = profileActivity.K;
                if (h63Var2 != null) {
                    h63Var2.a(1.0f);
                }
                profileActivity.X3(1.0f);
                profileActivity.r.setTextColor(-1275068417);
                aVar3 = ((e) profileActivity).actionBar;
                aVar3.K(1090519039, false);
                aVar4 = ((e) profileActivity).actionBar;
                aVar4.L(-1, false);
                wy8 wy8Var = profileActivity.N;
                wy8Var.F = true;
                wy8Var.setVisibility(0);
                profileActivity.N.e(false, 1.0f);
                profileActivity.f0.setForegroundAlpha(1.0f);
                profileActivity.Y.setVisibility(4);
                profileActivity.o0.L();
                profileActivity.o0.setVisibility(0);
                hz8 hz8Var = profileActivity.Y6;
                if (hz8Var != null) {
                    hz8Var.a(603979775);
                }
                jx8 jx8Var = profileActivity.v0;
                if (jx8Var != null) {
                    jx8Var.setExpandProgress(1.0f);
                }
                h19 h19Var = profileActivity.w0;
                if (h19Var != null) {
                    h19Var.setExpandProgress(1.0f);
                }
                wv8 wv8Var = profileActivity.a0;
                if (wv8Var != null) {
                    wv8Var.setParentExpanded(1.0f);
                }
                profileActivity.A3(1.0f);
                u19 u19Var = profileActivity.c0;
                if (u19Var != null) {
                    u19Var.setParentExpanded(1.0f);
                }
                y2b y2bVar = profileActivity.T;
                if (y2bVar != null) {
                    y2bVar.setParentExpanded(1.0f);
                }
                r8 = 0;
                profileActivity.n1 = false;
                profileActivity.U3();
            } else {
                r8 = 0;
            }
            profileActivity.J1();
            profileActivity.p2 = true;
            profileActivity.q2 = true;
            yt7 e = yt7.e();
            Object[] objArr = new Object[1];
            objArr[r8] = Boolean.TRUE;
            e.k(yt7.w4, objArr);
            profileActivity.h4(r8);
            if (profileActivity.T0 != null) {
                boolean A2 = profileActivity.A2();
                hta htaVar2 = profileActivity.T0;
                if (A2) {
                    htaVar2.u(21);
                } else {
                    htaVar2.S(21);
                }
                if (profileActivity.r0 != null) {
                    profileActivity.T0.S(34);
                    profileActivity.T0.S(35);
                    profileActivity.T0.u(31);
                }
            }
            profileActivity.m2 = 1.0f;
            if (profileActivity.o2) {
                measuredWidth2 = profileActivity.n2() + i8;
                max2 = 0;
            } else {
                measuredWidth2 = profileActivity.a.getMeasuredWidth() + profileActivity.d2();
                max2 = Math.max(0, getMeasuredHeight() - ((profileActivity.n2() + profileActivity.F0) + i8));
            }
            if (profileActivity.E1 != 0) {
                max2 += ul.M(48.0f) + ul.n;
                profileActivity.a.setBottomGlowOffset(ul.M(48.0f) + ul.n);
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
            xw8 xw8Var2 = profileActivity.a;
            xw8Var2.layout(0, i8, xw8Var2.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
            this.V = false;
        } else if (z3 && !profileActivity.G1 && !profileActivity.X4) {
            this.V = true;
            if (profileActivity.J0 || !(profileActivity.o2 || ul.Q1())) {
                measuredWidth = profileActivity.a.getMeasuredWidth() + profileActivity.d2();
                max = Math.max(0, getMeasuredHeight() - ((profileActivity.n2() + profileActivity.F0) + i8));
            } else {
                measuredWidth = profileActivity.n2();
                max = 0;
            }
            if (profileActivity.E1 != 0) {
                max += ul.M(48.0f) + ul.n;
                profileActivity.a.setBottomGlowOffset(ul.M(48.0f) + ul.n);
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
                    i3 = RecyclerView.S(profileActivity.a.getChildAt(i12));
                    if (i3 != -1) {
                        view = profileActivity.a.getChildAt(i12);
                        break;
                    }
                    i12++;
                }
            }
            if (view == null && (view = profileActivity.a.getChildAt(0)) != null) {
                xw8 xw8Var3 = profileActivity.a;
                View G = xw8Var3.G(view);
                ef9 U = G != null ? xw8Var3.U(G) : null;
                i3 = U.b();
                if (i3 == -1 && (i3 = U.g) == -1) {
                    i3 = U.c;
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
                        profileActivity.c.g1(0, profileActivity.n2() - measuredWidth);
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
                                xw8 xw8Var4 = profileActivity.a;
                                xw8Var4.layout(0, i8, xw8Var4.getMeasuredWidth(), profileActivity.a.getMeasuredHeight() + i8);
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                        }
                        this.V = false;
                    } else {
                        if (i3 == 0 && !profileActivity.p2 && top > profileActivity.n2()) {
                            top = profileActivity.n2();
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
                this.V = false;
            }
            i5 = 1;
            i6 = 0;
            if (paddingTop == measuredWidth) {
            }
            profileActivity.a.setPadding(i6, measuredWidth, i6, max);
            i7 = 1;
            if (i7 != 0) {
            }
            this.V = false;
        }
        boolean z4 = size > View.MeasureSpec.getSize(i);
        if (z4 != this.a0) {
            post(new dy8(this, (byte) 0));
            this.a0 = z4;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ProfileActivity profileActivity = this.d0;
        yl0.d(profileActivity.j7, profileActivity.fragmentView);
        profileActivity.k7.d();
    }

    @Override // up7
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override // up7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        a aVar;
        int i4;
        ce9 currentListView;
        int K0;
        ProfileActivity profileActivity = this.U;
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
                    ce9 currentListView2 = profileActivity.O.getCurrentListView();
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
            if (top <= 0 && (currentListView = profileActivity.O.getCurrentListView()) != null && (K0 = ((l96) currentListView.getLayoutManager()).K0()) != -1) {
                ef9 L = currentListView.L(K0);
                int top2 = L != null ? L.a.getTop() : -1;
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
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // up7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

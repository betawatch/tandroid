// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uk3 extends rpa {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final kk2 t0;
    public final /* synthetic */ bl3 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(bl3 bl3Var, Context context) {
        super(context, null);
        this.u0 = bl3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new kk2(new tk3(this, (byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if (r13.a() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r13 = op7.H2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        r13 = op7.s3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (brb.I.o() == false) goto L17;
     */
    @Override // rpa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        int i;
        wqb wqbVar;
        wqb wqbVar2;
        int i2;
        wqb wqbVar3;
        if (Build.VERSION.SDK_INT >= 29 && rha.f()) {
            bl3 bl3Var = this.u0;
            if (bl3Var.r4 != null) {
                i = ((e) bl3Var).currentAccount;
                wqbVar = ((e) bl3Var).resourceProvider;
                if (swd.d(i, wqbVar)) {
                    wqbVar2 = ((e) bl3Var).resourceProvider;
                    if (wqbVar2 != null) {
                        wqbVar3 = ((e) bl3Var).resourceProvider;
                    }
                    canvas.save();
                    canvas.translate(0.0f, -f);
                    bl3Var.r4.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                    canvas.restore();
                    int alpha = paint.getAlpha();
                    paint.setAlpha(i2);
                    canvas.drawRect(rect, paint);
                    paint.setAlpha(alpha);
                    return;
                }
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // rpa
    public final void J(Canvas canvas, ArrayList arrayList) {
        hk3 hk3Var;
        u99 n;
        bl3 bl3Var = this.u0;
        if (bl3Var.s3 && (hk3Var = bl3Var.D0) != null && hk3Var.getVisibility() == 0) {
            hk3 hk3Var2 = bl3Var.D0;
            View[] viewArr = hk3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = xlc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < hm.L(100.0f) + hm.L(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + hk3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override // rpa
    public final void K() {
        o05 o05Var;
        super.K();
        o05Var = ((e) this.u0).glassEngine;
        o05Var.g();
    }

    @Override // rpa
    public final boolean N() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X() {
        AnimatorSet animatorSet;
        bl3 bl3Var = this.u0;
        if (!bl3Var.j3) {
            return false;
        }
        boolean z = bl3Var.m3;
        al3[] al3VarArr = bl3Var.f0;
        if (!z) {
            if (Math.abs(al3VarArr[1].getTranslationX()) < 1.0f) {
                bl3Var.f0[0].setTranslationX(r0.getMeasuredWidth() * (bl3Var.k3 ? -1 : 1));
                bl3Var.f0[1].setTranslationX(0.0f);
                bl3Var.j5(true);
                animatorSet = bl3Var.i3;
                if (animatorSet != null) {
                }
                bl3Var.j3 = false;
            }
            return bl3Var.j3;
        }
        if (Math.abs(al3VarArr[0].getTranslationX()) < 1.0f) {
            bl3Var.f0[0].setTranslationX(0.0f);
            bl3Var.f0[1].setTranslationX(r0[0].getMeasuredWidth() * (bl3Var.k3 ? 1 : -1));
            bl3Var.j5(true);
            animatorSet = bl3Var.i3;
            if (animatorSet != null) {
                animatorSet.cancel();
                bl3Var.i3 = null;
            }
            bl3Var.j3 = false;
        }
        return bl3Var.j3;
    }

    public final int Y() {
        a aVar;
        bl3 bl3Var = this.u0;
        aVar = ((e) bl3Var).actionBar;
        float height = aVar.getHeight();
        sj3 sj3Var = bl3Var.H3;
        float f = (sj3Var == null || !sj3Var.c()) ? 0.0f : bl3Var.H3.e;
        if (bl3Var.L) {
            height = te4.A(1.0f, bl3Var.w3, (1.0f - f) * (1.0f - bl3Var.z1) * hm.L(81.0f), height);
        }
        return (int) te4.A(1.0f, f, (1.0f - bl3Var.z1) * (1.0f - bl3Var.w3) * hm.L(48.0f), height + bl3Var.U);
    }

    public final int Z() {
        bl3 bl3Var = this.u0;
        float f = bl3Var.O;
        sj3 sj3Var = bl3Var.H3;
        return (int) te4.A(1.0f, bl3Var.z1, te4.z(1.0f, (sj3Var == null || !sj3Var.c()) ? 0.0f : bl3Var.H3.e, 1.0f - bl3Var.w3, f), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        a aVar;
        bl3 bl3Var = this.u0;
        ok3 ok3Var = bl3Var.A0;
        int i = ok3Var.l0.get(ok3Var.L + (z ? 1 : -1), -1);
        if (i < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        bl3Var.p3 = false;
        bl3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + bl3Var.l3);
        aVar = ((e) bl3Var).actionBar;
        aVar.setEnabled(false);
        bl3Var.A0.setEnabled(false);
        al3 al3Var = bl3Var.f0[1];
        al3Var.h = i;
        al3Var.setVisibility(0);
        bl3Var.k3 = z;
        bl3Var.j5(false);
        bl3Var.n5(true);
        al3[] al3VarArr = bl3Var.f0;
        if (z) {
            al3VarArr[1].setTranslationX(al3VarArr[0].getMeasuredWidth());
            return true;
        }
        al3VarArr[1].setTranslationX(-al3VarArr[0].getMeasuredWidth());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r1 == 1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0200  */
    @Override // rpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        o05 o05Var;
        boolean z;
        float f;
        boolean z2;
        Canvas canvas2;
        sj3 sj3Var;
        nk3 nk3Var;
        float f2;
        tb tbVar;
        float alpha;
        float f3;
        nk3 nk3Var2;
        float f4;
        a aVar;
        sj3 sj3Var2;
        bl3 bl3Var = this.u0;
        Paint paint = bl3Var.h1;
        o05Var = ((e) bl3Var).glassEngine;
        o05Var.g();
        if (bl3Var.R && (((sj3Var2 = bl3Var.H3) == null || !sj3Var2.c()) && bl3Var.w3 == 0.0f)) {
            bl3Var.R = false;
            int i = (bl3Var.y3() && bl3Var.f0[0].s == 0) ? 1 : 0;
            xk3 xk3Var = bl3Var.f0[0].a;
            boolean z3 = bl3Var.S;
            if (z3) {
                if (!bl3Var.d1) {
                    if (i == 0) {
                        bl3Var.S = false;
                        z3 = false;
                    }
                    if (z3) {
                        xa9 M = xk3Var.M(0, false);
                        if (M == null) {
                            bl3Var.S = false;
                        } else {
                            View view = M.a;
                            if (view.getBottom() <= xk3Var.getPaddingTop() - hm.L(81.0f)) {
                                bl3Var.S = false;
                            } else if (view.getTop() >= xk3Var.getPaddingTop()) {
                                bl3Var.S = false;
                            }
                        }
                        if (bl3Var.S) {
                        }
                    }
                }
                i = 0;
            }
            xa9 M2 = xk3Var.M(i, false);
            if (M2 != null) {
                float paddingTop = xk3Var.getPaddingTop() - M2.a.getTop();
                if (paddingTop >= 0.0f) {
                    float f5 = -paddingTop;
                    float f6 = -bl3Var.q3();
                    if (f5 < f6) {
                        f5 = f6;
                    } else if (f5 > 0.0f) {
                        f5 = 0.0f;
                    }
                    bl3Var.W4(f5);
                } else {
                    bl3Var.W4(0.0f);
                }
            } else {
                bl3Var.W4(-bl3Var.q3());
            }
        }
        int Y = Y();
        z = ((e) bl3Var).inPreviewMode;
        int Z = z ? hm.m : Z();
        int i2 = Z + Y;
        bl3Var.H3.setCurrentTop(i2);
        boolean z4 = bl3Var.u3;
        Rect rect = this.r0;
        Paint paint2 = this.m0;
        if (z4) {
            float f7 = bl3Var.z1;
            if (f7 == 1.0f) {
                paint2.setColor(bl3Var.getThemedColor(brb.d6));
            } else if (f7 == 0.0f && (nk3Var2 = bl3Var.Y) != null) {
                nk3Var2.setTranslationY(bl3Var.u3() + bl3Var.O);
            }
            rect.set(0, Z, getMeasuredWidth(), i2 - hm.L(bl3Var.z1 * 2.0f));
            float f8 = bl3Var.z1;
            if (f8 < 0.0f) {
                if (f8 == 1.0f) {
                    paint = paint2;
                }
                f4 = 2.0f;
                f = 1.0f;
                H(canvas, 0.0f, this.r0, paint, true);
            } else {
                f4 = 2.0f;
                f = 1.0f;
            }
            float f9 = bl3Var.z1;
            if (f9 > 0.0f && f9 < f) {
                paint2.setColor(bl3Var.getThemedColor(brb.d6));
                if (!bl3Var.s3 && bl3Var.t3) {
                    rect.set(0, Z, getMeasuredWidth(), i2 - hm.L(bl3Var.z1 * f4));
                    H(canvas, 0.0f, this.r0, paint2, true);
                }
                nk3 nk3Var3 = bl3Var.Y;
                if (nk3Var3 != null) {
                    aVar = ((e) bl3Var).actionBar;
                    int height = aVar.getHeight();
                    nk3Var3.setTranslationY(bl3Var.u3() + (i2 - (height + (bl3Var.A0 != null ? r3.getMeasuredHeight() : 0))));
                }
            }
        } else {
            f = 1.0f;
            z2 = ((e) bl3Var).inPreviewMode;
            if (!z2) {
                if (bl3Var.w3 > 0.0f) {
                    paint2.setColor(bl3Var.getThemedColor(brb.d6));
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - hm.L(bl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint2, true);
                } else {
                    rect.set(0, Math.max(0, Z), getMeasuredWidth(), i2 - hm.L(bl3Var.z1 * 2.0f));
                    canvas2 = canvas;
                    H(canvas2, 0.0f, this.r0, paint, true);
                }
                bl3Var.z3 = 0.0f;
                bl3Var.y3 = 0.0f;
                float min = 0.0f - Math.min((hm.L(48.0f) + hm.L(!bl3Var.L ? 81.0f : 0.0f)) + bl3Var.O, bl3Var.w3 * (hm.L(48.0f) + hm.L(!bl3Var.L ? 81.0f : 0.0f)));
                bl3Var.z3 = min;
                bl3Var.y3 = min;
                sj3Var = bl3Var.H3;
                if (sj3Var == null && sj3Var.c()) {
                    float f10 = bl3Var.H3.e;
                    float q3 = bl3Var.z3 - ((bl3Var.q3() + bl3Var.O) * f10);
                    bl3Var.z3 = q3;
                    bl3Var.y3 = q3;
                    float i3 = bl3Var.H0 ? f - Utilities.i(f10 / 0.5f, f, 0.0f) : f;
                    ok3 ok3Var = bl3Var.A0;
                    if (ok3Var != null && ok3Var.getVisibility() == 0) {
                        bl3Var.z3 -= (f - bl3Var.r.e) * bl3Var.A0.getMeasuredHeight();
                    }
                    nk3 nk3Var4 = bl3Var.Y;
                    if (nk3Var4 != null) {
                        nk3Var4.setTranslationY(bl3Var.u3() + hm.R1(bl3Var.O + bl3Var.z3, -hm.L(bl3Var.L ? 81.0f : 0.0f), f10));
                    }
                    if (bl3Var.E) {
                        float f11 = bl3Var.F ? 0.0f : bl3Var.O;
                        f3 = -hm.R1(-f11, f11, bl3Var.H3.e);
                    } else {
                        f3 = 0.0f;
                    }
                    bl3Var.f0[0].setTranslationY(f3 - (((bl3Var.L ? hm.L(81.0f) + 0.0f : 0.0f) + hm.L(48.0f)) * bl3Var.H3.e));
                    f2 = i3;
                } else {
                    nk3Var = bl3Var.Y;
                    if (nk3Var != null) {
                        nk3Var.setTranslationY(hm.R1(((bl3Var.O + bl3Var.z3) + bl3Var.U) - hm.L(4.0f), -hm.L((bl3Var.L ? 81 : 0) + 48), bl3Var.z1));
                    }
                    f2 = f;
                }
                bl3Var.o5();
                bl3Var.D5(f2);
                super.dispatchDraw(canvas);
                bl3Var.l3(canvas2, i2);
                tbVar = bl3Var.L0;
                if (tbVar != null && tbVar.getVisibility() == 0) {
                    alpha = bl3Var.L0.getAlpha();
                    tb tbVar2 = bl3Var.L0;
                    if (alpha != f) {
                        tbVar2.draw(canvas2);
                    } else if (tbVar2.getAlpha() != 0.0f) {
                        Canvas canvas3 = canvas2;
                        canvas3.saveLayerAlpha(bl3Var.L0.getLeft(), bl3Var.L0.getTop(), bl3Var.L0.getRight(), bl3Var.L0.getBottom(), (int) (bl3Var.L0.getAlpha() * 255.0f), 31);
                        canvas2 = canvas3;
                        canvas2.translate(bl3Var.L0.getLeft(), bl3Var.L0.getTop());
                        bl3Var.L0.draw(canvas2);
                        canvas2.restore();
                    }
                }
                if (!bl3Var.X && bl3Var.a3 == 0) {
                    hm.O(canvas2, this, bl3Var.getThemedColor(brb.d6), bl3Var.m4, f);
                }
                bl3Var.W = true;
            }
        }
        canvas2 = canvas;
        bl3Var.z3 = 0.0f;
        bl3Var.y3 = 0.0f;
        float min2 = 0.0f - Math.min((hm.L(48.0f) + hm.L(!bl3Var.L ? 81.0f : 0.0f)) + bl3Var.O, bl3Var.w3 * (hm.L(48.0f) + hm.L(!bl3Var.L ? 81.0f : 0.0f)));
        bl3Var.z3 = min2;
        bl3Var.y3 = min2;
        sj3Var = bl3Var.H3;
        if (sj3Var == null) {
        }
        nk3Var = bl3Var.Y;
        if (nk3Var != null) {
        }
        f2 = f;
        bl3Var.o5();
        bl3Var.D5(f2);
        super.dispatchDraw(canvas);
        bl3Var.l3(canvas2, i2);
        tbVar = bl3Var.L0;
        if (tbVar != null) {
            alpha = bl3Var.L0.getAlpha();
            tb tbVar22 = bl3Var.L0;
            if (alpha != f) {
            }
        }
        if (!bl3Var.X) {
            hm.O(canvas2, this, bl3Var.getThemedColor(brb.d6), bl3Var.m4, f);
        }
        bl3Var.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.t0.a(this, motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        bl3 bl3Var = this.u0;
        if (view == bl3Var.L0) {
            return true;
        }
        if (rpa.l0) {
            return super.drawChild(canvas, view, j);
        }
        al3[] al3VarArr = bl3Var.f0;
        if (view == al3VarArr[0] || ((al3VarArr.length > 1 && view == al3VarArr[1]) || view == bl3Var.L1 || view == bl3Var.A0)) {
            canvas.save();
            if (view != bl3Var.L1 && view != bl3Var.A0) {
                canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
            }
            float f = bl3Var.d4;
            if (f != 1.0f) {
                if (bl3Var.e4) {
                    canvas.translate((1.0f - bl3Var.d4) * hm.L(40.0f) * (-1), 0.0f);
                } else {
                    float B = ow6.B(1.0f, f, 0.05f, 1.0f);
                    canvas.translate((1.0f - bl3Var.d4) * (-hm.L(4.0f)), 0.0f);
                    canvas.scale(B, B, 0.0f, (-getY()) + bl3Var.O + Y());
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        aVar = ((e) bl3Var).actionBar;
        if (view != aVar || bl3Var.d4 == 1.0f) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (bl3Var.e4) {
            canvas.translate((1.0f - bl3Var.d4) * hm.L(40.0f) * (-1), 0.0f);
        } else {
            float B2 = ow6.B(1.0f, bl3Var.d4, 0.05f, 1.0f);
            canvas.translate((1.0f - bl3Var.d4) * (-hm.L(4.0f)), 0.0f);
            aVar2 = ((e) bl3Var).actionBar;
            canvas.scale(B2, B2, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + (aVar2.getOccupyStatusBar() ? hm.m : 0));
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        um umVar = this.u0.F3;
        if (umVar != null) {
            umVar.a();
        }
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um umVar = this.u0.F3;
        if (umVar != null) {
            umVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        ok3 ok3Var;
        int actionMasked = motionEvent.getActionMasked();
        bl3 bl3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) bl3Var).actionBar;
            if (aVar.z()) {
                bl3Var.a1 = true;
            }
        }
        return X() || ((ok3Var = bl3Var.A0) != null && ok3Var.Q) || onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0079  */
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bl3 bl3Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        pj3 pj3Var;
        pj3 pj3Var2;
        a aVar2;
        a aVar3;
        uk3 uk3Var = this;
        int childCount = uk3Var.getChildCount();
        int Q = uk3Var.Q();
        int i11 = 0;
        uk3Var.setBottomClip(0);
        int measuredWidth = uk3Var.getMeasuredWidth();
        int measuredHeight = uk3Var.getMeasuredHeight();
        int i12 = 0;
        while (true) {
            bl3Var = uk3Var.u0;
            if (i12 >= childCount) {
                break;
            }
            View childAt = uk3Var.getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & op7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = ((measuredWidth - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + uk3Var.getPaddingTop();
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = measuredHeight - measuredHeight2;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != bl3Var.Y || childAt == bl3Var.a0 || childAt == (pj3Var2 = bl3Var.F0)) {
                            aVar = ((e) bl3Var).actionBar;
                            i10 = aVar.getMeasuredHeight();
                            if (childAt != bl3Var.Y && childAt != bl3Var.F0 && childAt != bl3Var.a0) {
                                i10 += hm.L(48.0f);
                            }
                            if (bl3Var.L && childAt == bl3Var.Y) {
                                i10 = hm.L(81.0f) + i10;
                            }
                            pj3Var = bl3Var.F0;
                            if (childAt == pj3Var && pj3Var.getPremiumHint() != null) {
                                bl3Var.F0.getPremiumHint().layout(i7, b10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bl3Var.F0.getPremiumHint().getMeasuredHeight() + b10.A(54.0f, i10, measuredHeight2));
                            }
                            if (childAt == bl3Var.Y) {
                                i10 += hm.L(2.0f);
                            }
                        } else if (childAt == bl3Var.D0) {
                            i10 = -hm.L(bl3Var.a);
                        } else if (childAt instanceof la3) {
                            aVar3 = ((e) bl3Var).actionBar;
                            i10 = aVar3.getMeasuredHeight();
                        } else if (childAt instanceof al3) {
                            i10 = i11;
                        } else if (childAt == bl3Var.L1 || childAt == bl3Var.M1 || childAt == bl3Var.A0) {
                            aVar2 = ((e) bl3Var).actionBar;
                            i10 = hm.L(48.0f) + aVar2.getMeasuredHeight() + i10;
                        } else if (pj3Var2 != null && pj3Var2.getPremiumHint() == childAt) {
                        }
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = ((measuredHeight - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != bl3Var.Y) {
                    }
                    aVar = ((e) bl3Var).actionBar;
                    i10 = aVar.getMeasuredHeight();
                    if (childAt != bl3Var.Y) {
                        i10 += hm.L(48.0f);
                    }
                    if (bl3Var.L) {
                        i10 = hm.L(81.0f) + i10;
                    }
                    pj3Var = bl3Var.F0;
                    if (childAt == pj3Var) {
                        bl3Var.F0.getPremiumHint().layout(i7, b10.A(54.0f, i10, measuredHeight2), i7 + measuredWidth2, bl3Var.F0.getPremiumHint().getMeasuredHeight() + b10.A(54.0f, i10, measuredHeight2));
                    }
                    if (childAt == bl3Var.Y) {
                    }
                    childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                } else {
                    i5 = measuredWidth - measuredWidth2;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != bl3Var.Y) {
                }
                aVar = ((e) bl3Var).actionBar;
                i10 = aVar.getMeasuredHeight();
                if (childAt != bl3Var.Y) {
                }
                if (bl3Var.L) {
                }
                pj3Var = bl3Var.F0;
                if (childAt == pj3Var) {
                }
                if (childAt == bl3Var.Y) {
                }
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
            i12++;
            i11 = 0;
            uk3Var = this;
        }
        hk3 hk3Var = bl3Var.D0;
        if (hk3Var != null) {
            hk3Var.setKeyboardHeight(Q);
        }
        R();
        bl3Var.u5();
        bl3Var.o5();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        a aVar5;
        bl3 bl3Var = this.u0;
        byte b = bl3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = size2 > size;
        setMeasuredDimension(size, size2);
        r7 r7Var = bl3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) bl3Var).actionBar;
            layoutParams.topMargin = aVar5.getOccupyStatusBar() ? hm.m : 0;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) bl3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) bl3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof la3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int L = hm.L(10.0f);
                        int L2 = hm.L(2.0f) + size3;
                        aVar4 = ((e) bl3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(L, L2 - aVar4.getMeasuredHeight()), TLObject.FLAG_30));
                    } else if (childAt instanceof al3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                        int L3 = hm.L(2.0f) + size2;
                        if (bl3Var.H3.c()) {
                            if (bl3Var.x) {
                                L3 = hm.L(50.0f) + L3;
                            }
                            if (bl3Var.L) {
                                L3 = hm.L(81.0f) + L3;
                            }
                            L3 = hm.L(48.0f) + L3;
                        }
                        int i4 = L3 + bl3Var.Q;
                        if (bl3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        int i5 = bl3Var.f4 ? (int) (i4 * 0.05f) : 0;
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i5);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), i4 + i5), TLObject.FLAG_30));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        hk3 hk3Var = bl3Var.D0;
                        if (childAt == hk3Var) {
                            hk3Var.setTranslationY(bl3Var.J0);
                            bl3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hm.L(b) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30);
                            bl3Var.c3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = hm.Q;
                            aVar3 = ((e) bl3Var).actionBar;
                            rect.set(0, (hm.L(b) + aVar3.getMeasuredHeight()) - hm.L(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ij3 ij3Var = bl3Var.D1;
                            if (ij3Var == null || !ij3Var.W0(childAt)) {
                                if (childAt == bl3Var.H3) {
                                    int size4 = View.MeasureSpec.getSize(i2);
                                    int i6 = bl3Var.f4 ? (int) (size4 * 0.05f) : 0;
                                    bl3Var.H3.setTransitionPaddingBottom(i6);
                                    childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), size4 + i6), TLObject.FLAG_30));
                                } else {
                                    measureChildWithMargins(childAt, i, 0, i2, 0);
                                }
                            } else if (!hm.E) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                            } else if (hm.O1()) {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(320.0f), getPaddingTop() + (size2 - hm.m)), TLObject.FLAG_30));
                            } else {
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hm.m), TLObject.FLAG_30));
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new sk3(this, (byte) 1));
            this.s0 = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        if (r3 == 8) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qm5 qm5Var;
        ok3 ok3Var;
        qm5 qm5Var2;
        qm5 qm5Var3;
        qm5 qm5Var4;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        int i;
        int i2;
        db2 db2Var;
        bl3 bl3Var = this.u0;
        qm5Var = ((e) bl3Var).parentLayout;
        Object[] objArr = 0;
        if (qm5Var != null && (ok3Var = bl3Var.A0) != null && !ok3Var.n && !bl3Var.l2 && !bl3Var.H3.c()) {
            qm5Var2 = ((e) bl3Var).parentLayout;
            if (!((ActionBarLayout) qm5Var2).h()) {
                qm5Var3 = ((e) bl3Var).parentLayout;
                if (!((ActionBarLayout) qm5Var3).w()) {
                    qm5Var4 = ((e) bl3Var).parentLayout;
                    if (!((ActionBarLayout) qm5Var4).n && (motionEvent == null || bl3Var.o3 || (motionEvent.getY() > Y() + Z() && ((db2Var = bl3Var.A1) == null || db2Var.getVisibility() != 0 || motionEvent.getY() < bl3Var.A1.getY())))) {
                        if (bl3Var.T0 != 3) {
                            i = ((e) bl3Var).currentAccount;
                            if (rha.m(i) != 5) {
                                i2 = ((e) bl3Var).currentAccount;
                                if (rha.m(i2) == 2) {
                                    al3 al3Var = bl3Var.f0[0];
                                    if (al3Var != null) {
                                        int i3 = al3Var.d.h;
                                        if (i3 != 7) {
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEvent != null) {
                            VelocityTracker velocityTracker = this.q0;
                            if (velocityTracker == null) {
                                velocityTracker = VelocityTracker.obtain();
                                this.q0 = velocityTracker;
                            }
                            velocityTracker.addMovement(motionEvent);
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && X()) {
                            bl3Var.o3 = true;
                            this.n0 = motionEvent.getPointerId(0);
                            int x = (int) motionEvent.getX();
                            this.o0 = x;
                            boolean z2 = bl3Var.k3;
                            al3[] al3VarArr = bl3Var.f0;
                            float f3 = x;
                            if (z2) {
                                float translationX = bl3Var.f0[0].getTranslationX() + al3VarArr[0].getMeasuredWidth();
                                al3[] al3VarArr2 = bl3Var.f0;
                                if (f3 < translationX) {
                                    bl3Var.l3 = al3VarArr2[0].getTranslationX();
                                } else {
                                    al3 al3Var2 = al3VarArr2[0];
                                    al3 al3Var3 = al3VarArr2[1];
                                    al3VarArr2[0] = al3Var3;
                                    al3VarArr2[1] = al3Var2;
                                    bl3Var.k3 = false;
                                    bl3Var.l3 = al3Var3.getTranslationX();
                                    bl3Var.A0.j(1.0f, bl3Var.f0[0].h);
                                    bl3Var.A0.j(bl3Var.l3 / r10[0].getMeasuredWidth(), bl3Var.f0[1].h);
                                    bl3Var.n5(true);
                                    bl3Var.f0[0].d.getClass();
                                    bl3Var.f0[1].d.getClass();
                                }
                            } else {
                                float translationX2 = bl3Var.f0[1].getTranslationX() + al3VarArr[1].getMeasuredWidth();
                                al3[] al3VarArr3 = bl3Var.f0;
                                if (f3 < translationX2) {
                                    al3 al3Var4 = al3VarArr3[0];
                                    al3 al3Var5 = al3VarArr3[1];
                                    al3VarArr3[0] = al3Var5;
                                    al3VarArr3[1] = al3Var4;
                                    bl3Var.k3 = true;
                                    bl3Var.l3 = al3Var5.getTranslationX();
                                    bl3Var.A0.j(1.0f, bl3Var.f0[0].h);
                                    bl3Var.A0.j((-bl3Var.l3) / r10[0].getMeasuredWidth(), bl3Var.f0[1].h);
                                    bl3Var.n5(true);
                                    bl3Var.f0[0].d.getClass();
                                    bl3Var.f0[1].d.getClass();
                                } else {
                                    bl3Var.l3 = al3VarArr3[0].getTranslationX();
                                }
                            }
                            bl3Var.i3.removeAllListeners();
                            bl3Var.i3.cancel();
                            bl3Var.j3 = false;
                        } else if (motionEvent != null && motionEvent.getAction() == 0) {
                            bl3Var.l3 = 0.0f;
                        }
                        if (motionEvent != null && motionEvent.getAction() == 0 && !bl3Var.o3 && !bl3Var.p3 && bl3Var.A0.getVisibility() == 0) {
                            this.n0 = motionEvent.getPointerId(0);
                            bl3Var.p3 = true;
                            this.o0 = (int) motionEvent.getX();
                            this.p0 = (int) motionEvent.getY();
                            this.q0.clear();
                        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n0) {
                            int x2 = (int) ((motionEvent.getX() - this.o0) + bl3Var.l3);
                            int abs = Math.abs(((int) motionEvent.getY()) - this.p0);
                            if (bl3Var.o3 && (!bl3Var.k3 ? x2 < 0 : x2 > 0)) {
                                if (!a0(motionEvent, x2 < 0)) {
                                    bl3Var.p3 = true;
                                    bl3Var.o3 = false;
                                    bl3Var.f0[0].setTranslationX(0.0f);
                                    bl3Var.f0[1].setTranslationX(bl3Var.k3 ? r6[0].getMeasuredWidth() : -r6[0].getMeasuredWidth());
                                    bl3Var.A0.j(0.0f, bl3Var.f0[1].h);
                                }
                            }
                            if (bl3Var.p3 && !bl3Var.o3) {
                                float Z0 = hm.Z0(true, 0.3f);
                                int x3 = (int) (motionEvent.getX() - this.o0);
                                if (Math.abs(x3) >= Z0 && Math.abs(x3) > abs) {
                                    a0(motionEvent, x2 < 0);
                                }
                            } else if (bl3Var.o3) {
                                bl3Var.f0[0].setTranslationX(x2);
                                boolean z3 = bl3Var.k3;
                                al3[] al3VarArr4 = bl3Var.f0;
                                if (z3) {
                                    al3VarArr4[1].setTranslationX(al3VarArr4[0].getMeasuredWidth() + x2);
                                } else {
                                    al3VarArr4[1].setTranslationX(x2 - al3VarArr4[0].getMeasuredWidth());
                                }
                                float abs2 = Math.abs(x2) / bl3Var.f0[0].getMeasuredWidth();
                                al3 al3Var6 = bl3Var.f0[1];
                                if (al3Var6.F && abs2 > 0.3f) {
                                    dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                                    bl3Var.A0.n(bl3Var.f0[1].h);
                                    hm.d3(new sk3(this, objArr == true ? 1 : 0), 200L);
                                    return false;
                                }
                                bl3Var.A0.j(abs2, al3Var6.h);
                            }
                        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.n0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                            this.q0.computeCurrentVelocity(1000, bl3Var.n3);
                            if (motionEvent == null || motionEvent.getAction() == 3) {
                                f = 0.0f;
                                f2 = 0.0f;
                            } else {
                                f = this.q0.getXVelocity();
                                f2 = this.q0.getYVelocity();
                                if (!bl3Var.o3 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                                    a0(motionEvent, f < 0.0f);
                                }
                            }
                            if (bl3Var.o3) {
                                float x4 = bl3Var.f0[0].getX();
                                bl3Var.i3 = new AnimatorSet();
                                if (bl3Var.f0[1].F) {
                                    bl3Var.m3 = true;
                                    z = true;
                                } else if (bl3Var.l3 != 0.0f) {
                                    float abs3 = Math.abs(f);
                                    boolean z4 = bl3Var.k3;
                                    if (abs3 > 1500.0f) {
                                        z = !z4 ? f >= 0.0f : f <= 0.0f;
                                        bl3Var.m3 = z;
                                    } else {
                                        al3[] al3VarArr5 = bl3Var.f0;
                                        if (z4) {
                                            z = al3VarArr5[1].getX() > ((float) (bl3Var.f0[0].getMeasuredWidth() >> 1));
                                            bl3Var.m3 = z;
                                        } else {
                                            z = al3VarArr5[0].getX() < ((float) (bl3Var.f0[0].getMeasuredWidth() >> 1));
                                            bl3Var.m3 = z;
                                        }
                                    }
                                } else {
                                    z = Math.abs(x4) < ((float) bl3Var.f0[0].getMeasuredWidth()) / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2));
                                    bl3Var.m3 = z;
                                }
                                Property property = View.TRANSLATION_X;
                                if (z) {
                                    measuredWidth = Math.abs(x4);
                                    boolean z5 = bl3Var.k3;
                                    AnimatorSet animatorSet = bl3Var.i3;
                                    if (z5) {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bl3Var.f0[0], (Property<al3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bl3Var.f0[1], (Property<al3, Float>) property, r12.getMeasuredWidth()));
                                    } else {
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(bl3Var.f0[0], (Property<al3, Float>) property, 0.0f), ObjectAnimator.ofFloat(bl3Var.f0[1], (Property<al3, Float>) property, -r12.getMeasuredWidth()));
                                    }
                                } else {
                                    measuredWidth = bl3Var.f0[0].getMeasuredWidth() - Math.abs(x4);
                                    bl3Var.F5(bl3Var.f0[1].h, true);
                                    boolean z6 = bl3Var.k3;
                                    AnimatorSet animatorSet2 = bl3Var.i3;
                                    if (z6) {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bl3Var.f0[0], (Property<al3, Float>) property, -r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bl3Var.f0[1], (Property<al3, Float>) property, 0.0f));
                                    } else {
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(bl3Var.f0[0], (Property<al3, Float>) property, r9.getMeasuredWidth()), ObjectAnimator.ofFloat(bl3Var.f0[1], (Property<al3, Float>) property, 0.0f));
                                    }
                                }
                                bl3Var.i3.setInterpolator(bl3.G4);
                                int measuredWidth2 = getMeasuredWidth();
                                float f4 = measuredWidth2 / 2;
                                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth2)) * f4) + f4;
                                bl3Var.i3.setDuration(Math.max(op7.f2, Math.min(Math.abs(f) > 0.0f ? Math.round(Math.abs(I / r5) * 1000.0f) << 2 : (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f), 600)));
                                bl3Var.i3.addListener(new wh2(this, (byte) 11));
                                bl3Var.i3.start();
                                bl3Var.j3 = true;
                                bl3Var.o3 = false;
                            } else {
                                bl3Var.p3 = false;
                                aVar = ((e) bl3Var).actionBar;
                                aVar.setEnabled(true);
                                bl3Var.A0.setEnabled(true);
                            }
                            VelocityTracker velocityTracker2 = this.q0;
                            if (velocityTracker2 != null) {
                                velocityTracker2.recycle();
                                this.q0 = null;
                            }
                        }
                        return bl3Var.o3;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bl3 bl3Var = this.u0;
        if (bl3Var.p3 && !bl3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}

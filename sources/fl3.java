// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fl3 extends mn0 implements z8b {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public mo6 C3;
    public int D3;
    public final /* synthetic */ jl3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final il3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public ck3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl3(jl3 jl3Var, Context context, il3 il3Var) {
        super(context, null);
        this.E3 = jl3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = il3Var;
        this.l3 = pm.M(200.0f);
    }

    @Override // rb9
    public final boolean E1() {
        return true;
    }

    @Override // mn0
    public final int I1() {
        return pm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(ck3 ck3Var, float f, boolean z) {
        jl3 jl3Var;
        ViewGroup viewGroup = ck3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = ck3Var;
            return;
        }
        boolean z2 = false;
        hh3 hh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        hh3 hh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            jl3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof hh3) {
                hh3 hh3Var3 = (hh3) childAt;
                if (hh3Var3.getDialogId() == jl3Var.K3.getCurrentFragmetDialogId()) {
                    hh3Var = hh3Var3;
                }
                if (childAt.getTop() >= 0 && hh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = hh3Var3.getTop();
                    hh3Var2 = hh3Var3;
                }
            }
            i++;
        }
        if (hh3Var != null) {
            if (pm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        hh3Var = hh3Var2;
        this.v3 = ck3Var;
        if (hh3Var != null) {
            if (ck3Var != null) {
                ck3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((ul3) ck3Var.getAdapter()).G(hh3Var.getDialogId());
                int top = (int) ((hh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    il3 il3Var = this.q3;
                    if (il3Var.s == 0 && il3Var.w == 2 && jl3Var.F3()) {
                        z2 = true;
                    }
                    int M = pm.M(oia.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((l86) ck3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ul3) getAdapter()).G(hh3Var.getDialogId());
            int top2 = hh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) jl3Var.R;
            }
            if (G2 >= 0) {
                ((l86) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void L1(boolean z, hh3 hh3Var) {
        oia.m1 = !oia.m1;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putBoolean("archiveHidden", oia.m1);
        edit.apply();
        jl3 jl3Var = this.E3;
        UndoView D3 = jl3Var.D3();
        if (!oia.m1) {
            D3.l(0L, 7, null, null);
            M1();
            if (!z || hh3Var == null) {
                return;
            }
            hh3Var.Z();
            hh3Var.invalidate();
            return;
        }
        if (hh3Var != null) {
            jl3Var.j2 = true;
            jl3Var.g1 = true;
            int top = (hh3Var.getTop() - getPaddingTop()) + hh3Var.getMeasuredHeight();
            if (jl3Var.O && !jl3Var.I0.g()) {
                jl3Var.V = true;
                top += pm.M(81.0f);
            }
            C0(0, top, t43.g);
            if (z) {
                jl3Var.i1 = true;
            } else {
                M1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    @Override // rb9
    public final boolean M0(View view) {
        return !(view instanceof xi5) || view.isClickable();
    }

    public final void M1() {
        byte b = oia.m1 ? (byte) 2 : (byte) 0;
        il3 il3Var = this.q3;
        il3Var.w = b;
        qj3 qj3Var = il3Var.n;
        if (qj3Var != null) {
            qj3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(jl3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // z8b
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // mn0, rb9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        w08 w08Var;
        Paint paint2;
        LongSparseArray longSparseArray;
        float f2;
        boolean z;
        float f3;
        float f4;
        Paint paint3;
        View view;
        float f5;
        int i2;
        int i3;
        hh3 hh3Var;
        hh3 hh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        hh3 hh3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        wue wueVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, pm.Y1(this.s3, getMeasuredWidth(), pm.M(jq9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(ave.u0(ave.m9, wueVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, pm.M(jq9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = ave.h0.getAlpha();
            ave.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(pm.M(jq9.getRightPaddingSize()), 0.0f, pm.M(jq9.getRightPaddingSize()) - 1, getMeasuredHeight(), ave.h0);
            ave.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof hh3) && childAt.getBottom() > 0) {
                    this.w3.put(((hh3) childAt).getDialogId(), childAt);
                }
            }
        }
        jl3 jl3Var = this.E3;
        float f10 = jl3Var.I ? 0.0f : jl3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        hh3 hh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof hh3) {
                hh3Var = (hh3) childAt2;
                hh3Var.setRightFragmentOpenedProgress(this.s3);
                if (pm.S1()) {
                    hh3Var.setDialogSelected(hh3Var.getDialogId() == jl3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(hh3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(hh3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        hh3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - hh3Var.getTop()) * this.s3;
                        f8 = ((float) hh3Var.getTop()) + hh3Var.F0 < f7 ? (hh3Var.getTop() + hh3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = pm.Y1(this.s3, hh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + hh3Var.getTop() + hh3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && hh3Var.h0(0, true) && (U = RecyclerView.U(hh3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (hh3Var.getDialogId() != jl3Var.K3.getCurrentFragmetDialogId()) {
                            hh3Var2 = hh3Var;
                        } else {
                            hh3Var2 = hh3Var;
                            hh3Var = hh3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.n3) {
                    getAdapter().g(U);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (hh3Var.getDialogId() != jl3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                hh3Var = hh3Var4;
                hh3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (hh3Var2 != null) {
                    hh3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    hh3Var3 = hh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    hh3Var3 = hh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (hh3Var3 != null && hh3Var3 != hh3Var) {
                    hh3Var3.F0 = 0.0f;
                    hh3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            hh3Var4 = hh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (hh3Var4 != null) {
            ImageReceiver imageReceiver = hh3Var4.c2;
            canvas2.save();
            this.y3 = hh3Var4.getY() + hh3Var4.F0 + imageReceiver.P0;
            hh3Var4.F0 = 0.0f;
            hh3Var4.h = 0.0f;
            float f14 = this.z3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.z3 = f15;
                f2 = 1.0f;
                this.z3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = t43.f.getInterpolation(this.z3);
            if (interpolation != f2) {
                float f16 = this.A3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.y3) < getMeasuredHeight() * 0.4f) {
                        this.y3 = pm.V1(this.A3, this.y3, interpolation);
                    } else {
                        z = true;
                        if (this.B3 || !(z || this.A3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.s3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.y3 = -2.1474836E9f;
                        }
                        float f17 = (-pm.M(5.0f)) * f4;
                        RectF rectF = pm.P;
                        rectF.set((-pm.M(4.0f)) + f17, this.y3 - pm.M(1.0f), pm.M(4.0f) + f17, this.y3 + imageReceiver.R0 + pm.M(1.0f));
                        paint3 = this.x3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.x3 = paint3;
                        }
                        paint3.setColor(ave.u0(ave.xi, wueVar));
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), this.x3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.B3) {
            }
            f3 = 1.0f;
            interpolation = this.s3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-pm.M(5.0f)) * f4;
            RectF rectF2 = pm.P;
            rectF2.set((-pm.M(4.0f)) + f172, this.y3 - pm.M(1.0f), pm.M(4.0f) + f172, this.y3 + imageReceiver.R0 + pm.M(1.0f));
            paint3 = this.x3;
            if (paint3 == null) {
            }
            paint3.setColor(ave.u0(ave.xi, wueVar));
            canvas2.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), this.x3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.y3 = -2.1474836E9f;
        }
        if (this.w3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.w3.size(); i12++) {
                View view4 = (View) this.w3.valueAt(i12);
                this.v3.getClass();
                int V2 = RecyclerView.V(view4);
                if (V2 < i10 && view4.getTop() > f18) {
                    f18 = view4.getTop();
                }
                if (V2 > i9 && view4.getBottom() < f11) {
                    f11 = view4.getBottom();
                }
            }
            int i13 = 0;
            while (true) {
                int size = this.w3.size();
                longSparseArray = this.w3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof hh3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    hh3 hh3Var5 = (hh3) view5;
                    hh3Var5.m0 = false;
                    hh3Var5.v();
                    hh3Var5.m0 = true;
                    hh3Var5.setRightFragmentOpenedProgress(this.s3);
                    int save2 = canvas2.save();
                    if (V3 > i9) {
                        canvas2.translate(view5.getX(), (f13 + view5.getBottom()) - f11);
                    } else {
                        canvas2.translate(view5.getX(), (f13 + view5.getTop()) - f18);
                    }
                    view5.draw(canvas2);
                    canvas2.restoreToCount(save2);
                }
                i13++;
            }
            longSparseArray.clear();
        }
        this.n3 = false;
        if (this.v3 != null) {
            invalidate();
        }
        if (this.v3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(ave.u0(ave.X5, wueVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof hh3) && ((hh3) childAt3).n) || ((childAt3 instanceof tl3) && ((tl3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.u3;
                        rectF3.set(x, y, x2, y2);
                        canvas2.saveLayerAlpha(rectF3, (int) (childAt3.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2.save();
                    }
                    canvas2.translate(childAt3.getX(), childAt3.getY());
                    paint2 = paint;
                    canvas2.drawRect(0.0f, 0.0f, childAt3.getMeasuredWidth(), childAt3.getMeasuredHeight(), paint2);
                    childAt3.draw(canvas2);
                    canvas2.restore();
                } else {
                    paint2 = paint;
                }
                i14++;
                paint = paint2;
            }
            invalidate();
        }
        hh3 hh3Var6 = jl3Var.b1;
        if (hh3Var6 != null && (w08Var = jl3Var.a1) != null) {
            w08Var.a(canvas2, (jl3Var.b1.getMeasuredHeight() / 2) + hh3Var6.getTop());
        }
        mo6 mo6Var = this.C3;
        if (mo6Var == null) {
            i = ((e) jl3Var).currentAccount;
            mo6[] mo6VarArr = mo6.n;
            if (mo6VarArr[i] == null) {
                mo6VarArr[i] = new mo6(i, (byte) 2);
            }
            mo6Var = mo6VarArr[i];
            this.C3 = mo6Var;
        }
        mo6Var.f(this);
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // mn0, rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof hh3) && ((hh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return jl3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        il3 il3Var = this.q3;
        if (il3Var.n != null && jl3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            il3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        jl3 jl3Var = this.E3;
        if (jl3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) jl3Var).actionBar;
            jl3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // mn0, rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        il3[] il3VarArr;
        AnimatorSet animatorSet;
        il3 il3Var = this.q3;
        int K0 = il3Var.c.K0();
        jl3 jl3Var = this.E3;
        if (K0 != -1 && il3Var.e.H == 0 && il3Var.c.y < 0 && il3Var.a.getScrollState() != 1) {
            rc9 N = il3Var.a.N(K0);
            if (N == null) {
                N = il3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (il3Var.s == 0 && jl3Var.F3() && il3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                il3Var.c.g1(K0, (int) ((top - this.r3) + jl3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            il3Var.c.g1((il3Var.s == 0 && jl3Var.F3()) ? 1 : 0, (int) jl3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) jl3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? pm.m : 0);
        if (jl3Var.O && !jl3Var.S) {
            i3 += pm.M(81.0f);
        }
        if (!jl3Var.S) {
            i3 += pm.M(48.0f);
        }
        this.D3 = 0;
        float w3 = jl3Var.w3(false);
        ml3 ml3Var = jl3Var.O1;
        float f = ml3Var != null ? ml3Var.getMetadata().c.a : 0.0f;
        float M = pm.M(50.0f);
        yk3 yk3Var = jl3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (yk3Var != null ? yk3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        ml3 ml3Var2 = jl3Var.O1;
        if (ml3Var2 != null) {
            int c = (int) ml3Var2.c(pm.V1(pm.M(14.0f), pm.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - pm.M(Math.max(w3, f) * 5.0f);
        this.D3 -= pm.M(Math.max(w3, f) * 5.0f);
        int M22 = jl3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = jl3Var.O;
            zm4 zm4Var = il3Var.x;
            if (z) {
                zm4Var.setPaddingTop(M2 - pm.M(81.0f));
            } else {
                zm4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof tl3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && jl3Var.getMessagesController().W1) {
            if (il3Var.s == 0 && jl3Var.F3()) {
                this.p3 = true;
                ((l86) getLayoutManager()).g1(1, (int) jl3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (jl3Var.q2 || M2 == 0 || (il3VarArr = jl3Var.i0) == null || il3VarArr.length <= 1 || jl3Var.r3 || (animatorSet = jl3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rc9 rc9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            jl3 jl3Var = this.E3;
            if (!jl3Var.g1 && !jl3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                il3 il3Var = this.q3;
                if (action == 1 || action == 3) {
                    cy5 cy5Var = il3Var.e;
                    if (cy5Var.H != 0) {
                        hl3 hl3Var = il3Var.f;
                        if (hl3Var.f) {
                            hl3Var.g = true;
                            if (cy5Var.i(null, 4) != 0 && (rc9Var = il3Var.f.e) != null) {
                                View view = rc9Var.a;
                                if (view instanceof hh3) {
                                    hh3 hh3Var = (hh3) view;
                                    long dialogId = hh3Var.getDialogId();
                                    if (nth.C(dialogId)) {
                                        L1(false, hh3Var);
                                    } else {
                                        qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
                                        if (qubVar != null) {
                                            if (gd2.Y(jl3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                jl3Var.S4(arrayList, ws7.v1, true, false, null);
                                            } else {
                                                i = ((e) jl3Var).currentAccount;
                                                if (oia.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    jl3Var.S2 = (qubVar.unread_count > 0 || qubVar.unread_mark) ? 1 : 0;
                                                    jl3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) jl3Var).currentAccount;
                                                    if (oia.m(i2) != 3) {
                                                        i3 = ((e) jl3Var).currentAccount;
                                                        if (oia.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            jl3Var.T2 = !jl3Var.P3(qubVar) ? 1 : 0;
                                                            jl3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) jl3Var).currentAccount;
                                                            if (oia.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                jl3Var.S4(arrayList4, ws7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (jl3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) jl3Var).currentAccount;
                                                        jl3Var.U2 = !gg7.w1(i5).t2(dialogId, 0L, null) ? 1 : 0;
                                                        jl3Var.V2 = jl3Var.U2 > 0 ? 0 : 1;
                                                        jl3Var.S4(arrayList5, ws7.o1, true, false, null);
                                                    } else {
                                                        vu7.o(zhf.w0).W(dialogId, 3, 0L);
                                                        if (j41.a(jl3Var)) {
                                                            j41.z(jl3Var, 3, 0, null).j();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (il3Var.s == 0 && ((action == 1 || action == 3) && il3Var.w == 2 && jl3Var.F3() && ((l86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    hh3 u3 = jl3.u3(il3Var);
                    if (u3 != null) {
                        int M = (int) (pm.M(oia.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - jl3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            jl3Var.j2 = true;
                            C0(0, measuredHeight, t43.h);
                            i6 = 2;
                            il3Var.w = (byte) 2;
                        } else {
                            if (il3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    jl3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, t43.h);
                                }
                                if (!jl3Var.k3) {
                                    jl3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    qj3 qj3Var = il3Var.n;
                                    if (qj3Var != null) {
                                        qj3Var.a(true);
                                    }
                                }
                                u3.g0();
                                il3Var.w = (byte) 1;
                                if (pm.E1()) {
                                    pm.k2(rf6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ls1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) loa.x(getViewOffset(), pm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(t43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new qf2((Object) this, (byte) 14));
                            ofFloat.start();
                        }
                    }
                }
                return onTouchEvent;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // mn0, rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(vb9 vb9Var) {
        super.setAdapter(vb9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        jl3.L4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.G1 != -1 && (m = getLayoutManager().m(this.G1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.I1;
            rect.set(left, top, right, bottom);
            this.F1.setBounds(rect);
        }
        invalidate();
    }
}

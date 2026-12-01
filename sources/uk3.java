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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uk3 extends dm0 implements kbb {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ yk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final xk3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public oj3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public ngc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(yk3 yk3Var, Context context, xk3 xk3Var) {
        super(context, null);
        this.B3 = yk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = xk3Var;
        this.i3 = gl.M(200.0f);
    }

    @Override // ub9
    public final boolean C1() {
        return true;
    }

    @Override // dm0
    public final int F1() {
        return gl.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H1(oj3 oj3Var, float f, boolean z) {
        yk3 yk3Var;
        ViewGroup viewGroup = oj3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = oj3Var;
            return;
        }
        boolean z2 = false;
        tg3 tg3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        tg3 tg3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            yk3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof tg3) {
                tg3 tg3Var3 = (tg3) childAt;
                if (tg3Var3.getDialogId() == yk3Var.H3.getCurrentFragmetDialogId()) {
                    tg3Var = tg3Var3;
                }
                if (childAt.getTop() >= 0 && tg3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = tg3Var3.getTop();
                    tg3Var2 = tg3Var3;
                }
            }
            i++;
        }
        if (tg3Var != null) {
            if (gl.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        tg3Var = tg3Var2;
        this.s3 = oj3Var;
        if (tg3Var != null) {
            if (oj3Var != null) {
                oj3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((jl3) oj3Var.getAdapter()).G(tg3Var.getDialogId());
                int top = (int) ((tg3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    xk3 xk3Var = this.n3;
                    if (xk3Var.s == 0 && xk3Var.w == 2 && yk3Var.y3()) {
                        z2 = true;
                    }
                    int M = gl.M(wja.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((a86) oj3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((jl3) getAdapter()).G(tg3Var.getDialogId());
            int top2 = tg3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) yk3Var.O;
            }
            if (G2 >= 0) {
                ((a86) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void I1(boolean z, tg3 tg3Var) {
        wja.m1 = !wja.m1;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putBoolean("archiveHidden", wja.m1);
        edit.apply();
        yk3 yk3Var = this.B3;
        UndoView w3 = yk3Var.w3();
        if (!wja.m1) {
            w3.l(0L, 7, null, null);
            J1();
            if (!z || tg3Var == null) {
                return;
            }
            tg3Var.c0();
            tg3Var.invalidate();
            return;
        }
        if (tg3Var != null) {
            yk3Var.g2 = true;
            yk3Var.d1 = true;
            int top = (tg3Var.getTop() - getPaddingTop()) + tg3Var.getMeasuredHeight();
            if (yk3Var.L && !yk3Var.F0.g()) {
                yk3Var.S = true;
                top += gl.M(81.0f);
            }
            A0(0, top, q53.g);
            if (z) {
                yk3Var.f1 = true;
            } else {
                J1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    @Override // ub9
    public final boolean J0(View view) {
        return !(view instanceof li5) || view.isClickable();
    }

    public final void J1() {
        byte b = wja.m1 ? (byte) 2 : (byte) 0;
        xk3 xk3Var = this.n3;
        xk3Var.w = b;
        cj3 cj3Var = xk3Var.n;
        if (cj3Var != null) {
            cj3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(yk3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // kbb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // dm0, ub9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        az7 az7Var;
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
        tg3 tg3Var;
        tg3 tg3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        tg3 tg3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        atb atbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, gl.V1(this.p3, getMeasuredWidth(), gl.M(lr9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(etb.v0(etb.s9, atbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, gl.M(lr9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = etb.j0.getAlpha();
            etb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(gl.M(lr9.getRightPaddingSize()), 0.0f, gl.M(lr9.getRightPaddingSize()) - 1, getMeasuredHeight(), etb.j0);
            etb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof tg3) && childAt.getBottom() > 0) {
                    this.t3.put(((tg3) childAt).getDialogId(), childAt);
                }
            }
        }
        yk3 yk3Var = this.B3;
        float f10 = yk3Var.F ? 0.0f : yk3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        tg3 tg3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof tg3) {
                tg3Var = (tg3) childAt2;
                tg3Var.setRightFragmentOpenedProgress(this.p3);
                if (gl.P1()) {
                    tg3Var.setDialogSelected(tg3Var.getDialogId() == yk3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(tg3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(tg3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        tg3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - tg3Var.getTop()) * this.p3;
                        f8 = ((float) tg3Var.getTop()) + tg3Var.D0 < f7 ? (tg3Var.getTop() + tg3Var.D0) - f10 : f7;
                        view = childAt2;
                        float V1 = gl.V1(this.p3, tg3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + tg3Var.getTop() + tg3Var.D0;
                        if (V1 > f13) {
                            f13 = V1 - f10;
                        }
                        if (this.k3 && tg3Var.j0(0, true) && (S = RecyclerView.S(tg3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (tg3Var.getDialogId() != yk3Var.H3.getCurrentFragmetDialogId()) {
                            tg3Var2 = tg3Var;
                        } else {
                            tg3Var2 = tg3Var;
                            tg3Var = tg3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.k3) {
                    getAdapter().g(S);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (tg3Var.getDialogId() != yk3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                tg3Var = tg3Var4;
                tg3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (tg3Var2 != null) {
                    tg3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    tg3Var3 = tg3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    tg3Var3 = tg3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (tg3Var3 != null && tg3Var3 != tg3Var) {
                    tg3Var3.D0 = 0.0f;
                    tg3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            tg3Var4 = tg3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (tg3Var4 != null) {
            ImageReceiver imageReceiver = tg3Var4.Z1;
            canvas2.save();
            this.v3 = tg3Var4.getY() + tg3Var4.D0 + imageReceiver.M0;
            tg3Var4.D0 = 0.0f;
            tg3Var4.n = 0.0f;
            float f14 = this.w3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.w3 = f15;
                f2 = 1.0f;
                this.w3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = q53.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = gl.S1(this.x3, this.v3, interpolation);
                    } else {
                        z = true;
                        if (this.y3 || !(z || this.x3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.p3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.v3 = -2.1474836E9f;
                        }
                        float f17 = (-gl.M(5.0f)) * f4;
                        RectF rectF = gl.P;
                        rectF.set((-gl.M(4.0f)) + f17, this.v3 - gl.M(1.0f), gl.M(4.0f) + f17, this.v3 + imageReceiver.O0 + gl.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(etb.v0(etb.Fi, atbVar));
                        canvas2.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), this.u3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.y3) {
            }
            f3 = 1.0f;
            interpolation = this.p3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-gl.M(5.0f)) * f4;
            RectF rectF2 = gl.P;
            rectF2.set((-gl.M(4.0f)) + f172, this.v3 - gl.M(1.0f), gl.M(4.0f) + f172, this.v3 + imageReceiver.O0 + gl.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(etb.v0(etb.Fi, atbVar));
            canvas2.drawRoundRect(rectF2, gl.M(4.0f), gl.M(4.0f), this.u3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.v3 = -2.1474836E9f;
        }
        if (this.t3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.t3.size(); i12++) {
                View view4 = (View) this.t3.valueAt(i12);
                this.s3.getClass();
                int T2 = RecyclerView.T(view4);
                if (T2 < i10 && view4.getTop() > f18) {
                    f18 = view4.getTop();
                }
                if (T2 > i9 && view4.getBottom() < f11) {
                    f11 = view4.getBottom();
                }
            }
            int i13 = 0;
            while (true) {
                int size = this.t3.size();
                longSparseArray = this.t3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof tg3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    tg3 tg3Var5 = (tg3) view5;
                    tg3Var5.k0 = false;
                    tg3Var5.y();
                    tg3Var5.k0 = true;
                    tg3Var5.setRightFragmentOpenedProgress(this.p3);
                    int save2 = canvas2.save();
                    if (T3 > i9) {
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
        this.k3 = false;
        if (this.s3 != null) {
            invalidate();
        }
        if (this.s3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(etb.v0(etb.d6, atbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof tg3) && ((tg3) childAt3).r) || ((childAt3 instanceof il3) && ((il3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.r3;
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
        tg3 tg3Var6 = yk3Var.Y0;
        if (tg3Var6 != null && (az7Var = yk3Var.X0) != null) {
            az7Var.a(canvas2, (yk3Var.Y0.getMeasuredHeight() / 2) + tg3Var6.getTop());
        }
        ngc ngcVar = this.z3;
        if (ngcVar == null) {
            i = ((e) yk3Var).currentAccount;
            ngc[] ngcVarArr = ngc.f;
            if (ngcVarArr[i] == null) {
                ngcVarArr[i] = new ngc(i);
            }
            ngcVar = ngcVarArr[i];
            this.z3 = ngcVar;
        }
        ngcVar.a(this);
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof tg3) && ((tg3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return yk3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        xk3 xk3Var = this.n3;
        if (xk3Var.n != null && yk3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            xk3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        yk3 yk3Var = this.B3;
        if (yk3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) yk3Var).actionBar;
            yk3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        xk3[] xk3VarArr;
        AnimatorSet animatorSet;
        xk3 xk3Var = this.n3;
        int K0 = xk3Var.c.K0();
        yk3 yk3Var = this.B3;
        if (K0 != -1 && xk3Var.e.E == 0 && xk3Var.c.y < 0 && xk3Var.a.getScrollState() != 1) {
            zc9 L = xk3Var.a.L(K0);
            if (L == null) {
                L = xk3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (xk3Var.s == 0 && yk3Var.y3() && xk3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                xk3Var.c.g1(K0, (int) ((top - this.o3) + yk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            xk3Var.c.g1((xk3Var.s == 0 && yk3Var.y3()) ? 1 : 0, (int) yk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) yk3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? gl.m : 0);
        if (yk3Var.L && !yk3Var.P) {
            i3 += gl.M(81.0f);
        }
        if (!yk3Var.P) {
            i3 += gl.M(48.0f);
        }
        this.A3 = 0;
        float p3 = yk3Var.p3(false);
        bl3 bl3Var = yk3Var.L1;
        float f = bl3Var != null ? bl3Var.getMetadata().c.a : 0.0f;
        float M = gl.M(50.0f);
        mk3 mk3Var = yk3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (mk3Var != null ? mk3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        bl3 bl3Var2 = yk3Var.L1;
        if (bl3Var2 != null) {
            int c = (int) bl3Var2.c(gl.S1(gl.M(14.0f), gl.M(7.0f), p3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - gl.M(Math.max(p3, f) * 5.0f);
        this.A3 -= gl.M(Math.max(p3, f) * 5.0f);
        int F2 = yk3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = yk3Var.L;
            rm4 rm4Var = xk3Var.x;
            if (z) {
                rm4Var.setPaddingTop(M2 - gl.M(81.0f));
            } else {
                rm4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof il3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && yk3Var.getMessagesController().R1) {
            if (xk3Var.s == 0 && yk3Var.y3()) {
                this.m3 = true;
                ((a86) getLayoutManager()).g1(1, (int) yk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (yk3Var.n2 || M2 == 0 || (xk3VarArr = yk3Var.f0) == null || xk3VarArr.length <= 1 || yk3Var.o3 || (animatorSet = yk3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zc9 zc9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            yk3 yk3Var = this.B3;
            if (!yk3Var.d1 && !yk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                xk3 xk3Var = this.n3;
                if (action == 1 || action == 3) {
                    nx5 nx5Var = xk3Var.e;
                    if (nx5Var.E != 0) {
                        wk3 wk3Var = xk3Var.f;
                        if (wk3Var.f) {
                            wk3Var.g = true;
                            if (nx5Var.i(null, 4) != 0 && (zc9Var = xk3Var.f.e) != null) {
                                View view = zc9Var.a;
                                if (view instanceof tg3) {
                                    tg3 tg3Var = (tg3) view;
                                    long dialogId = tg3Var.getDialogId();
                                    if (bh3.C(dialogId)) {
                                        I1(false, tg3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (ae2.Y(yk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                yk3Var.K4(arrayList, or7.v1, true, false, null);
                                            } else {
                                                i = ((e) yk3Var).currentAccount;
                                                if (wja.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    yk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    yk3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) yk3Var).currentAccount;
                                                    if (wja.m(i2) != 3) {
                                                        i3 = ((e) yk3Var).currentAccount;
                                                        if (wja.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            yk3Var.Q2 = !yk3Var.H3(dialog) ? 1 : 0;
                                                            yk3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) yk3Var).currentAccount;
                                                            if (wja.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                yk3Var.K4(arrayList4, or7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (yk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) yk3Var).currentAccount;
                                                        yk3Var.R2 = !fg7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        yk3Var.S2 = yk3Var.R2 > 0 ? 0 : 1;
                                                        yk3Var.K4(arrayList5, or7.o1, true, false, null);
                                                    } else {
                                                        pt7.n(dgc.t0).T(dialogId, 3, 0L);
                                                        if (p31.a(yk3Var)) {
                                                            p31.z(yk3Var, 3, 0, null).j();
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
                if (xk3Var.s == 0 && ((action == 1 || action == 3) && xk3Var.w == 2 && yk3Var.y3() && ((a86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    tg3 n3 = yk3.n3(xk3Var);
                    if (n3 != null) {
                        int M = (int) (gl.M(wja.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - yk3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            yk3Var.g2 = true;
                            A0(0, measuredHeight, q53.h);
                            i6 = 2;
                            xk3Var.w = (byte) 2;
                        } else {
                            if (xk3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    yk3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, q53.h);
                                }
                                if (!yk3Var.h3) {
                                    yk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    cj3 cj3Var = xk3Var.n;
                                    if (cj3Var != null) {
                                        cj3Var.a(true);
                                    }
                                }
                                n3.i0();
                                xk3Var.w = (byte) 1;
                                if (gl.B1()) {
                                    gl.h2(ue6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ts1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, (long) nm9.x(getViewOffset(), gl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(q53.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new rh2(this, (byte) 12));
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

    @Override // dm0, ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(cc9 cc9Var) {
        super.setAdapter(cc9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        yk3.H4 = f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setTranslationY(f);
        }
        if (this.D1 != -1 && (m = getLayoutManager().m(this.D1)) != null) {
            int left = m.getLeft();
            int top = (int) (m.getTop() + f);
            int right = m.getRight();
            int bottom = (int) (m.getBottom() + f);
            Rect rect = this.F1;
            rect.set(left, top, right, bottom);
            this.C1.setBounds(rect);
        }
        invalidate();
    }
}

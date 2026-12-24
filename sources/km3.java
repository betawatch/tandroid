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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class km3 extends zm0 implements eib {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ om3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final nm3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public dl3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public joc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km3(om3 om3Var, Context context, nm3 nm3Var) {
        super(context, null);
        this.B3 = om3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = nm3Var;
        this.i3 = bm.M(200.0f);
    }

    @Override // bi9
    public final boolean E1() {
        return true;
    }

    @Override // zm0
    public final int H1() {
        return bm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(dl3 dl3Var, float f, boolean z) {
        om3 om3Var;
        ViewGroup viewGroup = dl3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = dl3Var;
            return;
        }
        boolean z2 = false;
        ii3 ii3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        ii3 ii3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            om3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ii3) {
                ii3 ii3Var3 = (ii3) childAt;
                if (ii3Var3.getDialogId() == om3Var.H3.getCurrentFragmetDialogId()) {
                    ii3Var = ii3Var3;
                }
                if (childAt.getTop() >= 0 && ii3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = ii3Var3.getTop();
                    ii3Var2 = ii3Var3;
                }
            }
            i++;
        }
        if (ii3Var != null) {
            if (bm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        ii3Var = ii3Var2;
        this.s3 = dl3Var;
        if (ii3Var != null) {
            if (dl3Var != null) {
                dl3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((ym3) dl3Var.getAdapter()).G(ii3Var.getDialogId());
                int top = (int) ((ii3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    nm3 nm3Var = this.n3;
                    if (nm3Var.s == 0 && nm3Var.w == 2 && om3Var.y3()) {
                        z2 = true;
                    }
                    int M = bm.M(hqa.m1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((cc6) dl3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ym3) getAdapter()).G(ii3Var.getDialogId());
            int top2 = ii3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) om3Var.O;
            }
            if (G2 >= 0) {
                ((cc6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void K1(boolean z, ii3 ii3Var) {
        hqa.n1 = !hqa.n1;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putBoolean("archiveHidden", hqa.n1);
        edit.apply();
        om3 om3Var = this.B3;
        UndoView w3 = om3Var.w3();
        if (!hqa.n1) {
            w3.l(0L, 7, null, null);
            L1();
            if (!z || ii3Var == null) {
                return;
            }
            ii3Var.a0();
            ii3Var.invalidate();
            return;
        }
        if (ii3Var != null) {
            om3Var.g2 = true;
            om3Var.d1 = true;
            int top = (ii3Var.getTop() - getPaddingTop()) + ii3Var.getMeasuredHeight();
            if (om3Var.L && !om3Var.F0.g()) {
                om3Var.S = true;
                top += bm.M(81.0f);
            }
            C0(0, top, a73.g);
            if (z) {
                om3Var.f1 = true;
            } else {
                L1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    public final void L1() {
        byte b = hqa.n1 ? (byte) 2 : (byte) 0;
        nm3 nm3Var = this.n3;
        nm3Var.w = b;
        rk3 rk3Var = nm3Var.n;
        if (rk3Var != null) {
            rk3Var.X = b != 0;
        }
    }

    @Override // bi9
    public final boolean M0(View view) {
        return !(view instanceof jm5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(om3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // eib
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // zm0, bi9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        w48 w48Var;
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
        ii3 ii3Var;
        ii3 ii3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        ii3 ii3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        k0c k0cVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, bm.Y1(this.p3, getMeasuredWidth(), bm.M(lx9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(p0c.u0(p0c.m9, k0cVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, bm.M(lx9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(bm.M(lx9.getRightPaddingSize()), 0.0f, bm.M(lx9.getRightPaddingSize()) - 1, getMeasuredHeight(), p0c.h0);
            p0c.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof ii3) && childAt.getBottom() > 0) {
                    this.t3.put(((ii3) childAt).getDialogId(), childAt);
                }
            }
        }
        om3 om3Var = this.B3;
        float f10 = om3Var.F ? 0.0f : om3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        ii3 ii3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof ii3) {
                ii3Var = (ii3) childAt2;
                ii3Var.setRightFragmentOpenedProgress(this.p3);
                if (bm.S1()) {
                    ii3Var.setDialogSelected(ii3Var.getDialogId() == om3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(ii3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(ii3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        ii3Var.C0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - ii3Var.getTop()) * this.p3;
                        f8 = ((float) ii3Var.getTop()) + ii3Var.C0 < f7 ? (ii3Var.getTop() + ii3Var.C0) - f10 : f7;
                        view = childAt2;
                        float Y1 = bm.Y1(this.p3, ii3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + ii3Var.getTop() + ii3Var.C0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.k3 && ii3Var.h0(0, true) && (U = RecyclerView.U(ii3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (ii3Var.getDialogId() != om3Var.H3.getCurrentFragmetDialogId()) {
                            ii3Var2 = ii3Var;
                        } else {
                            ii3Var2 = ii3Var;
                            ii3Var = ii3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.k3) {
                    getAdapter().g(U);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (ii3Var.getDialogId() != om3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                ii3Var = ii3Var4;
                ii3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (ii3Var2 != null) {
                    ii3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    ii3Var3 = ii3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    ii3Var3 = ii3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (ii3Var3 != null && ii3Var3 != ii3Var) {
                    ii3Var3.C0 = 0.0f;
                    ii3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            ii3Var4 = ii3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (ii3Var4 != null) {
            ImageReceiver imageReceiver = ii3Var4.Y1;
            canvas2.save();
            this.v3 = ii3Var4.getY() + ii3Var4.C0 + imageReceiver.M0;
            ii3Var4.C0 = 0.0f;
            ii3Var4.h = 0.0f;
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
            float interpolation = a73.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = bm.V1(this.x3, this.v3, interpolation);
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
                        float f17 = (-bm.M(5.0f)) * f4;
                        RectF rectF = bm.P;
                        rectF.set((-bm.M(4.0f)) + f17, this.v3 - bm.M(1.0f), bm.M(4.0f) + f17, this.v3 + imageReceiver.O0 + bm.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(p0c.u0(p0c.xi, k0cVar));
                        canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), this.u3);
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
            float f172 = (-bm.M(5.0f)) * f4;
            RectF rectF2 = bm.P;
            rectF2.set((-bm.M(4.0f)) + f172, this.v3 - bm.M(1.0f), bm.M(4.0f) + f172, this.v3 + imageReceiver.O0 + bm.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(p0c.u0(p0c.xi, k0cVar));
            canvas2.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), this.u3);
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
                int size = this.t3.size();
                longSparseArray = this.t3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof ii3) {
                    this.s3.getClass();
                    int V3 = RecyclerView.V(view5);
                    ii3 ii3Var5 = (ii3) view5;
                    ii3Var5.j0 = false;
                    ii3Var5.x();
                    ii3Var5.j0 = true;
                    ii3Var5.setRightFragmentOpenedProgress(this.p3);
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
        this.k3 = false;
        if (this.s3 != null) {
            invalidate();
        }
        if (this.s3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(p0c.u0(p0c.X5, k0cVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof ii3) && ((ii3) childAt3).n) || ((childAt3 instanceof xm3) && ((xm3) childAt3).a)) {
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
        ii3 ii3Var6 = om3Var.Y0;
        if (ii3Var6 != null && (w48Var = om3Var.X0) != null) {
            w48Var.a(canvas2, (om3Var.Y0.getMeasuredHeight() / 2) + ii3Var6.getTop());
        }
        joc jocVar = this.z3;
        if (jocVar == null) {
            i = ((e) om3Var).currentAccount;
            joc[] jocVarArr = joc.f;
            if (jocVarArr[i] == null) {
                jocVarArr[i] = new joc(i);
            }
            jocVar = jocVarArr[i];
            this.z3 = jocVar;
        }
        jocVar.a(this);
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // zm0, bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ii3) && ((ii3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return om3.I4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        nm3 nm3Var = this.n3;
        if (nm3Var.n != null && om3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            nm3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        om3 om3Var = this.B3;
        if (om3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) om3Var).actionBar;
            om3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // zm0, bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        nm3[] nm3VarArr;
        AnimatorSet animatorSet;
        nm3 nm3Var = this.n3;
        int K0 = nm3Var.c.K0();
        om3 om3Var = this.B3;
        if (K0 != -1 && nm3Var.e.E == 0 && nm3Var.c.y < 0 && nm3Var.a.getScrollState() != 1) {
            cj9 N = nm3Var.a.N(K0);
            if (N == null) {
                N = nm3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (nm3Var.s == 0 && om3Var.y3() && nm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                nm3Var.c.g1(K0, (int) ((top - this.o3) + om3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            nm3Var.c.g1((nm3Var.s == 0 && om3Var.y3()) ? 1 : 0, (int) om3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) om3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0);
        if (om3Var.L && !om3Var.P) {
            i3 += bm.M(81.0f);
        }
        if (!om3Var.P) {
            i3 += bm.M(48.0f);
        }
        this.A3 = 0;
        float p3 = om3Var.p3(false);
        rm3 rm3Var = om3Var.L1;
        float f = rm3Var != null ? rm3Var.getMetadata().c.a : 0.0f;
        float M = bm.M(50.0f);
        bm3 bm3Var = om3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (bm3Var != null ? bm3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        rm3 rm3Var2 = om3Var.L1;
        if (rm3Var2 != null) {
            int c = (int) rm3Var2.c(bm.V1(bm.M(14.0f), bm.M(7.0f), p3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - bm.M(Math.max(p3, f) * 5.0f);
        this.A3 -= bm.M(Math.max(p3, f) * 5.0f);
        int F2 = om3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = om3Var.L;
            po4 po4Var = nm3Var.x;
            if (z) {
                po4Var.setPaddingTop(M2 - bm.M(81.0f));
            } else {
                po4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof xm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && om3Var.getMessagesController().T1) {
            if (nm3Var.s == 0 && om3Var.y3()) {
                this.m3 = true;
                ((cc6) getLayoutManager()).g1(1, (int) om3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (om3Var.n2 || M2 == 0 || (nm3VarArr = om3Var.f0) == null || nm3VarArr.length <= 1 || om3Var.o3 || (animatorSet = om3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cj9 cj9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            om3 om3Var = this.B3;
            if (!om3Var.d1 && !om3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                nm3 nm3Var = this.n3;
                if (action == 1 || action == 3) {
                    m16 m16Var = nm3Var.e;
                    if (m16Var.E != 0) {
                        mm3 mm3Var = nm3Var.f;
                        if (mm3Var.f) {
                            mm3Var.g = true;
                            if (m16Var.i(null, 4) != 0 && (cj9Var = nm3Var.f.e) != null) {
                                View view = cj9Var.a;
                                if (view instanceof ii3) {
                                    ii3 ii3Var = (ii3) view;
                                    long dialogId = ii3Var.getDialogId();
                                    if (qi3.C(dialogId)) {
                                        K1(false, ii3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (bf2.Y(om3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                om3Var.L4(arrayList, xw7.v1, true, false, null);
                                            } else {
                                                i = ((e) om3Var).currentAccount;
                                                if (hqa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    om3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    om3Var.L4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) om3Var).currentAccount;
                                                    if (hqa.m(i2) != 3) {
                                                        i3 = ((e) om3Var).currentAccount;
                                                        if (hqa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            om3Var.Q2 = !om3Var.I3(dialog) ? 1 : 0;
                                                            om3Var.L4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) om3Var).currentAccount;
                                                            if (hqa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                om3Var.L4(arrayList4, xw7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (om3Var.getMessagesController().r2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) om3Var).currentAccount;
                                                        om3Var.R2 = !pk7.u1(i5).r2(dialogId, 0L, null) ? 1 : 0;
                                                        om3Var.S2 = om3Var.R2 > 0 ? 0 : 1;
                                                        om3Var.L4(arrayList5, xw7.o1, true, false, null);
                                                    } else {
                                                        vy7.n(znc.t0).T(dialogId, 3, 0L);
                                                        if (j41.a(om3Var)) {
                                                            j41.z(om3Var, 3, 0, null).j();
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
                if (nm3Var.s == 0 && ((action == 1 || action == 3) && nm3Var.w == 2 && om3Var.y3() && ((cc6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ii3 n3 = om3.n3(nm3Var);
                    if (n3 != null) {
                        int M = (int) (bm.M(hqa.m1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - om3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            om3Var.g2 = true;
                            C0(0, measuredHeight, a73.h);
                            i6 = 2;
                            nm3Var.w = (byte) 2;
                        } else {
                            if (nm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    om3Var.g2 = true;
                                    C0(0, n3.getTop() - paddingTop, a73.h);
                                }
                                if (!om3Var.h3) {
                                    om3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    rk3 rk3Var = nm3Var.n;
                                    if (rk3Var != null) {
                                        rk3Var.a(true);
                                    }
                                }
                                n3.g0();
                                nm3Var.w = (byte) 1;
                                if (bm.E1()) {
                                    bm.k2(wi6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new a02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, (long) nu9.x(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(a73.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new zi2(this, (byte) 12));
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

    @Override // zm0, bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(gi9 gi9Var) {
        super.setAdapter(gi9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        om3.I4 = f;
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

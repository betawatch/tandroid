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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tl3 extends vm0 implements beb {
    public static final /* synthetic */ int D3 = 0;
    public ejc A3;
    public int B3;
    public final /* synthetic */ xl3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final wl3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public nk3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl3(xl3 xl3Var, Context context, wl3 wl3Var) {
        super(context, null);
        this.C3 = xl3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = wl3Var;
        this.j3 = ul.M(200.0f);
    }

    @Override // ce9
    public final boolean D1() {
        return true;
    }

    @Override // vm0
    public final int G1() {
        return ul.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(nk3 nk3Var, float f, boolean z) {
        xl3 xl3Var;
        ViewGroup viewGroup = nk3Var == null ? this.t3 : this;
        if (viewGroup == null) {
            this.t3 = nk3Var;
            return;
        }
        boolean z2 = false;
        sh3 sh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        sh3 sh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            xl3Var = this.C3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof sh3) {
                sh3 sh3Var3 = (sh3) childAt;
                if (sh3Var3.getDialogId() == xl3Var.H3.getCurrentFragmetDialogId()) {
                    sh3Var = sh3Var3;
                }
                if (childAt.getTop() >= 0 && sh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = sh3Var3.getTop();
                    sh3Var2 = sh3Var3;
                }
            }
            i++;
        }
        if (sh3Var != null) {
            if (ul.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        sh3Var = sh3Var2;
        this.t3 = nk3Var;
        if (sh3Var != null) {
            if (nk3Var != null) {
                nk3Var.setPadding(getPaddingLeft(), this.h3, getPaddingLeft(), getPaddingBottom());
                int G = ((im3) nk3Var.getAdapter()).G(sh3Var.getDialogId());
                int top = (int) ((sh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    wl3 wl3Var = this.o3;
                    if (wl3Var.s == 0 && wl3Var.w == 2 && xl3Var.x3()) {
                        z2 = true;
                    }
                    int M = ul.M(fma.k1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((l96) nk3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((im3) getAdapter()).G(sh3Var.getDialogId());
            int top2 = sh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) xl3Var.O;
            }
            if (G2 >= 0) {
                ((l96) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void J1(boolean z, sh3 sh3Var) {
        fma.l1 = !fma.l1;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putBoolean("archiveHidden", fma.l1);
        edit.apply();
        xl3 xl3Var = this.C3;
        UndoView v3 = xl3Var.v3();
        if (!fma.l1) {
            v3.l(0L, 7, null, null);
            K1();
            if (!z || sh3Var == null) {
                return;
            }
            sh3Var.c0();
            sh3Var.invalidate();
            return;
        }
        if (sh3Var != null) {
            xl3Var.g2 = true;
            xl3Var.d1 = true;
            int top = (sh3Var.getTop() - getPaddingTop()) + sh3Var.getMeasuredHeight();
            if (xl3Var.L && !xl3Var.F0.g()) {
                xl3Var.S = true;
                top += ul.M(81.0f);
            }
            A0(0, top, n63.g);
            if (z) {
                xl3Var.f1 = true;
            } else {
                K1();
            }
        }
        v3.l(0L, 6, null, null);
    }

    @Override // ce9
    public final boolean K0(View view) {
        return !(view instanceof vj5) || view.isClickable();
    }

    public final void K1() {
        byte b = fma.l1 ? (byte) 2 : (byte) 0;
        wl3 wl3Var = this.o3;
        wl3Var.w = b;
        bk3 bk3Var = wl3Var.n;
        if (bk3Var != null) {
            bk3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(xl3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // beb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // vm0, ce9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        e18 e18Var;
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
        sh3 sh3Var;
        sh3 sh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        sh3 sh3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.q3;
        nvb nvbVar = this.o2;
        Paint paint4 = this.r3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, ul.W1(this.q3, getMeasuredWidth(), ul.M(rt9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(svb.w0(svb.s9, nvbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.q3));
            canvas2.drawRect(0.0f, 0.0f, ul.M(rt9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = svb.j0.getAlpha();
            svb.j0.setAlpha((int) (this.q3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(ul.M(rt9.getRightPaddingSize()), 0.0f, ul.M(rt9.getRightPaddingSize()) - 1, getMeasuredHeight(), svb.j0);
            svb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.t3 != null) {
            if (this.u3 == null) {
                this.u3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.t3.getChildCount(); i8++) {
                View childAt = this.t3.getChildAt(i8);
                if ((childAt instanceof sh3) && childAt.getBottom() > 0) {
                    this.u3.put(((sh3) childAt).getDialogId(), childAt);
                }
            }
        }
        xl3 xl3Var = this.C3;
        float f10 = xl3Var.F ? 0.0f : xl3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        sh3 sh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof sh3) {
                sh3Var = (sh3) childAt2;
                sh3Var.setRightFragmentOpenedProgress(this.q3);
                if (ul.Q1()) {
                    sh3Var.setDialogSelected(sh3Var.getDialogId() == xl3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.u3;
                if (longSparseArray2 == null || this.t3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(sh3Var.getDialogId());
                    f7 = f12;
                    this.u3.delete(sh3Var.getDialogId());
                    if (view3 != null) {
                        this.t3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        sh3Var.C0 = ((getPaddingTop() + (view3.getTop() - this.t3.getPaddingTop())) - sh3Var.getTop()) * this.q3;
                        f8 = ((float) sh3Var.getTop()) + sh3Var.C0 < f7 ? (sh3Var.getTop() + sh3Var.C0) - f10 : f7;
                        view = childAt2;
                        float W1 = ul.W1(this.q3, sh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + sh3Var.getTop() + sh3Var.C0;
                        if (W1 > f13) {
                            f13 = W1 - f10;
                        }
                        if (this.l3 && sh3Var.j0(0, true) && (S = RecyclerView.S(sh3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (sh3Var.getDialogId() != xl3Var.H3.getCurrentFragmetDialogId()) {
                            sh3Var2 = sh3Var;
                        } else {
                            sh3Var2 = sh3Var;
                            sh3Var = sh3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.l3) {
                    getAdapter().g(S);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (sh3Var.getDialogId() != xl3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                sh3Var = sh3Var4;
                sh3Var2 = null;
            }
            if (this.t3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (sh3Var2 != null) {
                    sh3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    sh3Var3 = sh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    sh3Var3 = sh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.q3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (sh3Var3 != null && sh3Var3 != sh3Var) {
                    sh3Var3.C0 = 0.0f;
                    sh3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            sh3Var4 = sh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (sh3Var4 != null) {
            ImageReceiver imageReceiver = sh3Var4.Y1;
            canvas2.save();
            this.w3 = sh3Var4.getY() + sh3Var4.C0 + imageReceiver.M0;
            sh3Var4.C0 = 0.0f;
            sh3Var4.h = 0.0f;
            float f14 = this.x3;
            if (f14 != 1.0f) {
                float f15 = f14 + 0.08f;
                this.x3 = f15;
                f2 = 1.0f;
                this.x3 = Utilities.i(f15, 1.0f, 0.0f);
                invalidate();
            } else {
                f2 = 1.0f;
            }
            float interpolation = n63.f.getInterpolation(this.x3);
            if (interpolation != f2) {
                float f16 = this.y3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.w3) < getMeasuredHeight() * 0.4f) {
                        this.w3 = ul.T1(this.y3, this.w3, interpolation);
                    } else {
                        z = true;
                        if (this.z3 || !(z || this.y3 == -2.1474836E9f)) {
                            f3 = 1.0f;
                            interpolation = this.q3;
                        } else {
                            f3 = 1.0f;
                        }
                        f4 = f3 - interpolation;
                        if (f4 == f3) {
                            this.w3 = -2.1474836E9f;
                        }
                        float f17 = (-ul.M(5.0f)) * f4;
                        RectF rectF = ul.P;
                        rectF.set((-ul.M(4.0f)) + f17, this.w3 - ul.M(1.0f), ul.M(4.0f) + f17, this.w3 + imageReceiver.O0 + ul.M(1.0f));
                        paint3 = this.v3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.v3 = paint3;
                        }
                        paint3.setColor(svb.w0(svb.Di, nvbVar));
                        canvas2.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), this.v3);
                        canvas2.restore();
                        f = -2.1474836E9f;
                    }
                }
            }
            z = false;
            if (this.z3) {
            }
            f3 = 1.0f;
            interpolation = this.q3;
            f4 = f3 - interpolation;
            if (f4 == f3) {
            }
            float f172 = (-ul.M(5.0f)) * f4;
            RectF rectF2 = ul.P;
            rectF2.set((-ul.M(4.0f)) + f172, this.w3 - ul.M(1.0f), ul.M(4.0f) + f172, this.w3 + imageReceiver.O0 + ul.M(1.0f));
            paint3 = this.v3;
            if (paint3 == null) {
            }
            paint3.setColor(svb.w0(svb.Di, nvbVar));
            canvas2.drawRoundRect(rectF2, ul.M(4.0f), ul.M(4.0f), this.v3);
            canvas2.restore();
            f = -2.1474836E9f;
        } else {
            f = -2.1474836E9f;
            this.w3 = -2.1474836E9f;
        }
        if (this.u3 != null) {
            float f18 = f;
            for (int i12 = 0; i12 < this.u3.size(); i12++) {
                View view4 = (View) this.u3.valueAt(i12);
                this.t3.getClass();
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
                int size = this.u3.size();
                longSparseArray = this.u3;
                if (i13 >= size) {
                    break;
                }
                View view5 = (View) longSparseArray.valueAt(i13);
                if (view5 instanceof sh3) {
                    this.t3.getClass();
                    int T3 = RecyclerView.T(view5);
                    sh3 sh3Var5 = (sh3) view5;
                    sh3Var5.j0 = false;
                    sh3Var5.z();
                    sh3Var5.j0 = true;
                    sh3Var5.setRightFragmentOpenedProgress(this.q3);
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
        this.l3 = false;
        if (this.t3 != null) {
            invalidate();
        }
        if (this.t3 == null) {
            super.dispatchDraw(canvas);
        }
        if (getItemAnimator() != null && getItemAnimator().k()) {
            paint.setColor(svb.w0(svb.d6, nvbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof sh3) && ((sh3) childAt3).n) || ((childAt3 instanceof hm3) && ((hm3) childAt3).a)) {
                    if (childAt3.getAlpha() != 1.0f) {
                        float x = childAt3.getX();
                        float y = childAt3.getY();
                        float x2 = childAt3.getX() + childAt3.getMeasuredWidth();
                        float y2 = childAt3.getY() + childAt3.getMeasuredHeight();
                        RectF rectF3 = this.s3;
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
        sh3 sh3Var6 = xl3Var.Y0;
        if (sh3Var6 != null && (e18Var = xl3Var.X0) != null) {
            e18Var.a(canvas2, (xl3Var.Y0.getMeasuredHeight() / 2) + sh3Var6.getTop());
        }
        ejc ejcVar = this.A3;
        if (ejcVar == null) {
            i = ((e) xl3Var).currentAccount;
            ejc[] ejcVarArr = ejc.f;
            if (ejcVarArr[i] == null) {
                ejcVarArr[i] = new ejc(i);
            }
            ejcVar = ejcVarArr[i];
            this.A3 = ejcVar;
        }
        ejcVar.a(this);
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.C3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // vm0, ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof sh3) && ((sh3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return xl3.I4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        wl3 wl3Var = this.o3;
        if (wl3Var.n != null && xl3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            wl3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        xl3 xl3Var = this.C3;
        if (xl3Var.d1 || this.o3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) xl3Var).actionBar;
            xl3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override // vm0, ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        wl3[] wl3VarArr;
        AnimatorSet animatorSet;
        wl3 wl3Var = this.o3;
        int K0 = wl3Var.c.K0();
        xl3 xl3Var = this.C3;
        if (K0 != -1 && wl3Var.e.E == 0 && wl3Var.c.y < 0 && wl3Var.a.getScrollState() != 1) {
            ef9 L = wl3Var.a.L(K0);
            if (L == null) {
                L = wl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (wl3Var.s == 0 && xl3Var.x3() && wl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                wl3Var.c.g1(K0, (int) ((top - this.p3) + xl3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            wl3Var.c.g1((wl3Var.s == 0 && xl3Var.x3()) ? 1 : 0, (int) xl3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) xl3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? ul.m : 0);
        if (xl3Var.L && !xl3Var.P) {
            i3 += ul.M(81.0f);
        }
        if (!xl3Var.P) {
            i3 += ul.M(48.0f);
        }
        this.B3 = 0;
        float o3 = xl3Var.o3(false);
        am3 am3Var = xl3Var.L1;
        float f = am3Var != null ? am3Var.getMetadata().c.a : 0.0f;
        float M = ul.M(50.0f);
        ll3 ll3Var = xl3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (ll3Var != null ? ll3Var.getUnreadOnlyBannerHeight() : 0.0f)) * o3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.B3 += unreadOnlyBannerHeight;
        am3 am3Var2 = xl3Var.L1;
        if (am3Var2 != null) {
            int c = (int) am3Var2.c(ul.T1(ul.M(14.0f), ul.M(7.0f), o3));
            i4 += c;
            this.B3 += c;
        }
        int M2 = i4 - ul.M(Math.max(o3, f) * 5.0f);
        this.B3 -= ul.M(Math.max(o3, f) * 5.0f);
        int E2 = xl3Var.E2();
        if (M2 != this.h3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = xl3Var.L;
            wn4 wn4Var = wl3Var.x;
            if (z) {
                wn4Var.setPaddingTop(M2 - ul.M(81.0f));
            } else {
                wn4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof hm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && xl3Var.getMessagesController().T1) {
            if (wl3Var.s == 0 && xl3Var.x3()) {
                this.n3 = true;
                ((l96) getLayoutManager()).g1(1, (int) xl3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (xl3Var.n2 || M2 == 0 || (wl3VarArr = xl3Var.f0) == null || wl3VarArr.length <= 1 || xl3Var.o3 || (animatorSet = xl3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ef9 ef9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            xl3 xl3Var = this.C3;
            if (!xl3Var.d1 && !xl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                wl3 wl3Var = this.o3;
                if (action == 1 || action == 3) {
                    yy5 yy5Var = wl3Var.e;
                    if (yy5Var.E != 0) {
                        vl3 vl3Var = wl3Var.f;
                        if (vl3Var.f) {
                            vl3Var.g = true;
                            if (yy5Var.i(null, 4) != 0 && (ef9Var = wl3Var.f.e) != null) {
                                View view = ef9Var.a;
                                if (view instanceof sh3) {
                                    sh3 sh3Var = (sh3) view;
                                    long dialogId = sh3Var.getDialogId();
                                    if (ai3.C(dialogId)) {
                                        J1(false, sh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (se2.Y(xl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                xl3Var.K4(arrayList, yt7.v1, true, false, null);
                                            } else {
                                                i = ((e) xl3Var).currentAccount;
                                                if (fma.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    xl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    xl3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) xl3Var).currentAccount;
                                                    if (fma.m(i2) != 3) {
                                                        i3 = ((e) xl3Var).currentAccount;
                                                        if (fma.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            xl3Var.Q2 = !xl3Var.H3(dialog) ? 1 : 0;
                                                            xl3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) xl3Var).currentAccount;
                                                            if (fma.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                xl3Var.K4(arrayList4, yt7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (xl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) xl3Var).currentAccount;
                                                        xl3Var.R2 = !qh7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        xl3Var.S2 = xl3Var.R2 > 0 ? 0 : 1;
                                                        xl3Var.K4(arrayList5, yt7.o1, true, false, null);
                                                    } else {
                                                        xv7.n(uic.t0).T(dialogId, 3, 0L);
                                                        if (h41.a(xl3Var)) {
                                                            h41.z(xl3Var, 3, 0, null).j();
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
                if (wl3Var.s == 0 && ((action == 1 || action == 3) && wl3Var.w == 2 && xl3Var.x3() && ((l96) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    sh3 m3 = xl3.m3(wl3Var);
                    if (m3 != null) {
                        int M = (int) (ul.M(fma.k1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - xl3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            xl3Var.g2 = true;
                            A0(0, measuredHeight, n63.h);
                            i6 = 2;
                            wl3Var.w = (byte) 2;
                        } else {
                            if (wl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    xl3Var.g2 = true;
                                    A0(0, m3.getTop() - paddingTop, n63.h);
                                }
                                if (!xl3Var.h3) {
                                    xl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    bk3 bk3Var = wl3Var.n;
                                    if (bk3Var != null) {
                                        bk3Var.a(true);
                                    }
                                }
                                m3.i0();
                                wl3Var.w = (byte) 1;
                                if (ul.C1()) {
                                    ul.i2(fg6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new lt1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, (long) to9.x(getViewOffset(), ul.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(n63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ji2(this, (byte) 12));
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

    @Override // vm0, ce9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(ie9 ie9Var) {
        super.setAdapter(ie9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        xl3.I4 = f;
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

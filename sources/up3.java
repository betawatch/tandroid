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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class up3 extends oo0 implements tob {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public kee C3;
    public int D3;
    public final /* synthetic */ yp3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final xp3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public oo3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up3(yp3 yp3Var, Context context, xp3 xp3Var) {
        super(context, null);
        this.E3 = yp3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = xp3Var;
        this.l3 = an.M(200.0f);
    }

    @Override // pn9
    public final boolean E1() {
        return true;
    }

    @Override // oo0
    public final int I1() {
        return an.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K1(oo3 oo3Var, float f, boolean z) {
        yp3 yp3Var;
        ViewGroup viewGroup = oo3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = oo3Var;
            return;
        }
        boolean z2 = false;
        ul3 ul3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        ul3 ul3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            yp3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ul3) {
                ul3 ul3Var3 = (ul3) childAt;
                if (ul3Var3.getDialogId() == yp3Var.K3.getCurrentFragmetDialogId()) {
                    ul3Var = ul3Var3;
                }
                if (childAt.getTop() >= 0 && ul3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = ul3Var3.getTop();
                    ul3Var2 = ul3Var3;
                }
            }
            i++;
        }
        if (ul3Var != null) {
            if (an.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        ul3Var = ul3Var2;
        this.v3 = oo3Var;
        if (ul3Var != null) {
            if (oo3Var != null) {
                oo3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((jq3) oo3Var.getAdapter()).G(ul3Var.getDialogId());
                int top = (int) ((ul3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    xp3 xp3Var = this.q3;
                    if (xp3Var.s == 0 && xp3Var.w == 2 && yp3Var.F3()) {
                        z2 = true;
                    }
                    int M = an.M(pwa.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((vh6) oo3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((jq3) getAdapter()).G(ul3Var.getDialogId());
            int top2 = ul3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) yp3Var.R;
            }
            if (G2 >= 0) {
                ((vh6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void L1(boolean z, ul3 ul3Var) {
        pwa.m1 = !pwa.m1;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putBoolean("archiveHidden", pwa.m1);
        edit.apply();
        yp3 yp3Var = this.E3;
        UndoView D3 = yp3Var.D3();
        if (!pwa.m1) {
            D3.l(0L, 7, null, null);
            M1();
            if (!z || ul3Var == null) {
                return;
            }
            ul3Var.Z();
            ul3Var.invalidate();
            return;
        }
        if (ul3Var != null) {
            yp3Var.j2 = true;
            yp3Var.g1 = true;
            int top = (ul3Var.getTop() - getPaddingTop()) + ul3Var.getMeasuredHeight();
            if (yp3Var.O && !yp3Var.I0.g()) {
                yp3Var.V = true;
                top += an.M(81.0f);
            }
            C0(0, top, c93.g);
            if (z) {
                yp3Var.i1 = true;
            } else {
                M1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    @Override // pn9
    public final boolean M0(View view) {
        return !(view instanceof mr5) || view.isClickable();
    }

    public final void M1() {
        byte b = pwa.m1 ? (byte) 2 : (byte) 0;
        xp3 xp3Var = this.q3;
        xp3Var.w = b;
        co3 co3Var = xp3Var.n;
        if (co3Var != null) {
            co3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(yp3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // tob
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // oo0, pn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        ga8 ga8Var;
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
        ul3 ul3Var;
        ul3 ul3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        ul3 ul3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        bqd bqdVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, an.Y1(this.s3, getMeasuredWidth(), an.M(x2a.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(fqd.u0(fqd.m9, bqdVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, an.M(x2a.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = fqd.h0.getAlpha();
            fqd.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(an.M(x2a.getRightPaddingSize()), 0.0f, an.M(x2a.getRightPaddingSize()) - 1, getMeasuredHeight(), fqd.h0);
            fqd.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof ul3) && childAt.getBottom() > 0) {
                    this.w3.put(((ul3) childAt).getDialogId(), childAt);
                }
            }
        }
        yp3 yp3Var = this.E3;
        float f10 = yp3Var.I ? 0.0f : yp3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        ul3 ul3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof ul3) {
                ul3Var = (ul3) childAt2;
                ul3Var.setRightFragmentOpenedProgress(this.s3);
                if (an.S1()) {
                    ul3Var.setDialogSelected(ul3Var.getDialogId() == yp3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(ul3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(ul3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        ul3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - ul3Var.getTop()) * this.s3;
                        f8 = ((float) ul3Var.getTop()) + ul3Var.F0 < f7 ? (ul3Var.getTop() + ul3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = an.Y1(this.s3, ul3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + ul3Var.getTop() + ul3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && ul3Var.i0(0, true) && (U = RecyclerView.U(ul3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (ul3Var.getDialogId() != yp3Var.K3.getCurrentFragmetDialogId()) {
                            ul3Var2 = ul3Var;
                        } else {
                            ul3Var2 = ul3Var;
                            ul3Var = ul3Var4;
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
                if (ul3Var.getDialogId() != yp3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                ul3Var = ul3Var4;
                ul3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (ul3Var2 != null) {
                    ul3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    ul3Var3 = ul3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    ul3Var3 = ul3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (ul3Var3 != null && ul3Var3 != ul3Var) {
                    ul3Var3.F0 = 0.0f;
                    ul3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            ul3Var4 = ul3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (ul3Var4 != null) {
            ImageReceiver imageReceiver = ul3Var4.c2;
            canvas2.save();
            this.y3 = ul3Var4.getY() + ul3Var4.F0 + imageReceiver.P0;
            ul3Var4.F0 = 0.0f;
            ul3Var4.h = 0.0f;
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
            float interpolation = c93.f.getInterpolation(this.z3);
            if (interpolation != f2) {
                float f16 = this.A3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.y3) < getMeasuredHeight() * 0.4f) {
                        this.y3 = an.V1(this.A3, this.y3, interpolation);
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
                        float f17 = (-an.M(5.0f)) * f4;
                        RectF rectF = an.P;
                        rectF.set((-an.M(4.0f)) + f17, this.y3 - an.M(1.0f), an.M(4.0f) + f17, this.y3 + imageReceiver.R0 + an.M(1.0f));
                        paint3 = this.x3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.x3 = paint3;
                        }
                        paint3.setColor(fqd.u0(fqd.xi, bqdVar));
                        canvas2.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), this.x3);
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
            float f172 = (-an.M(5.0f)) * f4;
            RectF rectF2 = an.P;
            rectF2.set((-an.M(4.0f)) + f172, this.y3 - an.M(1.0f), an.M(4.0f) + f172, this.y3 + imageReceiver.R0 + an.M(1.0f));
            paint3 = this.x3;
            if (paint3 == null) {
            }
            paint3.setColor(fqd.u0(fqd.xi, bqdVar));
            canvas2.drawRoundRect(rectF2, an.M(4.0f), an.M(4.0f), this.x3);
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
                if (view5 instanceof ul3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    ul3 ul3Var5 = (ul3) view5;
                    ul3Var5.m0 = false;
                    ul3Var5.t();
                    ul3Var5.m0 = true;
                    ul3Var5.setRightFragmentOpenedProgress(this.s3);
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
            paint.setColor(fqd.u0(fqd.X5, bqdVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof ul3) && ((ul3) childAt3).n) || ((childAt3 instanceof iq3) && ((iq3) childAt3).a)) {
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
        ul3 ul3Var6 = yp3Var.b1;
        if (ul3Var6 != null && (ga8Var = yp3Var.a1) != null) {
            ga8Var.a(canvas2, (yp3Var.b1.getMeasuredHeight() / 2) + ul3Var6.getTop());
        }
        kee keeVar = this.C3;
        if (keeVar == null) {
            i = ((e) yp3Var).currentAccount;
            kee[] keeVarArr = kee.f;
            if (keeVarArr[i] == null) {
                keeVarArr[i] = new kee(i);
            }
            keeVar = keeVarArr[i];
            this.C3 = keeVar;
        }
        keeVar.a(this);
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ul3) && ((ul3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return yp3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        xp3 xp3Var = this.q3;
        if (xp3Var.n != null && yp3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            xp3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        yp3 yp3Var = this.E3;
        if (yp3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) yp3Var).actionBar;
            yp3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        xp3[] xp3VarArr;
        AnimatorSet animatorSet;
        xp3 xp3Var = this.q3;
        int K0 = xp3Var.c.K0();
        yp3 yp3Var = this.E3;
        if (K0 != -1 && xp3Var.e.H == 0 && xp3Var.c.y < 0 && xp3Var.a.getScrollState() != 1) {
            qo9 N = xp3Var.a.N(K0);
            if (N == null) {
                N = xp3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (xp3Var.s == 0 && yp3Var.F3() && xp3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                xp3Var.c.g1(K0, (int) ((top - this.r3) + yp3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            xp3Var.c.g1((xp3Var.s == 0 && yp3Var.F3()) ? 1 : 0, (int) yp3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) yp3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? an.m : 0);
        if (yp3Var.O && !yp3Var.S) {
            i3 += an.M(81.0f);
        }
        if (!yp3Var.S) {
            i3 += an.M(48.0f);
        }
        this.D3 = 0;
        float w3 = yp3Var.w3(false);
        bq3 bq3Var = yp3Var.O1;
        float f = bq3Var != null ? bq3Var.getMetadata().c.a : 0.0f;
        float M = an.M(50.0f);
        mp3 mp3Var = yp3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (mp3Var != null ? mp3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        bq3 bq3Var2 = yp3Var.O1;
        if (bq3Var2 != null) {
            int c = (int) bq3Var2.c(an.V1(an.M(14.0f), an.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - an.M(Math.max(w3, f) * 5.0f);
        this.D3 -= an.M(Math.max(w3, f) * 5.0f);
        int M22 = yp3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = yp3Var.O;
            ht4 ht4Var = xp3Var.x;
            if (z) {
                ht4Var.setPaddingTop(M2 - an.M(81.0f));
            } else {
                ht4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof iq3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && yp3Var.getMessagesController().W1) {
            if (xp3Var.s == 0 && yp3Var.F3()) {
                this.p3 = true;
                ((vh6) getLayoutManager()).g1(1, (int) yp3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (yp3Var.q2 || M2 == 0 || (xp3VarArr = yp3Var.i0) == null || xp3VarArr.length <= 1 || yp3Var.r3 || (animatorSet = yp3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qo9 qo9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            yp3 yp3Var = this.E3;
            if (!yp3Var.g1 && !yp3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                xp3 xp3Var = this.q3;
                if (action == 1 || action == 3) {
                    c76 c76Var = xp3Var.e;
                    if (c76Var.H != 0) {
                        wp3 wp3Var = xp3Var.f;
                        if (wp3Var.f) {
                            wp3Var.g = true;
                            if (c76Var.i(null, 4) != 0 && (qo9Var = xp3Var.f.e) != null) {
                                View view = qo9Var.a;
                                if (view instanceof ul3) {
                                    ul3 ul3Var = (ul3) view;
                                    long dialogId = ul3Var.getDialogId();
                                    if (cm3.C(dialogId)) {
                                        L1(false, ul3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (xg2.Y(yp3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                yp3Var.S4(arrayList, q28.v1, true, false, null);
                                            } else {
                                                i = ((e) yp3Var).currentAccount;
                                                if (pwa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    yp3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    yp3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) yp3Var).currentAccount;
                                                    if (pwa.m(i2) != 3) {
                                                        i3 = ((e) yp3Var).currentAccount;
                                                        if (pwa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            yp3Var.T2 = !yp3Var.P3(dialog) ? 1 : 0;
                                                            yp3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) yp3Var).currentAccount;
                                                            if (pwa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                yp3Var.S4(arrayList4, q28.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (yp3Var.getMessagesController().t2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) yp3Var).currentAccount;
                                                        yp3Var.U2 = !wp7.w1(i5).t2(dialogId, 0L, null) ? 1 : 0;
                                                        yp3Var.V2 = yp3Var.U2 > 0 ? 0 : 1;
                                                        yp3Var.S4(arrayList5, q28.o1, true, false, null);
                                                    } else {
                                                        o48.n(aee.w0).T(dialogId, 3, 0L);
                                                        if (w51.a(yp3Var)) {
                                                            w51.z(yp3Var, 3, 0, null).j();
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
                if (xp3Var.s == 0 && ((action == 1 || action == 3) && xp3Var.w == 2 && yp3Var.F3() && ((vh6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ul3 u3 = yp3.u3(xp3Var);
                    if (u3 != null) {
                        int M = (int) (an.M(pwa.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - yp3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            yp3Var.j2 = true;
                            C0(0, measuredHeight, c93.h);
                            i6 = 2;
                            xp3Var.w = (byte) 2;
                        } else {
                            if (xp3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    yp3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, c93.h);
                                }
                                if (!yp3Var.k3) {
                                    yp3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    co3 co3Var = xp3Var.n;
                                    if (co3Var != null) {
                                        co3Var.a(true);
                                    }
                                }
                                u3.h0();
                                xp3Var.w = (byte) 1;
                                if (an.E1()) {
                                    an.k2(oo6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new uu1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) uwb.x(getViewOffset(), an.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(c93.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new pi2((Object) this, (byte) 15));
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

    @Override // oo0, pn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(un9 un9Var) {
        super.setAdapter(un9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        yp3.L4 = f;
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

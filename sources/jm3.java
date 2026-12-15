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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jm3 extends bn0 implements egb {
    public static final /* synthetic */ int D3 = 0;
    public hlc A3;
    public int B3;
    public final /* synthetic */ nm3 C3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public final mm3 o3;
    public int p3;
    public float q3;
    public final Paint r3;
    public final RectF s3;
    public dl3 t3;
    public LongSparseArray u3;
    public Paint v3;
    public float w3;
    public float x3;
    public float y3;
    public boolean z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm3(nm3 nm3Var, Context context, mm3 mm3Var) {
        super(context, null);
        this.C3 = nm3Var;
        this.m3 = true;
        this.r3 = new Paint();
        this.s3 = new RectF();
        this.x3 = 1.0f;
        this.o3 = mm3Var;
        this.j3 = bm.M(200.0f);
    }

    @Override // ag9
    public final boolean D1() {
        return true;
    }

    @Override // bn0
    public final int G1() {
        return bm.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(dl3 dl3Var, float f, boolean z) {
        nm3 nm3Var;
        ViewGroup viewGroup = dl3Var == null ? this.t3 : this;
        if (viewGroup == null) {
            this.t3 = dl3Var;
            return;
        }
        boolean z2 = false;
        ji3 ji3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        ji3 ji3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            nm3Var = this.C3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ji3) {
                ji3 ji3Var3 = (ji3) childAt;
                if (ji3Var3.getDialogId() == nm3Var.H3.getCurrentFragmetDialogId()) {
                    ji3Var = ji3Var3;
                }
                if (childAt.getTop() >= 0 && ji3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = ji3Var3.getTop();
                    ji3Var2 = ji3Var3;
                }
            }
            i++;
        }
        if (ji3Var != null) {
            if (bm.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        ji3Var = ji3Var2;
        this.t3 = dl3Var;
        if (ji3Var != null) {
            if (dl3Var != null) {
                dl3Var.setPadding(getPaddingLeft(), this.h3, getPaddingLeft(), getPaddingBottom());
                int G = ((ym3) dl3Var.getAdapter()).G(ji3Var.getDialogId());
                int top = (int) ((ji3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    mm3 mm3Var = this.o3;
                    if (mm3Var.s == 0 && mm3Var.w == 2 && nm3Var.y3()) {
                        z2 = true;
                    }
                    int M = bm.M(doa.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((lb6) dl3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((ym3) getAdapter()).G(ji3Var.getDialogId());
            int top2 = ji3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) nm3Var.O;
            }
            if (G2 >= 0) {
                ((lb6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void J1(boolean z, ji3 ji3Var) {
        doa.m1 = !doa.m1;
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putBoolean("archiveHidden", doa.m1);
        edit.apply();
        nm3 nm3Var = this.C3;
        UndoView w3 = nm3Var.w3();
        if (!doa.m1) {
            w3.l(0L, 7, null, null);
            K1();
            if (!z || ji3Var == null) {
                return;
            }
            ji3Var.b0();
            ji3Var.invalidate();
            return;
        }
        if (ji3Var != null) {
            nm3Var.g2 = true;
            nm3Var.d1 = true;
            int top = (ji3Var.getTop() - getPaddingTop()) + ji3Var.getMeasuredHeight();
            if (nm3Var.L && !nm3Var.F0.g()) {
                nm3Var.S = true;
                top += bm.M(81.0f);
            }
            B0(0, top, f73.g);
            if (z) {
                nm3Var.f1 = true;
            } else {
                K1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    public final void K1() {
        byte b = doa.m1 ? (byte) 2 : (byte) 0;
        mm3 mm3Var = this.o3;
        mm3Var.w = b;
        rk3 rk3Var = mm3Var.n;
        if (rk3Var != null) {
            rk3Var.X = b != 0;
        }
    }

    @Override // ag9
    public final boolean L0(View view) {
        return !(view instanceof tl5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(nm3.I4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // egb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.C3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // bn0, ag9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        a38 a38Var;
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
        ji3 ji3Var;
        ji3 ji3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        ji3 ji3Var3;
        float f7;
        float f8;
        int T;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.q3;
        rxb rxbVar = this.o2;
        Paint paint4 = this.r3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, bm.X1(this.q3, getMeasuredWidth(), bm.M(kv9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(vxb.u0(vxb.m9, rxbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.q3));
            canvas2.drawRect(0.0f, 0.0f, bm.M(kv9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = vxb.h0.getAlpha();
            vxb.h0.setAlpha((int) (this.q3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(bm.M(kv9.getRightPaddingSize()), 0.0f, bm.M(kv9.getRightPaddingSize()) - 1, getMeasuredHeight(), vxb.h0);
            vxb.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.t3 != null) {
            if (this.u3 == null) {
                this.u3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.t3.getChildCount(); i8++) {
                View childAt = this.t3.getChildAt(i8);
                if ((childAt instanceof ji3) && childAt.getBottom() > 0) {
                    this.u3.put(((ji3) childAt).getDialogId(), childAt);
                }
            }
        }
        nm3 nm3Var = this.C3;
        float f10 = nm3Var.F ? 0.0f : nm3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        ji3 ji3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof ji3) {
                ji3Var = (ji3) childAt2;
                ji3Var.setRightFragmentOpenedProgress(this.q3);
                if (bm.R1()) {
                    ji3Var.setDialogSelected(ji3Var.getDialogId() == nm3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.u3;
                if (longSparseArray2 == null || this.t3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(ji3Var.getDialogId());
                    f7 = f12;
                    this.u3.delete(ji3Var.getDialogId());
                    if (view3 != null) {
                        this.t3.getClass();
                        int U = RecyclerView.U(view3);
                        if (U > i9) {
                            i9 = U;
                        }
                        if (U < i10) {
                            i10 = U;
                        }
                        ji3Var.C0 = ((getPaddingTop() + (view3.getTop() - this.t3.getPaddingTop())) - ji3Var.getTop()) * this.q3;
                        f8 = ((float) ji3Var.getTop()) + ji3Var.C0 < f7 ? (ji3Var.getTop() + ji3Var.C0) - f10 : f7;
                        view = childAt2;
                        float X1 = bm.X1(this.q3, ji3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + ji3Var.getTop() + ji3Var.C0;
                        if (X1 > f13) {
                            f13 = X1 - f10;
                        }
                        if (this.l3 && ji3Var.i0(0, true) && (T = RecyclerView.T(ji3Var)) >= 0) {
                            getAdapter().g(T);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (ji3Var.getDialogId() != nm3Var.H3.getCurrentFragmetDialogId()) {
                            ji3Var2 = ji3Var;
                        } else {
                            ji3Var2 = ji3Var;
                            ji3Var = ji3Var4;
                        }
                    } else {
                        view = childAt2;
                    }
                }
                f8 = f7;
                if (this.l3) {
                    getAdapter().g(T);
                }
                i2 = i9;
                i3 = i10;
                f5 = f8;
                if (ji3Var.getDialogId() != nm3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                ji3Var = ji3Var4;
                ji3Var2 = null;
            }
            if (this.t3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (ji3Var2 != null) {
                    ji3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    ji3Var3 = ji3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    ji3Var3 = ji3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.q3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (ji3Var3 != null && ji3Var3 != ji3Var) {
                    ji3Var3.C0 = 0.0f;
                    ji3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            ji3Var4 = ji3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (ji3Var4 != null) {
            ImageReceiver imageReceiver = ji3Var4.Y1;
            canvas2.save();
            this.w3 = ji3Var4.getY() + ji3Var4.C0 + imageReceiver.M0;
            ji3Var4.C0 = 0.0f;
            ji3Var4.h = 0.0f;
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
            float interpolation = f73.f.getInterpolation(this.x3);
            if (interpolation != f2) {
                float f16 = this.y3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.w3) < getMeasuredHeight() * 0.4f) {
                        this.w3 = bm.U1(this.y3, this.w3, interpolation);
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
                        float f17 = (-bm.M(5.0f)) * f4;
                        RectF rectF = bm.P;
                        rectF.set((-bm.M(4.0f)) + f17, this.w3 - bm.M(1.0f), bm.M(4.0f) + f17, this.w3 + imageReceiver.O0 + bm.M(1.0f));
                        paint3 = this.v3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.v3 = paint3;
                        }
                        paint3.setColor(vxb.u0(vxb.xi, rxbVar));
                        canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), this.v3);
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
            float f172 = (-bm.M(5.0f)) * f4;
            RectF rectF2 = bm.P;
            rectF2.set((-bm.M(4.0f)) + f172, this.w3 - bm.M(1.0f), bm.M(4.0f) + f172, this.w3 + imageReceiver.O0 + bm.M(1.0f));
            paint3 = this.v3;
            if (paint3 == null) {
            }
            paint3.setColor(vxb.u0(vxb.xi, rxbVar));
            canvas2.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), this.v3);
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
                int U2 = RecyclerView.U(view4);
                if (U2 < i10 && view4.getTop() > f18) {
                    f18 = view4.getTop();
                }
                if (U2 > i9 && view4.getBottom() < f11) {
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
                if (view5 instanceof ji3) {
                    this.t3.getClass();
                    int U3 = RecyclerView.U(view5);
                    ji3 ji3Var5 = (ji3) view5;
                    ji3Var5.j0 = false;
                    ji3Var5.z();
                    ji3Var5.j0 = true;
                    ji3Var5.setRightFragmentOpenedProgress(this.q3);
                    int save2 = canvas2.save();
                    if (U3 > i9) {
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
            paint.setColor(vxb.u0(vxb.X5, rxbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof ji3) && ((ji3) childAt3).n) || ((childAt3 instanceof xm3) && ((xm3) childAt3).a)) {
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
        ji3 ji3Var6 = nm3Var.Y0;
        if (ji3Var6 != null && (a38Var = nm3Var.X0) != null) {
            a38Var.a(canvas2, (nm3Var.Y0.getMeasuredHeight() / 2) + ji3Var6.getTop());
        }
        hlc hlcVar = this.A3;
        if (hlcVar == null) {
            i = ((e) nm3Var).currentAccount;
            hlc[] hlcVarArr = hlc.f;
            if (hlcVarArr[i] == null) {
                hlcVarArr[i] = new hlc(i);
            }
            hlcVar = hlcVarArr[i];
            this.A3 = hlcVar;
        }
        hlcVar.a(this);
    }

    @Override // ag9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.C3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // bn0, ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ji3) && ((ji3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return nm3.I4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        mm3 mm3Var = this.o3;
        if (mm3Var.n != null && nm3.I4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            mm3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        nm3 nm3Var = this.C3;
        if (nm3Var.d1 || this.o3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) nm3Var).actionBar;
            nm3Var.e1 = !aVar.C();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3 = getPaddingTop();
        this.C3.A3 = 0.0f;
        this.o3.getClass();
    }

    @Override // bn0, ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        mm3[] mm3VarArr;
        AnimatorSet animatorSet;
        mm3 mm3Var = this.o3;
        int K0 = mm3Var.c.K0();
        nm3 nm3Var = this.C3;
        if (K0 != -1 && mm3Var.e.E == 0 && mm3Var.c.y < 0 && mm3Var.a.getScrollState() != 1) {
            bh9 M = mm3Var.a.M(K0);
            if (M == null) {
                M = mm3Var.a.N(K0, false);
            }
            if (M != null) {
                int top = M.a.getTop();
                if (mm3Var.s == 0 && nm3Var.y3() && mm3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.n3 = true;
                mm3Var.c.g1(K0, (int) ((top - this.p3) + nm3Var.A3 + 0.0f));
                this.n3 = false;
            }
        } else if (K0 == -1 && this.m3) {
            mm3Var.c.g1((mm3Var.s == 0 && nm3Var.y3()) ? 1 : 0, (int) nm3Var.O);
        }
        this.n3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) nm3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? bm.m : 0);
        if (nm3Var.L && !nm3Var.P) {
            i3 += bm.M(81.0f);
        }
        if (!nm3Var.P) {
            i3 += bm.M(48.0f);
        }
        this.B3 = 0;
        float p3 = nm3Var.p3(false);
        qm3 qm3Var = nm3Var.L1;
        float f = qm3Var != null ? qm3Var.getMetadata().c.a : 0.0f;
        float M2 = bm.M(50.0f);
        bm3 bm3Var = nm3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M2 + (bm3Var != null ? bm3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.B3 += unreadOnlyBannerHeight;
        qm3 qm3Var2 = nm3Var.L1;
        if (qm3Var2 != null) {
            int c = (int) qm3Var2.c(bm.U1(bm.M(14.0f), bm.M(7.0f), p3));
            i4 += c;
            this.B3 += c;
        }
        int M3 = i4 - bm.M(Math.max(p3, f) * 5.0f);
        this.B3 -= bm.M(Math.max(p3, f) * 5.0f);
        int F2 = nm3Var.F2();
        if (M3 != this.h3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M3);
            setPadding(0, M3, 0, F2);
            boolean z = nm3Var.L;
            oo4 oo4Var = mm3Var.x;
            if (z) {
                oo4Var.setPaddingTop(M3 - bm.M(81.0f));
            } else {
                oo4Var.setPaddingTop(M3);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof xm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.n3 = false;
        if (this.m3 && nm3Var.getMessagesController().T1) {
            if (mm3Var.s == 0 && nm3Var.y3()) {
                this.n3 = true;
                ((lb6) getLayoutManager()).g1(1, (int) nm3Var.O);
                this.n3 = false;
            }
            this.m3 = false;
        }
        super.onMeasure(i, i2);
        if (nm3Var.n2 || M3 == 0 || (mm3VarArr = nm3Var.f0) == null || mm3VarArr.length <= 1 || nm3Var.o3 || (animatorSet = nm3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bh9 bh9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            nm3 nm3Var = this.C3;
            if (!nm3Var.d1 && !nm3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                mm3 mm3Var = this.o3;
                if (action == 1 || action == 3) {
                    w06 w06Var = mm3Var.e;
                    if (w06Var.E != 0) {
                        lm3 lm3Var = mm3Var.f;
                        if (lm3Var.f) {
                            lm3Var.g = true;
                            if (w06Var.i(null, 4) != 0 && (bh9Var = mm3Var.f.e) != null) {
                                View view = bh9Var.a;
                                if (view instanceof ji3) {
                                    ji3 ji3Var = (ji3) view;
                                    long dialogId = ji3Var.getDialogId();
                                    if (ri3.C(dialogId)) {
                                        J1(false, ji3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (bf2.Y(nm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                nm3Var.L4(arrayList, ov7.v1, true, false, null);
                                            } else {
                                                i = ((e) nm3Var).currentAccount;
                                                if (doa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    nm3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    nm3Var.L4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) nm3Var).currentAccount;
                                                    if (doa.m(i2) != 3) {
                                                        i3 = ((e) nm3Var).currentAccount;
                                                        if (doa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            nm3Var.Q2 = !nm3Var.I3(dialog) ? 1 : 0;
                                                            nm3Var.L4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) nm3Var).currentAccount;
                                                            if (doa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                nm3Var.L4(arrayList4, ov7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (nm3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) nm3Var).currentAccount;
                                                        nm3Var.R2 = !ij7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        nm3Var.S2 = nm3Var.R2 > 0 ? 0 : 1;
                                                        nm3Var.L4(arrayList5, ov7.o1, true, false, null);
                                                    } else {
                                                        mx7.n(wkc.t0).T(dialogId, 3, 0L);
                                                        if (m41.a(nm3Var)) {
                                                            m41.z(nm3Var, 3, 0, null).j();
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
                if (mm3Var.s == 0 && ((action == 1 || action == 3) && mm3Var.w == 2 && nm3Var.y3() && ((lb6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ji3 n3 = nm3.n3(mm3Var);
                    if (n3 != null) {
                        int M = (int) (bm.M(doa.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - nm3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            nm3Var.g2 = true;
                            B0(0, measuredHeight, f73.h);
                            i6 = 2;
                            mm3Var.w = (byte) 2;
                        } else {
                            if (mm3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    nm3Var.g2 = true;
                                    B0(0, n3.getTop() - paddingTop, f73.h);
                                }
                                if (!nm3Var.h3) {
                                    nm3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    rk3 rk3Var = mm3Var.n;
                                    if (rk3Var != null) {
                                        rk3Var.a(true);
                                    }
                                }
                                n3.h0();
                                mm3Var.w = (byte) 1;
                                if (bm.D1()) {
                                    bm.j2(fi6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new h02(this, (byte) 19));
                            ofFloat.setDuration(Math.max(100L, (long) ms9.w(getViewOffset(), bm.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(f73.h);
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

    @Override // bn0, ag9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(fg9 fg9Var) {
        super.setAdapter(fg9Var);
        this.m3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.q3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        nm3.I4 = f;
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

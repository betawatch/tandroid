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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cq3 extends so0 implements aqb {
    public static final /* synthetic */ int F3 = 0;
    public float A3;
    public boolean B3;
    public rwc C3;
    public int D3;
    public final /* synthetic */ gq3 E3;
    public boolean n3;
    public boolean o3;
    public boolean p3;
    public final fq3 q3;
    public int r3;
    public float s3;
    public final Paint t3;
    public final RectF u3;
    public wo3 v3;
    public LongSparseArray w3;
    public Paint x3;
    public float y3;
    public float z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq3(gq3 gq3Var, Context context, fq3 fq3Var) {
        super(context, null);
        this.E3 = gq3Var;
        this.o3 = true;
        this.t3 = new Paint();
        this.u3 = new RectF();
        this.z3 = 1.0f;
        this.q3 = fq3Var;
        this.l3 = cn.M(200.0f);
    }

    @Override // uo9
    public final boolean E1() {
        return true;
    }

    @Override // so0
    public final int H1() {
        return cn.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J1(wo3 wo3Var, float f, boolean z) {
        gq3 gq3Var;
        ViewGroup viewGroup = wo3Var == null ? this.v3 : this;
        if (viewGroup == null) {
            this.v3 = wo3Var;
            return;
        }
        boolean z2 = false;
        cm3 cm3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        cm3 cm3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            gq3Var = this.E3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof cm3) {
                cm3 cm3Var3 = (cm3) childAt;
                if (cm3Var3.getDialogId() == gq3Var.K3.getCurrentFragmetDialogId()) {
                    cm3Var = cm3Var3;
                }
                if (childAt.getTop() >= 0 && cm3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = cm3Var3.getTop();
                    cm3Var2 = cm3Var3;
                }
            }
            i++;
        }
        if (cm3Var != null) {
            if (cn.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        cm3Var = cm3Var2;
        this.v3 = wo3Var;
        if (cm3Var != null) {
            if (wo3Var != null) {
                wo3Var.setPadding(getPaddingLeft(), this.j3, getPaddingLeft(), getPaddingBottom());
                int G = ((rq3) wo3Var.getAdapter()).G(cm3Var.getDialogId());
                int top = (int) ((cm3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    fq3 fq3Var = this.q3;
                    if (fq3Var.s == 0 && fq3Var.w == 2 && gq3Var.F3()) {
                        z2 = true;
                    }
                    int M = cn.M(yxa.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((di6) wo3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((rq3) getAdapter()).G(cm3Var.getDialogId());
            int top2 = cm3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) gq3Var.R;
            }
            if (G2 >= 0) {
                ((di6) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void K1(boolean z, cm3 cm3Var) {
        yxa.m1 = !yxa.m1;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putBoolean("archiveHidden", yxa.m1);
        edit.apply();
        gq3 gq3Var = this.E3;
        UndoView D3 = gq3Var.D3();
        if (!yxa.m1) {
            D3.l(0L, 7, null, null);
            L1();
            if (!z || cm3Var == null) {
                return;
            }
            cm3Var.Y();
            cm3Var.invalidate();
            return;
        }
        if (cm3Var != null) {
            gq3Var.j2 = true;
            gq3Var.g1 = true;
            int top = (cm3Var.getTop() - getPaddingTop()) + cm3Var.getMeasuredHeight();
            if (gq3Var.O && !gq3Var.I0.g()) {
                gq3Var.V = true;
                top += cn.M(81.0f);
            }
            C0(0, top, m93.g);
            if (z) {
                gq3Var.i1 = true;
            } else {
                L1();
            }
        }
        D3.l(0L, 6, null, null);
    }

    public final void L1() {
        byte b = yxa.m1 ? (byte) 2 : (byte) 0;
        fq3 fq3Var = this.q3;
        fq3Var.w = b;
        ko3 ko3Var = fq3Var.n;
        if (ko3Var != null) {
            ko3Var.X = b != 0;
        }
    }

    @Override // uo9
    public final boolean M0(View view) {
        return !(view instanceof xr5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(gq3.L4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // aqb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.E3.R);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // so0, uo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        kb8 kb8Var;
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
        cm3 cm3Var;
        cm3 cm3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        cm3 cm3Var3;
        float f7;
        float f8;
        int U;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.s3;
        h8c h8cVar = this.r2;
        Paint paint4 = this.t3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, cn.Y1(this.s3, getMeasuredWidth(), cn.M(d4a.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(l8c.u0(l8c.m9, h8cVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.s3));
            canvas2.drawRect(0.0f, 0.0f, cn.M(d4a.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = l8c.h0.getAlpha();
            l8c.h0.setAlpha((int) (this.s3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(cn.M(d4a.getRightPaddingSize()), 0.0f, cn.M(d4a.getRightPaddingSize()) - 1, getMeasuredHeight(), l8c.h0);
            l8c.h0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.v3 != null) {
            if (this.w3 == null) {
                this.w3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.v3.getChildCount(); i8++) {
                View childAt = this.v3.getChildAt(i8);
                if ((childAt instanceof cm3) && childAt.getBottom() > 0) {
                    this.w3.put(((cm3) childAt).getDialogId(), childAt);
                }
            }
        }
        gq3 gq3Var = this.E3;
        float f10 = gq3Var.I ? 0.0f : gq3Var.R;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        cm3 cm3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof cm3) {
                cm3Var = (cm3) childAt2;
                cm3Var.setRightFragmentOpenedProgress(this.s3);
                if (cn.S1()) {
                    cm3Var.setDialogSelected(cm3Var.getDialogId() == gq3Var.u2.a);
                }
                LongSparseArray longSparseArray2 = this.w3;
                if (longSparseArray2 == null || this.v3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(cm3Var.getDialogId());
                    f7 = f12;
                    this.w3.delete(cm3Var.getDialogId());
                    if (view3 != null) {
                        this.v3.getClass();
                        int V = RecyclerView.V(view3);
                        if (V > i9) {
                            i9 = V;
                        }
                        if (V < i10) {
                            i10 = V;
                        }
                        cm3Var.F0 = ((getPaddingTop() + (view3.getTop() - this.v3.getPaddingTop())) - cm3Var.getTop()) * this.s3;
                        f8 = ((float) cm3Var.getTop()) + cm3Var.F0 < f7 ? (cm3Var.getTop() + cm3Var.F0) - f10 : f7;
                        view = childAt2;
                        float Y1 = cn.Y1(this.s3, cm3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + cm3Var.getTop() + cm3Var.F0;
                        if (Y1 > f13) {
                            f13 = Y1 - f10;
                        }
                        if (this.n3 && cm3Var.g0(0, true) && (U = RecyclerView.U(cm3Var)) >= 0) {
                            getAdapter().g(U);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (cm3Var.getDialogId() != gq3Var.K3.getCurrentFragmetDialogId()) {
                            cm3Var2 = cm3Var;
                        } else {
                            cm3Var2 = cm3Var;
                            cm3Var = cm3Var4;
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
                if (cm3Var.getDialogId() != gq3Var.K3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                cm3Var = cm3Var4;
                cm3Var2 = null;
            }
            if (this.v3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (cm3Var2 != null) {
                    cm3Var2.h = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    cm3Var3 = cm3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    cm3Var3 = cm3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.s3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (cm3Var3 != null && cm3Var3 != cm3Var) {
                    cm3Var3.F0 = 0.0f;
                    cm3Var3.h = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            cm3Var4 = cm3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (cm3Var4 != null) {
            ImageReceiver imageReceiver = cm3Var4.b2;
            canvas2.save();
            this.y3 = cm3Var4.getY() + cm3Var4.F0 + imageReceiver.P0;
            cm3Var4.F0 = 0.0f;
            cm3Var4.h = 0.0f;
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
            float interpolation = m93.f.getInterpolation(this.z3);
            if (interpolation != f2) {
                float f16 = this.A3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.y3) < getMeasuredHeight() * 0.4f) {
                        this.y3 = cn.V1(this.A3, this.y3, interpolation);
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
                        float f17 = (-cn.M(5.0f)) * f4;
                        RectF rectF = cn.P;
                        rectF.set((-cn.M(4.0f)) + f17, this.y3 - cn.M(1.0f), cn.M(4.0f) + f17, this.y3 + imageReceiver.R0 + cn.M(1.0f));
                        paint3 = this.x3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.x3 = paint3;
                        }
                        paint3.setColor(l8c.u0(l8c.xi, h8cVar));
                        canvas2.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), this.x3);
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
            float f172 = (-cn.M(5.0f)) * f4;
            RectF rectF2 = cn.P;
            rectF2.set((-cn.M(4.0f)) + f172, this.y3 - cn.M(1.0f), cn.M(4.0f) + f172, this.y3 + imageReceiver.R0 + cn.M(1.0f));
            paint3 = this.x3;
            if (paint3 == null) {
            }
            paint3.setColor(l8c.u0(l8c.xi, h8cVar));
            canvas2.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), this.x3);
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
                if (view5 instanceof cm3) {
                    this.v3.getClass();
                    int V3 = RecyclerView.V(view5);
                    cm3 cm3Var5 = (cm3) view5;
                    cm3Var5.m0 = false;
                    cm3Var5.v();
                    cm3Var5.m0 = true;
                    cm3Var5.setRightFragmentOpenedProgress(this.s3);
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
            paint.setColor(l8c.u0(l8c.X5, h8cVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof cm3) && ((cm3) childAt3).n) || ((childAt3 instanceof qq3) && ((qq3) childAt3).a)) {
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
        cm3 cm3Var6 = gq3Var.b1;
        if (cm3Var6 != null && (kb8Var = gq3Var.a1) != null) {
            kb8Var.a(canvas2, (gq3Var.b1.getMeasuredHeight() / 2) + cm3Var6.getTop());
        }
        rwc rwcVar = this.C3;
        if (rwcVar == null) {
            i = ((e) gq3Var).currentAccount;
            rwc[] rwcVarArr = rwc.f;
            if (rwcVarArr[i] == null) {
                rwcVarArr[i] = new rwc(i);
            }
            rwcVar = rwcVarArr[i];
            this.C3 = rwcVar;
        }
        rwcVar.a(this);
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.E3.R) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // so0, uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof cm3) && ((cm3) view).n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return gq3.L4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        fq3 fq3Var = this.q3;
        if (fq3Var.n != null && gq3.L4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            fq3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.Z1) {
            return false;
        }
        gq3 gq3Var = this.E3;
        if (gq3Var.g1 || this.q3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) gq3Var).actionBar;
            gq3Var.h1 = !aVar.D();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.r3 = getPaddingTop();
        this.E3.D3 = 0.0f;
        this.q3.getClass();
    }

    @Override // so0, uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        fq3[] fq3VarArr;
        AnimatorSet animatorSet;
        fq3 fq3Var = this.q3;
        int K0 = fq3Var.c.K0();
        gq3 gq3Var = this.E3;
        if (K0 != -1 && fq3Var.e.H == 0 && fq3Var.c.y < 0 && fq3Var.a.getScrollState() != 1) {
            vp9 N = fq3Var.a.N(K0);
            if (N == null) {
                N = fq3Var.a.O(K0, false);
            }
            if (N != null) {
                int top = N.a.getTop();
                if (fq3Var.s == 0 && gq3Var.F3() && fq3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.p3 = true;
                fq3Var.c.g1(K0, (int) ((top - this.r3) + gq3Var.D3 + 0.0f));
                this.p3 = false;
            }
        } else if (K0 == -1 && this.o3) {
            fq3Var.c.g1((fq3Var.s == 0 && gq3Var.F3()) ? 1 : 0, (int) gq3Var.R);
        }
        this.p3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) gq3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cn.m : 0);
        if (gq3Var.O && !gq3Var.S) {
            i3 += cn.M(81.0f);
        }
        if (!gq3Var.S) {
            i3 += cn.M(48.0f);
        }
        this.D3 = 0;
        float w3 = gq3Var.w3(false);
        jq3 jq3Var = gq3Var.O1;
        float f = jq3Var != null ? jq3Var.getMetadata().c.a : 0.0f;
        float M = cn.M(50.0f);
        up3 up3Var = gq3Var.D0;
        int unreadOnlyBannerHeight = (int) ((M + (up3Var != null ? up3Var.getUnreadOnlyBannerHeight() : 0.0f)) * w3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.D3 += unreadOnlyBannerHeight;
        jq3 jq3Var2 = gq3Var.O1;
        if (jq3Var2 != null) {
            int c = (int) jq3Var2.c(cn.V1(cn.M(14.0f), cn.M(7.0f), w3));
            i4 += c;
            this.D3 += c;
        }
        int M2 = i4 - cn.M(Math.max(w3, f) * 5.0f);
        this.D3 -= cn.M(Math.max(w3, f) * 5.0f);
        int M22 = gq3Var.M2();
        if (M2 != this.j3 || M22 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, M22);
            boolean z = gq3Var.O;
            pt4 pt4Var = fq3Var.x;
            if (z) {
                pt4Var.setPaddingTop(M2 - cn.M(81.0f));
            } else {
                pt4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof qq3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.p3 = false;
        if (this.o3 && gq3Var.getMessagesController().W1) {
            if (fq3Var.s == 0 && gq3Var.F3()) {
                this.p3 = true;
                ((di6) getLayoutManager()).g1(1, (int) gq3Var.R);
                this.p3 = false;
            }
            this.o3 = false;
        }
        super.onMeasure(i, i2);
        if (gq3Var.q2 || M2 == 0 || (fq3VarArr = gq3Var.i0) == null || fq3VarArr.length <= 1 || gq3Var.r3 || (animatorSet = gq3Var.l3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vp9 vp9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.Z1) {
            gq3 gq3Var = this.E3;
            if (!gq3Var.g1 && !gq3Var.H) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                fq3 fq3Var = this.q3;
                if (action == 1 || action == 3) {
                    m76 m76Var = fq3Var.e;
                    if (m76Var.H != 0) {
                        eq3 eq3Var = fq3Var.f;
                        if (eq3Var.f) {
                            eq3Var.g = true;
                            if (m76Var.i(null, 4) != 0 && (vp9Var = fq3Var.f.e) != null) {
                                View view = vp9Var.a;
                                if (view instanceof cm3) {
                                    cm3 cm3Var = (cm3) view;
                                    long dialogId = cm3Var.getDialogId();
                                    if (km3.C(dialogId)) {
                                        K1(false, cm3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
                                        if (dialog != null) {
                                            if (hh2.Y(gq3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                gq3Var.S4(arrayList, j38.v1, true, false, null);
                                            } else {
                                                i = ((e) gq3Var).currentAccount;
                                                if (yxa.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    gq3Var.S2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    gq3Var.S4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) gq3Var).currentAccount;
                                                    if (yxa.m(i2) != 3) {
                                                        i3 = ((e) gq3Var).currentAccount;
                                                        if (yxa.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            gq3Var.T2 = !gq3Var.P3(dialog) ? 1 : 0;
                                                            gq3Var.S4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) gq3Var).currentAccount;
                                                            if (yxa.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                gq3Var.S4(arrayList4, j38.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (gq3Var.getMessagesController().s2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) gq3Var).currentAccount;
                                                        gq3Var.U2 = !pq7.v1(i5).s2(dialogId, 0L, null) ? 1 : 0;
                                                        gq3Var.V2 = gq3Var.U2 > 0 ? 0 : 1;
                                                        gq3Var.S4(arrayList5, j38.o1, true, false, null);
                                                    } else {
                                                        h58.n(hwc.w0).T(dialogId, 3, 0L);
                                                        if (d61.a(gq3Var)) {
                                                            d61.z(gq3Var, 3, 0, null).j();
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
                if (fq3Var.s == 0 && ((action == 1 || action == 3) && fq3Var.w == 2 && gq3Var.F3() && ((di6) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    cm3 u3 = gq3.u3(fq3Var);
                    if (u3 != null) {
                        int M = (int) (cn.M(yxa.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = u3.getMeasuredHeight() + (u3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - gq3Var.i3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            gq3Var.j2 = true;
                            C0(0, measuredHeight, m93.h);
                            i6 = 2;
                            fq3Var.w = (byte) 2;
                        } else {
                            if (fq3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    gq3Var.j2 = true;
                                    C0(0, u3.getTop() - paddingTop, m93.h);
                                }
                                if (!gq3Var.k3) {
                                    gq3Var.k3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ko3 ko3Var = fq3Var.n;
                                    if (ko3Var != null) {
                                        ko3Var.a(true);
                                    }
                                }
                                u3.f0();
                                fq3Var.w = (byte) 1;
                                if (cn.E1()) {
                                    cn.k2(xo6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new cv1(this, (byte) 21));
                            ofFloat.setDuration(Math.max(100L, (long) xyb.x(getViewOffset(), cn.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(m93.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new zi2((Object) this, (byte) 15));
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

    @Override // so0, uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.p3) {
            return;
        }
        super.requestLayout();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(zo9 zo9Var) {
        super.setAdapter(zo9Var);
        this.o3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.s3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        gq3.L4 = f;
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

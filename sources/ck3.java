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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ck3 extends sl0 implements fab {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ gk3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final fk3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public vi3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public gfc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck3(gk3 gk3Var, Context context, fk3 fk3Var) {
        super(context, null);
        this.B3 = gk3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = fk3Var;
        this.i3 = hl.M(200.0f);
    }

    @Override // sl0
    public final int C1() {
        return hl.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(vi3 vi3Var, float f, boolean z) {
        gk3 gk3Var;
        ViewGroup viewGroup = vi3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = vi3Var;
            return;
        }
        boolean z2 = false;
        ag3 ag3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        ag3 ag3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            gk3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ag3) {
                ag3 ag3Var3 = (ag3) childAt;
                if (ag3Var3.getDialogId() == gk3Var.H3.getCurrentFragmetDialogId()) {
                    ag3Var = ag3Var3;
                }
                if (childAt.getTop() >= 0 && ag3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = ag3Var3.getTop();
                    ag3Var2 = ag3Var3;
                }
            }
            i++;
        }
        if (ag3Var != null) {
            if (hl.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        ag3Var = ag3Var2;
        this.s3 = vi3Var;
        if (ag3Var != null) {
            if (vi3Var != null) {
                vi3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((rk3) vi3Var.getAdapter()).G(ag3Var.getDialogId());
                int top = (int) ((ag3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    fk3 fk3Var = this.n3;
                    if (fk3Var.s == 0 && fk3Var.w == 2 && gk3Var.x3()) {
                        z2 = true;
                    }
                    int M = hl.M(qia.l1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((e76) vi3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((rk3) getAdapter()).G(ag3Var.getDialogId());
            int top2 = ag3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) gk3Var.O;
            }
            if (G2 >= 0) {
                ((e76) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    public final void F1(boolean z, ag3 ag3Var) {
        qia.m1 = !qia.m1;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putBoolean("archiveHidden", qia.m1);
        edit.apply();
        gk3 gk3Var = this.B3;
        UndoView v3 = gk3Var.v3();
        if (!qia.m1) {
            v3.l(0L, 7, null, null);
            G1();
            if (!z || ag3Var == null) {
                return;
            }
            ag3Var.d0();
            ag3Var.invalidate();
            return;
        }
        if (ag3Var != null) {
            gk3Var.g2 = true;
            gk3Var.d1 = true;
            int top = (ag3Var.getTop() - getPaddingTop()) + ag3Var.getMeasuredHeight();
            if (gk3Var.L && !gk3Var.F0.g()) {
                gk3Var.S = true;
                top += hl.M(81.0f);
            }
            z0(0, top, v43.g);
            if (z) {
                gk3Var.f1 = true;
            } else {
                G1();
            }
        }
        v3.l(0L, 6, null, null);
    }

    public final void G1() {
        byte b = qia.m1 ? (byte) 2 : (byte) 0;
        fk3 fk3Var = this.n3;
        fk3Var.w = b;
        ji3 ji3Var = fk3Var.n;
        if (ji3Var != null) {
            ji3Var.X = b != 0;
        }
    }

    @Override // ra9
    public final boolean I0(View view) {
        return !(view instanceof oh5) || view.isClickable();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(gk3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // fab
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // sl0, ra9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        vx7 vx7Var;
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
        ag3 ag3Var;
        ag3 ag3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        ag3 ag3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        trb trbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, hl.V1(this.p3, getMeasuredWidth(), hl.M(hq9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(xrb.v0(xrb.s9, trbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, hl.M(hq9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = xrb.j0.getAlpha();
            xrb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(hl.M(hq9.getRightPaddingSize()), 0.0f, hl.M(hq9.getRightPaddingSize()) - 1, getMeasuredHeight(), xrb.j0);
            xrb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof ag3) && childAt.getBottom() > 0) {
                    this.t3.put(((ag3) childAt).getDialogId(), childAt);
                }
            }
        }
        gk3 gk3Var = this.B3;
        float f10 = gk3Var.F ? 0.0f : gk3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        ag3 ag3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof ag3) {
                ag3Var = (ag3) childAt2;
                ag3Var.setRightFragmentOpenedProgress(this.p3);
                if (hl.P1()) {
                    ag3Var.setDialogSelected(ag3Var.getDialogId() == gk3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(ag3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(ag3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        ag3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - ag3Var.getTop()) * this.p3;
                        f8 = ((float) ag3Var.getTop()) + ag3Var.D0 < f7 ? (ag3Var.getTop() + ag3Var.D0) - f10 : f7;
                        view = childAt2;
                        float V1 = hl.V1(this.p3, ag3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + ag3Var.getTop() + ag3Var.D0;
                        if (V1 > f13) {
                            f13 = V1 - f10;
                        }
                        if (this.k3 && ag3Var.k0(0, true) && (S = RecyclerView.S(ag3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (ag3Var.getDialogId() != gk3Var.H3.getCurrentFragmetDialogId()) {
                            ag3Var2 = ag3Var;
                        } else {
                            ag3Var2 = ag3Var;
                            ag3Var = ag3Var4;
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
                if (ag3Var.getDialogId() != gk3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                ag3Var = ag3Var4;
                ag3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (ag3Var2 != null) {
                    ag3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    ag3Var3 = ag3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    ag3Var3 = ag3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (ag3Var3 != null && ag3Var3 != ag3Var) {
                    ag3Var3.D0 = 0.0f;
                    ag3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            ag3Var4 = ag3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (ag3Var4 != null) {
            ImageReceiver imageReceiver = ag3Var4.Z1;
            canvas2.save();
            this.v3 = ag3Var4.getY() + ag3Var4.D0 + imageReceiver.M0;
            ag3Var4.D0 = 0.0f;
            ag3Var4.n = 0.0f;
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
            float interpolation = v43.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = hl.S1(this.x3, this.v3, interpolation);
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
                        float f17 = (-hl.M(5.0f)) * f4;
                        RectF rectF = hl.P;
                        rectF.set((-hl.M(4.0f)) + f17, this.v3 - hl.M(1.0f), hl.M(4.0f) + f17, this.v3 + imageReceiver.O0 + hl.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(xrb.v0(xrb.Fi, trbVar));
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), this.u3);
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
            float f172 = (-hl.M(5.0f)) * f4;
            RectF rectF2 = hl.P;
            rectF2.set((-hl.M(4.0f)) + f172, this.v3 - hl.M(1.0f), hl.M(4.0f) + f172, this.v3 + imageReceiver.O0 + hl.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(xrb.v0(xrb.Fi, trbVar));
            canvas2.drawRoundRect(rectF2, hl.M(4.0f), hl.M(4.0f), this.u3);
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
                if (view5 instanceof ag3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    ag3 ag3Var5 = (ag3) view5;
                    ag3Var5.k0 = false;
                    ag3Var5.z();
                    ag3Var5.k0 = true;
                    ag3Var5.setRightFragmentOpenedProgress(this.p3);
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
            paint.setColor(xrb.v0(xrb.d6, trbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof ag3) && ((ag3) childAt3).r) || ((childAt3 instanceof qk3) && ((qk3) childAt3).a)) {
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
        ag3 ag3Var6 = gk3Var.Y0;
        if (ag3Var6 != null && (vx7Var = gk3Var.X0) != null) {
            vx7Var.a(canvas2, (gk3Var.Y0.getMeasuredHeight() / 2) + ag3Var6.getTop());
        }
        gfc gfcVar = this.z3;
        if (gfcVar == null) {
            i = ((e) gk3Var).currentAccount;
            gfc[] gfcVarArr = gfc.f;
            if (gfcVarArr[i] == null) {
                gfcVarArr[i] = new gfc(i);
            }
            gfcVar = gfcVarArr[i];
            this.z3 = gfcVar;
        }
        gfcVar.a(this);
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof ag3) && ((ag3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return gk3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        fk3 fk3Var = this.n3;
        if (fk3Var.n != null && gk3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            fk3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        gk3 gk3Var = this.B3;
        if (gk3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) gk3Var).actionBar;
            gk3Var.e1 = !aVar.y();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        fk3[] fk3VarArr;
        AnimatorSet animatorSet;
        fk3 fk3Var = this.n3;
        int K0 = fk3Var.c.K0();
        gk3 gk3Var = this.B3;
        if (K0 != -1 && fk3Var.e.E == 0 && fk3Var.c.y < 0 && fk3Var.a.getScrollState() != 1) {
            ub9 L = fk3Var.a.L(K0);
            if (L == null) {
                L = fk3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (fk3Var.s == 0 && gk3Var.x3() && fk3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                fk3Var.c.g1(K0, (int) ((top - this.o3) + gk3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            fk3Var.c.g1((fk3Var.s == 0 && gk3Var.x3()) ? 1 : 0, (int) gk3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) gk3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? hl.m : 0);
        if (gk3Var.L && !gk3Var.P) {
            i3 += hl.M(81.0f);
        }
        if (!gk3Var.P) {
            i3 += hl.M(48.0f);
        }
        this.A3 = 0;
        float o3 = gk3Var.o3(false);
        jk3 jk3Var = gk3Var.L1;
        float f = jk3Var != null ? jk3Var.getMetadata().c.a : 0.0f;
        float M = hl.M(50.0f);
        tj3 tj3Var = gk3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (tj3Var != null ? tj3Var.getUnreadOnlyBannerHeight() : 0.0f)) * o3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        jk3 jk3Var2 = gk3Var.L1;
        if (jk3Var2 != null) {
            int c = (int) jk3Var2.c(hl.S1(hl.M(14.0f), hl.M(7.0f), o3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - hl.M(Math.max(o3, f) * 5.0f);
        this.A3 -= hl.M(Math.max(o3, f) * 5.0f);
        int E2 = gk3Var.E2();
        if (M2 != this.g3 || E2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, E2);
            boolean z = gk3Var.L;
            ul4 ul4Var = fk3Var.x;
            if (z) {
                ul4Var.setPaddingTop(M2 - hl.M(81.0f));
            } else {
                ul4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof qk3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && gk3Var.getMessagesController().R1) {
            if (fk3Var.s == 0 && gk3Var.x3()) {
                this.m3 = true;
                ((e76) getLayoutManager()).g1(1, (int) gk3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (gk3Var.n2 || M2 == 0 || (fk3VarArr = gk3Var.f0) == null || fk3VarArr.length <= 1 || gk3Var.o3 || (animatorSet = gk3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ub9 ub9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            gk3 gk3Var = this.B3;
            if (!gk3Var.d1 && !gk3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                fk3 fk3Var = this.n3;
                if (action == 1 || action == 3) {
                    pw5 pw5Var = fk3Var.e;
                    if (pw5Var.E != 0) {
                        ek3 ek3Var = fk3Var.f;
                        if (ek3Var.f) {
                            ek3Var.g = true;
                            if (pw5Var.i(null, 4) != 0 && (ub9Var = fk3Var.f.e) != null) {
                                View view = ub9Var.a;
                                if (view instanceof ag3) {
                                    ag3 ag3Var = (ag3) view;
                                    long dialogId = ag3Var.getDialogId();
                                    if (ig3.C(dialogId)) {
                                        F1(false, ag3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (gd2.Y(gk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                gk3Var.J4(arrayList, lq7.v1, true, false, null);
                                            } else {
                                                i = ((e) gk3Var).currentAccount;
                                                if (qia.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    gk3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    gk3Var.J4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) gk3Var).currentAccount;
                                                    if (qia.m(i2) != 3) {
                                                        i3 = ((e) gk3Var).currentAccount;
                                                        if (qia.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            gk3Var.Q2 = !gk3Var.G3(dialog) ? 1 : 0;
                                                            gk3Var.J4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) gk3Var).currentAccount;
                                                            if (qia.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                gk3Var.J4(arrayList4, lq7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (gk3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) gk3Var).currentAccount;
                                                        gk3Var.R2 = !ef7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        gk3Var.S2 = gk3Var.R2 > 0 ? 0 : 1;
                                                        gk3Var.J4(arrayList5, lq7.o1, true, false, null);
                                                    } else {
                                                        ls7.n(wec.t0).T(dialogId, 3, 0L);
                                                        if (e31.a(gk3Var)) {
                                                            e31.z(gk3Var, 3, 0, null).j();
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
                if (fk3Var.s == 0 && ((action == 1 || action == 3) && fk3Var.w == 2 && gk3Var.x3() && ((e76) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    ag3 m3 = gk3.m3(fk3Var);
                    if (m3 != null) {
                        int M = (int) (hl.M(qia.l1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = m3.getMeasuredHeight() + (m3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - gk3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            gk3Var.g2 = true;
                            z0(0, measuredHeight, v43.h);
                            i6 = 2;
                            fk3Var.w = (byte) 2;
                        } else {
                            if (fk3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    gk3Var.g2 = true;
                                    z0(0, m3.getTop() - paddingTop, v43.h);
                                }
                                if (!gk3Var.h3) {
                                    gk3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    ji3 ji3Var = fk3Var.n;
                                    if (ji3Var != null) {
                                        ji3Var.a(true);
                                    }
                                }
                                m3.j0();
                                fk3Var.w = (byte) 1;
                                if (hl.B1()) {
                                    hl.h2(xd6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new dz1(this, (byte) 17));
                            ofFloat.setDuration(Math.max(100L, (long) jl9.x(getViewOffset(), hl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(v43.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new mn2(this, (byte) 10));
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

    @Override // sl0, ra9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(xa9 xa9Var) {
        super.setAdapter(xa9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        gk3.H4 = f;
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

    @Override // ra9
    public final boolean z1() {
        return true;
    }
}

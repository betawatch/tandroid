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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ol3 extends qm0 implements dcb {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ sl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final rl3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public ik3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public ihc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol3(sl3 sl3Var, Context context, rl3 rl3Var) {
        super(context, null);
        this.B3 = sl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = rl3Var;
        this.i3 = pl.M(200.0f);
    }

    @Override // mc9
    public final boolean D1() {
        return true;
    }

    @Override // qm0
    public final int G1() {
        return pl.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(ik3 ik3Var, float f, boolean z) {
        sl3 sl3Var;
        ViewGroup viewGroup = ik3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = ik3Var;
            return;
        }
        boolean z2 = false;
        nh3 nh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        nh3 nh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            sl3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof nh3) {
                nh3 nh3Var3 = (nh3) childAt;
                if (nh3Var3.getDialogId() == sl3Var.H3.getCurrentFragmetDialogId()) {
                    nh3Var = nh3Var3;
                }
                if (childAt.getTop() >= 0 && nh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = nh3Var3.getTop();
                    nh3Var2 = nh3Var3;
                }
            }
            i++;
        }
        if (nh3Var != null) {
            if (pl.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        nh3Var = nh3Var2;
        this.s3 = ik3Var;
        if (nh3Var != null) {
            if (ik3Var != null) {
                ik3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((dm3) ik3Var.getAdapter()).G(nh3Var.getDialogId());
                int top = (int) ((nh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    rl3 rl3Var = this.n3;
                    if (rl3Var.s == 0 && rl3Var.w == 2 && sl3Var.y3()) {
                        z2 = true;
                    }
                    int M = pl.M(mka.k1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((w86) ik3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((dm3) getAdapter()).G(nh3Var.getDialogId());
            int top2 = nh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) sl3Var.O;
            }
            if (G2 >= 0) {
                ((w86) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    @Override // mc9
    public final boolean J0(View view) {
        return !(view instanceof hj5) || view.isClickable();
    }

    public final void J1(boolean z, nh3 nh3Var) {
        mka.l1 = !mka.l1;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putBoolean("archiveHidden", mka.l1);
        edit.apply();
        sl3 sl3Var = this.B3;
        UndoView w3 = sl3Var.w3();
        if (!mka.l1) {
            w3.l(0L, 7, null, null);
            K1();
            if (!z || nh3Var == null) {
                return;
            }
            nh3Var.d0();
            nh3Var.invalidate();
            return;
        }
        if (nh3Var != null) {
            sl3Var.g2 = true;
            sl3Var.d1 = true;
            int top = (nh3Var.getTop() - getPaddingTop()) + nh3Var.getMeasuredHeight();
            if (sl3Var.L && !sl3Var.F0.g()) {
                sl3Var.S = true;
                top += pl.M(81.0f);
            }
            A0(0, top, k63.g);
            if (z) {
                sl3Var.f1 = true;
            } else {
                K1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    public final void K1() {
        byte b = mka.l1 ? (byte) 2 : (byte) 0;
        rl3 rl3Var = this.n3;
        rl3Var.w = b;
        wj3 wj3Var = rl3Var.n;
        if (wj3Var != null) {
            wj3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(sl3.H4);
        view.setTranslationX(0.0f);
        view.setAlpha(1.0f);
    }

    @Override // dcb
    public final void b(int[] iArr) {
        int paddingTop = (int) (getPaddingTop() + this.B3.O);
        iArr[0] = paddingTop;
        iArr[1] = getMeasuredHeight() + paddingTop;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    @Override // qm0, mc9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float f;
        int i;
        qz7 qz7Var;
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
        nh3 nh3Var;
        nh3 nh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        nh3 nh3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        stb stbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, pl.W1(this.p3, getMeasuredWidth(), pl.M(bs9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(wtb.v0(wtb.s9, stbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, pl.M(bs9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(pl.M(bs9.getRightPaddingSize()), 0.0f, pl.M(bs9.getRightPaddingSize()) - 1, getMeasuredHeight(), wtb.j0);
            wtb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof nh3) && childAt.getBottom() > 0) {
                    this.t3.put(((nh3) childAt).getDialogId(), childAt);
                }
            }
        }
        sl3 sl3Var = this.B3;
        float f10 = sl3Var.F ? 0.0f : sl3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        nh3 nh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof nh3) {
                nh3Var = (nh3) childAt2;
                nh3Var.setRightFragmentOpenedProgress(this.p3);
                if (pl.Q1()) {
                    nh3Var.setDialogSelected(nh3Var.getDialogId() == sl3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(nh3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(nh3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        nh3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - nh3Var.getTop()) * this.p3;
                        f8 = ((float) nh3Var.getTop()) + nh3Var.D0 < f7 ? (nh3Var.getTop() + nh3Var.D0) - f10 : f7;
                        view = childAt2;
                        float W1 = pl.W1(this.p3, nh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + nh3Var.getTop() + nh3Var.D0;
                        if (W1 > f13) {
                            f13 = W1 - f10;
                        }
                        if (this.k3 && nh3Var.k0(0, true) && (S = RecyclerView.S(nh3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (nh3Var.getDialogId() != sl3Var.H3.getCurrentFragmetDialogId()) {
                            nh3Var2 = nh3Var;
                        } else {
                            nh3Var2 = nh3Var;
                            nh3Var = nh3Var4;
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
                if (nh3Var.getDialogId() != sl3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                nh3Var = nh3Var4;
                nh3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (nh3Var2 != null) {
                    nh3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    nh3Var3 = nh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    nh3Var3 = nh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (nh3Var3 != null && nh3Var3 != nh3Var) {
                    nh3Var3.D0 = 0.0f;
                    nh3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            nh3Var4 = nh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (nh3Var4 != null) {
            ImageReceiver imageReceiver = nh3Var4.Z1;
            canvas2.save();
            this.v3 = nh3Var4.getY() + nh3Var4.D0 + imageReceiver.M0;
            nh3Var4.D0 = 0.0f;
            nh3Var4.n = 0.0f;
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
            float interpolation = k63.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = pl.T1(this.x3, this.v3, interpolation);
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
                        float f17 = (-pl.M(5.0f)) * f4;
                        RectF rectF = pl.P;
                        rectF.set((-pl.M(4.0f)) + f17, this.v3 - pl.M(1.0f), pl.M(4.0f) + f17, this.v3 + imageReceiver.O0 + pl.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(wtb.v0(wtb.Fi, stbVar));
                        canvas2.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), this.u3);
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
            float f172 = (-pl.M(5.0f)) * f4;
            RectF rectF2 = pl.P;
            rectF2.set((-pl.M(4.0f)) + f172, this.v3 - pl.M(1.0f), pl.M(4.0f) + f172, this.v3 + imageReceiver.O0 + pl.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(wtb.v0(wtb.Fi, stbVar));
            canvas2.drawRoundRect(rectF2, pl.M(4.0f), pl.M(4.0f), this.u3);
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
                if (view5 instanceof nh3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    nh3 nh3Var5 = (nh3) view5;
                    nh3Var5.k0 = false;
                    nh3Var5.y();
                    nh3Var5.k0 = true;
                    nh3Var5.setRightFragmentOpenedProgress(this.p3);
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
            paint.setColor(wtb.v0(wtb.d6, stbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof nh3) && ((nh3) childAt3).r) || ((childAt3 instanceof cm3) && ((cm3) childAt3).a)) {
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
        nh3 nh3Var6 = sl3Var.Y0;
        if (nh3Var6 != null && (qz7Var = sl3Var.X0) != null) {
            qz7Var.a(canvas2, (sl3Var.Y0.getMeasuredHeight() / 2) + nh3Var6.getTop());
        }
        ihc ihcVar = this.z3;
        if (ihcVar == null) {
            i = ((e) sl3Var).currentAccount;
            ihc[] ihcVarArr = ihc.f;
            if (ihcVarArr[i] == null) {
                ihcVarArr[i] = new ihc(i);
            }
            ihcVar = ihcVarArr[i];
            this.z3 = ihcVar;
        }
        ihcVar.a(this);
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= getPaddingTop() + this.B3.O) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // qm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof nh3) && ((nh3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return sl3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        rl3 rl3Var = this.n3;
        if (rl3Var.n != null && sl3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            rl3Var.n.c(canvas, true);
            if (paddingTop != 0) {
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.W1) {
            return false;
        }
        sl3 sl3Var = this.B3;
        if (sl3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) sl3Var).actionBar;
            sl3Var.e1 = !aVar.B();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.o3 = getPaddingTop();
        this.B3.A3 = 0.0f;
        this.n3.getClass();
    }

    @Override // qm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        rl3[] rl3VarArr;
        AnimatorSet animatorSet;
        rl3 rl3Var = this.n3;
        int K0 = rl3Var.c.K0();
        sl3 sl3Var = this.B3;
        if (K0 != -1 && rl3Var.e.E == 0 && rl3Var.c.y < 0 && rl3Var.a.getScrollState() != 1) {
            pd9 L = rl3Var.a.L(K0);
            if (L == null) {
                L = rl3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (rl3Var.s == 0 && sl3Var.y3() && rl3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                rl3Var.c.g1(K0, (int) ((top - this.o3) + sl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            rl3Var.c.g1((rl3Var.s == 0 && sl3Var.y3()) ? 1 : 0, (int) sl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) sl3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? pl.m : 0);
        if (sl3Var.L && !sl3Var.P) {
            i3 += pl.M(81.0f);
        }
        if (!sl3Var.P) {
            i3 += pl.M(48.0f);
        }
        this.A3 = 0;
        float p3 = sl3Var.p3(false);
        vl3 vl3Var = sl3Var.L1;
        float f = vl3Var != null ? vl3Var.getMetadata().c.a : 0.0f;
        float M = pl.M(50.0f);
        gl3 gl3Var = sl3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (gl3Var != null ? gl3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        vl3 vl3Var2 = sl3Var.L1;
        if (vl3Var2 != null) {
            int c = (int) vl3Var2.c(pl.T1(pl.M(14.0f), pl.M(7.0f), p3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - pl.M(Math.max(p3, f) * 5.0f);
        this.A3 -= pl.M(Math.max(p3, f) * 5.0f);
        int F2 = sl3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = sl3Var.L;
            mn4 mn4Var = rl3Var.x;
            if (z) {
                mn4Var.setPaddingTop(M2 - pl.M(81.0f));
            } else {
                mn4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof cm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && sl3Var.getMessagesController().T1) {
            if (rl3Var.s == 0 && sl3Var.y3()) {
                this.m3 = true;
                ((w86) getLayoutManager()).g1(1, (int) sl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (sl3Var.n2 || M2 == 0 || (rl3VarArr = sl3Var.f0) == null || rl3VarArr.length <= 1 || sl3Var.o3 || (animatorSet = sl3Var.i3) == null) {
            return;
        }
        animatorSet.isRunning();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd9 pd9Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!this.W1) {
            sl3 sl3Var = this.B3;
            if (!sl3Var.d1 && !sl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                rl3 rl3Var = this.n3;
                if (action == 1 || action == 3) {
                    jy5 jy5Var = rl3Var.e;
                    if (jy5Var.E != 0) {
                        ql3 ql3Var = rl3Var.f;
                        if (ql3Var.f) {
                            ql3Var.g = true;
                            if (jy5Var.i(null, 4) != 0 && (pd9Var = rl3Var.f.e) != null) {
                                View view = pd9Var.a;
                                if (view instanceof nh3) {
                                    nh3 nh3Var = (nh3) view;
                                    long dialogId = nh3Var.getDialogId();
                                    if (vh3.C(dialogId)) {
                                        J1(false, nh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
                                        if (dialog != null) {
                                            if (oe2.Y(sl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                sl3Var.K4(arrayList, es7.v1, true, false, null);
                                            } else {
                                                i = ((e) sl3Var).currentAccount;
                                                if (mka.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    sl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    sl3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) sl3Var).currentAccount;
                                                    if (mka.m(i2) != 3) {
                                                        i3 = ((e) sl3Var).currentAccount;
                                                        if (mka.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            sl3Var.Q2 = !sl3Var.H3(dialog) ? 1 : 0;
                                                            sl3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) sl3Var).currentAccount;
                                                            if (mka.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                sl3Var.K4(arrayList4, es7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (sl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) sl3Var).currentAccount;
                                                        sl3Var.R2 = !ah7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        sl3Var.S2 = sl3Var.R2 > 0 ? 0 : 1;
                                                        sl3Var.K4(arrayList5, es7.o1, true, false, null);
                                                    } else {
                                                        fu7.n(ygc.t0).T(dialogId, 3, 0L);
                                                        if (c41.a(sl3Var)) {
                                                            c41.z(sl3Var, 3, 0, null).j();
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
                if (rl3Var.s == 0 && ((action == 1 || action == 3) && rl3Var.w == 2 && sl3Var.y3() && ((w86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    nh3 n3 = sl3.n3(rl3Var);
                    if (n3 != null) {
                        int M = (int) (pl.M(mka.k1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - sl3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            sl3Var.g2 = true;
                            A0(0, measuredHeight, k63.h);
                            i6 = 2;
                            rl3Var.w = (byte) 2;
                        } else {
                            if (rl3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    sl3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, k63.h);
                                }
                                if (!sl3Var.h3) {
                                    sl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    wj3 wj3Var = rl3Var.n;
                                    if (wj3Var != null) {
                                        wj3Var.a(true);
                                    }
                                }
                                n3.j0();
                                rl3Var.w = (byte) 1;
                                if (pl.C1()) {
                                    pl.i2(qf6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new ht1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, (long) ep9.w(getViewOffset(), pl.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(k63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new fi2(this, (byte) 12));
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

    @Override // qm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m3) {
            return;
        }
        super.requestLayout();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(sc9 sc9Var) {
        super.setAdapter(sc9Var);
        this.l3 = true;
    }

    public void setOpenRightFragmentProgress(float f) {
        this.p3 = f;
        invalidate();
    }

    public void setViewsOffset(float f) {
        View m;
        sl3.H4 = f;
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

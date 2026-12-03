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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nl3 extends pm0 implements dcb {
    public static final /* synthetic */ int C3 = 0;
    public int A3;
    public final /* synthetic */ rl3 B3;
    public boolean k3;
    public boolean l3;
    public boolean m3;
    public final ql3 n3;
    public int o3;
    public float p3;
    public final Paint q3;
    public final RectF r3;
    public hk3 s3;
    public LongSparseArray t3;
    public Paint u3;
    public float v3;
    public float w3;
    public float x3;
    public boolean y3;
    public ihc z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl3(rl3 rl3Var, Context context, ql3 ql3Var) {
        super(context, null);
        this.B3 = rl3Var;
        this.l3 = true;
        this.q3 = new Paint();
        this.r3 = new RectF();
        this.w3 = 1.0f;
        this.n3 = ql3Var;
        this.i3 = ol.M(200.0f);
    }

    @Override // mc9
    public final boolean D1() {
        return true;
    }

    @Override // pm0
    public final int G1() {
        return ol.M(48.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r4.getTop() - getPaddingTop()) > ((getMeasuredHeight() - getPaddingTop()) / 2.0f)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I1(hk3 hk3Var, float f, boolean z) {
        rl3 rl3Var;
        ViewGroup viewGroup = hk3Var == null ? this.s3 : this;
        if (viewGroup == null) {
            this.s3 = hk3Var;
            return;
        }
        boolean z2 = false;
        mh3 mh3Var = null;
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        mh3 mh3Var2 = null;
        while (true) {
            int childCount = viewGroup.getChildCount();
            rl3Var = this.B3;
            if (i >= childCount) {
                break;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof mh3) {
                mh3 mh3Var3 = (mh3) childAt;
                if (mh3Var3.getDialogId() == rl3Var.H3.getCurrentFragmetDialogId()) {
                    mh3Var = mh3Var3;
                }
                if (childAt.getTop() >= 0 && mh3Var3.getDialogId() != 0 && childAt.getTop() < i2) {
                    i2 = mh3Var3.getTop();
                    mh3Var2 = mh3Var3;
                }
            }
            i++;
        }
        if (mh3Var != null) {
            if (ol.M(70.0f) * getAdapter().b() > getMeasuredHeight()) {
            }
        }
        mh3Var = mh3Var2;
        this.s3 = hk3Var;
        if (mh3Var != null) {
            if (hk3Var != null) {
                hk3Var.setPadding(getPaddingLeft(), this.g3, getPaddingLeft(), getPaddingBottom());
                int G = ((cm3) hk3Var.getAdapter()).G(mh3Var.getDialogId());
                int top = (int) ((mh3Var.getTop() - viewGroup.getPaddingTop()) + f);
                if (G >= 0) {
                    ql3 ql3Var = this.n3;
                    if (ql3Var.s == 0 && ql3Var.w == 2 && rl3Var.y3()) {
                        z2 = true;
                    }
                    int M = ol.M(mka.k1 ? 76.0f : 70.0f);
                    int paddingTop = ((getPaddingTop() + top) - (G * M)) - G;
                    if (z2) {
                        paddingTop += M;
                    }
                    int paddingTop2 = getPaddingTop();
                    if (paddingTop > paddingTop2) {
                        top = (top + paddingTop2) - paddingTop;
                    }
                    ((v86) hk3Var.getLayoutManager()).g1(G, top);
                }
            }
            int G2 = ((cm3) getAdapter()).G(mh3Var.getDialogId());
            int top2 = mh3Var.getTop() - viewGroup.getPaddingTop();
            if (z) {
                top2 -= (int) rl3Var.O;
            }
            if (G2 >= 0) {
                ((v86) getLayoutManager()).g1(G2, top2);
            }
        }
    }

    @Override // mc9
    public final boolean J0(View view) {
        return !(view instanceof gj5) || view.isClickable();
    }

    public final void J1(boolean z, mh3 mh3Var) {
        mka.l1 = !mka.l1;
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putBoolean("archiveHidden", mka.l1);
        edit.apply();
        rl3 rl3Var = this.B3;
        UndoView w3 = rl3Var.w3();
        if (!mka.l1) {
            w3.l(0L, 7, null, null);
            K1();
            if (!z || mh3Var == null) {
                return;
            }
            mh3Var.d0();
            mh3Var.invalidate();
            return;
        }
        if (mh3Var != null) {
            rl3Var.g2 = true;
            rl3Var.d1 = true;
            int top = (mh3Var.getTop() - getPaddingTop()) + mh3Var.getMeasuredHeight();
            if (rl3Var.L && !rl3Var.F0.g()) {
                rl3Var.S = true;
                top += ol.M(81.0f);
            }
            A0(0, top, j63.g);
            if (z) {
                rl3Var.f1 = true;
            } else {
                K1();
            }
        }
        w3.l(0L, 6, null, null);
    }

    public final void K1() {
        byte b = mka.l1 ? (byte) 2 : (byte) 0;
        ql3 ql3Var = this.n3;
        ql3Var.w = b;
        vj3 vj3Var = ql3Var.n;
        if (vj3Var != null) {
            vj3Var.X = b != 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        view.setTranslationY(rl3.H4);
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
    @Override // pm0, mc9, android.view.ViewGroup, android.view.View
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
        mh3 mh3Var;
        mh3 mh3Var2;
        int i4;
        int i5;
        int i6;
        float f6;
        int i7;
        View view2;
        mh3 mh3Var3;
        float f7;
        float f8;
        int S;
        Canvas canvas2 = canvas;
        canvas2.save();
        float f9 = this.p3;
        stb stbVar = this.o2;
        Paint paint4 = this.q3;
        if (f9 > 0.0f) {
            canvas2.clipRect(0, 0, ol.V1(this.p3, getMeasuredWidth(), ol.M(bs9.getRightPaddingSize())), getMeasuredHeight());
            paint4.setColor(xtb.v0(xtb.s9, stbVar));
            paint4.setAlpha((int) (paint4.getAlpha() * this.p3));
            canvas2.drawRect(0.0f, 0.0f, ol.M(bs9.getRightPaddingSize()), getMeasuredHeight(), paint4);
            paint = paint4;
            int alpha = xtb.j0.getAlpha();
            xtb.j0.setAlpha((int) (this.p3 * alpha));
            canvas2 = canvas;
            canvas2.drawRect(ol.M(bs9.getRightPaddingSize()), 0.0f, ol.M(bs9.getRightPaddingSize()) - 1, getMeasuredHeight(), xtb.j0);
            xtb.j0.setAlpha(alpha);
        } else {
            paint = paint4;
        }
        if (this.s3 != null) {
            if (this.t3 == null) {
                this.t3 = new LongSparseArray();
            }
            for (int i8 = 0; i8 < this.s3.getChildCount(); i8++) {
                View childAt = this.s3.getChildAt(i8);
                if ((childAt instanceof mh3) && childAt.getBottom() > 0) {
                    this.t3.put(((mh3) childAt).getDialogId(), childAt);
                }
            }
        }
        rl3 rl3Var = this.B3;
        float f10 = rl3Var.F ? 0.0f : rl3Var.O;
        float f11 = 2.1474836E9f;
        int i9 = TLObject.FLAG_31;
        int i10 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i11 = 0;
        float f12 = 2.1474836E9f;
        mh3 mh3Var4 = null;
        float f13 = -2.1474836E9f;
        while (i11 < getChildCount()) {
            View childAt2 = getChildAt(i11);
            if (childAt2 instanceof mh3) {
                mh3Var = (mh3) childAt2;
                mh3Var.setRightFragmentOpenedProgress(this.p3);
                if (ol.P1()) {
                    mh3Var.setDialogSelected(mh3Var.getDialogId() == rl3Var.r2.a);
                }
                LongSparseArray longSparseArray2 = this.t3;
                if (longSparseArray2 == null || this.s3 == null) {
                    view = childAt2;
                    f7 = f12;
                } else {
                    View view3 = (View) longSparseArray2.get(mh3Var.getDialogId());
                    f7 = f12;
                    this.t3.delete(mh3Var.getDialogId());
                    if (view3 != null) {
                        this.s3.getClass();
                        int T = RecyclerView.T(view3);
                        if (T > i9) {
                            i9 = T;
                        }
                        if (T < i10) {
                            i10 = T;
                        }
                        mh3Var.D0 = ((getPaddingTop() + (view3.getTop() - this.s3.getPaddingTop())) - mh3Var.getTop()) * this.p3;
                        f8 = ((float) mh3Var.getTop()) + mh3Var.D0 < f7 ? (mh3Var.getTop() + mh3Var.D0) - f10 : f7;
                        view = childAt2;
                        float V1 = ol.V1(this.p3, mh3Var.getMeasuredHeight(), view3.getMeasuredHeight()) + mh3Var.getTop() + mh3Var.D0;
                        if (V1 > f13) {
                            f13 = V1 - f10;
                        }
                        if (this.k3 && mh3Var.k0(0, true) && (S = RecyclerView.S(mh3Var)) >= 0) {
                            getAdapter().g(S);
                        }
                        i2 = i9;
                        i3 = i10;
                        f5 = f8;
                        if (mh3Var.getDialogId() != rl3Var.H3.getCurrentFragmetDialogId()) {
                            mh3Var2 = mh3Var;
                        } else {
                            mh3Var2 = mh3Var;
                            mh3Var = mh3Var4;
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
                if (mh3Var.getDialogId() != rl3Var.H3.getCurrentFragmetDialogId()) {
                }
            } else {
                view = childAt2;
                f5 = f12;
                i2 = i9;
                i3 = i10;
                mh3Var = mh3Var4;
                mh3Var2 = null;
            }
            if (this.s3 != null) {
                int save = canvas2.save();
                canvas2.translate(view.getX(), view.getY());
                if (mh3Var2 != null) {
                    mh3Var2.n = -f10;
                    i4 = i11;
                    i5 = i2;
                    f6 = f5;
                    view2 = view;
                    i7 = save;
                    i6 = i3;
                    mh3Var3 = mh3Var2;
                } else {
                    i4 = i11;
                    f6 = f5;
                    i7 = save;
                    i5 = i2;
                    view2 = view;
                    i6 = i3;
                    mh3Var3 = mh3Var2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight(), (int) ((1.0f - this.p3) * 255.0f), 31);
                }
                view2.draw(canvas2);
                if (mh3Var3 != null && mh3Var3 != mh3Var) {
                    mh3Var3.D0 = 0.0f;
                    mh3Var3.n = 0.0f;
                }
                canvas2.restoreToCount(i7);
            } else {
                i4 = i11;
                i5 = i2;
                i6 = i3;
                f6 = f5;
            }
            i11 = i4 + 1;
            mh3Var4 = mh3Var;
            i10 = i6;
            f12 = f6;
            i9 = i5;
        }
        if (mh3Var4 != null) {
            ImageReceiver imageReceiver = mh3Var4.Z1;
            canvas2.save();
            this.v3 = mh3Var4.getY() + mh3Var4.D0 + imageReceiver.M0;
            mh3Var4.D0 = 0.0f;
            mh3Var4.n = 0.0f;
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
            float interpolation = j63.f.getInterpolation(this.w3);
            if (interpolation != f2) {
                float f16 = this.x3;
                if (f16 != -2.1474836E9f) {
                    if (Math.abs(f16 - this.v3) < getMeasuredHeight() * 0.4f) {
                        this.v3 = ol.S1(this.x3, this.v3, interpolation);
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
                        float f17 = (-ol.M(5.0f)) * f4;
                        RectF rectF = ol.P;
                        rectF.set((-ol.M(4.0f)) + f17, this.v3 - ol.M(1.0f), ol.M(4.0f) + f17, this.v3 + imageReceiver.O0 + ol.M(1.0f));
                        paint3 = this.u3;
                        if (paint3 == null) {
                            paint3 = new Paint(1);
                            this.u3 = paint3;
                        }
                        paint3.setColor(xtb.v0(xtb.Fi, stbVar));
                        canvas2.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), this.u3);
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
            float f172 = (-ol.M(5.0f)) * f4;
            RectF rectF2 = ol.P;
            rectF2.set((-ol.M(4.0f)) + f172, this.v3 - ol.M(1.0f), ol.M(4.0f) + f172, this.v3 + imageReceiver.O0 + ol.M(1.0f));
            paint3 = this.u3;
            if (paint3 == null) {
            }
            paint3.setColor(xtb.v0(xtb.Fi, stbVar));
            canvas2.drawRoundRect(rectF2, ol.M(4.0f), ol.M(4.0f), this.u3);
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
                if (view5 instanceof mh3) {
                    this.s3.getClass();
                    int T3 = RecyclerView.T(view5);
                    mh3 mh3Var5 = (mh3) view5;
                    mh3Var5.k0 = false;
                    mh3Var5.y();
                    mh3Var5.k0 = true;
                    mh3Var5.setRightFragmentOpenedProgress(this.p3);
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
            paint.setColor(xtb.v0(xtb.d6, stbVar));
            int i14 = 0;
            while (i14 < getChildCount()) {
                View childAt3 = getChildAt(i14);
                if (((childAt3 instanceof mh3) && ((mh3) childAt3).r) || ((childAt3 instanceof bm3) && ((bm3) childAt3).a)) {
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
        mh3 mh3Var6 = rl3Var.Y0;
        if (mh3Var6 != null && (qz7Var = rl3Var.X0) != null) {
            qz7Var.a(canvas2, (rl3Var.Y0.getMeasuredHeight() / 2) + mh3Var6.getTop());
        }
        ihc ihcVar = this.z3;
        if (ihcVar == null) {
            i = ((e) rl3Var).currentAccount;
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

    @Override // pm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (getItemAnimator() != null && getItemAnimator().k() && (view instanceof mh3) && ((mh3) view).r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public float getViewOffset() {
        return rl3.H4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        ql3 ql3Var = this.n3;
        if (ql3Var.n != null && rl3.H4 != 0.0f) {
            int paddingTop = getPaddingTop();
            if (paddingTop != 0) {
                canvas.save();
                canvas.translate(0.0f, paddingTop);
            }
            ql3Var.n.c(canvas, true);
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
        rl3 rl3Var = this.B3;
        if (rl3Var.d1 || this.n3.y.k()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            aVar = ((e) rl3Var).actionBar;
            rl3Var.e1 = !aVar.B();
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

    @Override // pm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        ql3[] ql3VarArr;
        AnimatorSet animatorSet;
        ql3 ql3Var = this.n3;
        int K0 = ql3Var.c.K0();
        rl3 rl3Var = this.B3;
        if (K0 != -1 && ql3Var.e.E == 0 && ql3Var.c.y < 0 && ql3Var.a.getScrollState() != 1) {
            pd9 L = ql3Var.a.L(K0);
            if (L == null) {
                L = ql3Var.a.M(K0, false);
            }
            if (L != null) {
                int top = L.a.getTop();
                if (ql3Var.s == 0 && rl3Var.y3() && ql3Var.w == 2) {
                    K0 = Math.max(1, K0);
                }
                this.m3 = true;
                ql3Var.c.g1(K0, (int) ((top - this.o3) + rl3Var.A3 + 0.0f));
                this.m3 = false;
            }
        } else if (K0 == -1 && this.l3) {
            ql3Var.c.g1((ql3Var.s == 0 && rl3Var.y3()) ? 1 : 0, (int) rl3Var.O);
        }
        this.m3 = true;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        aVar = ((e) rl3Var).actionBar;
        int i3 = currentActionBarHeight + (aVar.getOccupyStatusBar() ? ol.m : 0);
        if (rl3Var.L && !rl3Var.P) {
            i3 += ol.M(81.0f);
        }
        if (!rl3Var.P) {
            i3 += ol.M(48.0f);
        }
        this.A3 = 0;
        float p3 = rl3Var.p3(false);
        ul3 ul3Var = rl3Var.L1;
        float f = ul3Var != null ? ul3Var.getMetadata().c.a : 0.0f;
        float M = ol.M(50.0f);
        fl3 fl3Var = rl3Var.A0;
        int unreadOnlyBannerHeight = (int) ((M + (fl3Var != null ? fl3Var.getUnreadOnlyBannerHeight() : 0.0f)) * p3);
        int i4 = i3 + unreadOnlyBannerHeight;
        this.A3 += unreadOnlyBannerHeight;
        ul3 ul3Var2 = rl3Var.L1;
        if (ul3Var2 != null) {
            int c = (int) ul3Var2.c(ol.S1(ol.M(14.0f), ol.M(7.0f), p3));
            i4 += c;
            this.A3 += c;
        }
        int M2 = i4 - ol.M(Math.max(p3, f) * 5.0f);
        this.A3 -= ol.M(Math.max(p3, f) * 5.0f);
        int F2 = rl3Var.F2();
        if (M2 != this.g3 || F2 != getPaddingBottom()) {
            setTopGlowOffset(M2);
            setPadding(0, M2, 0, F2);
            boolean z = rl3Var.L;
            ln4 ln4Var = ql3Var.x;
            if (z) {
                ln4Var.setPaddingTop(M2 - ol.M(81.0f));
            } else {
                ln4Var.setPaddingTop(M2);
            }
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                if (getChildAt(i5) instanceof bm3) {
                    getChildAt(i5).requestLayout();
                }
            }
        }
        this.m3 = false;
        if (this.l3 && rl3Var.getMessagesController().R1) {
            if (ql3Var.s == 0 && rl3Var.y3()) {
                this.m3 = true;
                ((v86) getLayoutManager()).g1(1, (int) rl3Var.O);
                this.m3 = false;
            }
            this.l3 = false;
        }
        super.onMeasure(i, i2);
        if (rl3Var.n2 || M2 == 0 || (ql3VarArr = rl3Var.f0) == null || ql3VarArr.length <= 1 || rl3Var.o3 || (animatorSet = rl3Var.i3) == null) {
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
            rl3 rl3Var = this.B3;
            if (!rl3Var.d1 && !rl3Var.E) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    setOverScrollMode(0);
                }
                ql3 ql3Var = this.n3;
                if (action == 1 || action == 3) {
                    iy5 iy5Var = ql3Var.e;
                    if (iy5Var.E != 0) {
                        pl3 pl3Var = ql3Var.f;
                        if (pl3Var.f) {
                            pl3Var.g = true;
                            if (iy5Var.i(null, 4) != 0 && (pd9Var = ql3Var.f.e) != null) {
                                View view = pd9Var.a;
                                if (view instanceof mh3) {
                                    mh3 mh3Var = (mh3) view;
                                    long dialogId = mh3Var.getDialogId();
                                    if (uh3.C(dialogId)) {
                                        J1(false, mh3Var);
                                    } else {
                                        TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().R.f(dialogId);
                                        if (dialog != null) {
                                            if (ne2.Y(rl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(Long.valueOf(dialogId));
                                                rl3Var.K4(arrayList, es7.v1, true, false, null);
                                            } else {
                                                i = ((e) rl3Var).currentAccount;
                                                if (mka.m(i) == 1) {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(Long.valueOf(dialogId));
                                                    rl3Var.P2 = (dialog.unread_count > 0 || dialog.unread_mark) ? 1 : 0;
                                                    rl3Var.K4(arrayList2, 101, true, false, null);
                                                } else {
                                                    i2 = ((e) rl3Var).currentAccount;
                                                    if (mka.m(i2) != 3) {
                                                        i3 = ((e) rl3Var).currentAccount;
                                                        if (mka.m(i3) == 0) {
                                                            ArrayList arrayList3 = new ArrayList();
                                                            arrayList3.add(Long.valueOf(dialogId));
                                                            rl3Var.Q2 = !rl3Var.H3(dialog) ? 1 : 0;
                                                            rl3Var.K4(arrayList3, 100, true, false, null);
                                                        } else {
                                                            i4 = ((e) rl3Var).currentAccount;
                                                            if (mka.m(i4) == 4) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                arrayList4.add(Long.valueOf(dialogId));
                                                                rl3Var.K4(arrayList4, es7.m1, true, false, null);
                                                            }
                                                        }
                                                    } else if (rl3Var.getMessagesController().p2(dialogId, 0L, null)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        arrayList5.add(Long.valueOf(dialogId));
                                                        i5 = ((e) rl3Var).currentAccount;
                                                        rl3Var.R2 = !zg7.s1(i5).p2(dialogId, 0L, null) ? 1 : 0;
                                                        rl3Var.S2 = rl3Var.R2 > 0 ? 0 : 1;
                                                        rl3Var.K4(arrayList5, es7.o1, true, false, null);
                                                    } else {
                                                        fu7.n(ygc.t0).T(dialogId, 3, 0L);
                                                        if (b41.a(rl3Var)) {
                                                            b41.z(rl3Var, 3, 0, null).j();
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
                if (ql3Var.s == 0 && ((action == 1 || action == 3) && ql3Var.w == 2 && rl3Var.y3() && ((v86) getLayoutManager()).K0() == 0)) {
                    int paddingTop = getPaddingTop();
                    mh3 n3 = rl3.n3(ql3Var);
                    if (n3 != null) {
                        int M = (int) (ol.M(mka.k1 ? 76.0f : 70.0f) * 0.85f);
                        int measuredHeight = n3.getMeasuredHeight() + (n3.getTop() - paddingTop);
                        long currentTimeMillis = System.currentTimeMillis() - rl3Var.f3;
                        if (measuredHeight < M || currentTimeMillis < 200) {
                            rl3Var.g2 = true;
                            A0(0, measuredHeight, j63.h);
                            i6 = 2;
                            ql3Var.w = (byte) 2;
                        } else {
                            if (ql3Var.w != 1) {
                                if (getViewOffset() == 0.0f) {
                                    rl3Var.g2 = true;
                                    A0(0, n3.getTop() - paddingTop, j63.h);
                                }
                                if (!rl3Var.h3) {
                                    rl3Var.h3 = true;
                                    try {
                                        performHapticFeedback(3, 2);
                                    } catch (Exception unused) {
                                    }
                                    vj3 vj3Var = ql3Var.n;
                                    if (vj3Var != null) {
                                        vj3Var.a(true);
                                    }
                                }
                                n3.j0();
                                ql3Var.w = (byte) 1;
                                if (ol.B1()) {
                                    ol.h2(pf6.M0(2131754919, null));
                                }
                            }
                            i6 = 2;
                        }
                        if (getViewOffset() != 0.0f) {
                            float[] fArr = new float[i6];
                            fArr[0] = getViewOffset();
                            fArr[1] = 0.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                            ofFloat.addUpdateListener(new gt1(this, (byte) 20));
                            ofFloat.setDuration(Math.max(100L, (long) dn9.x(getViewOffset(), ol.M(72.0f), 120.0f, 350.0f)));
                            ofFloat.setInterpolator(j63.h);
                            setScrollEnabled(false);
                            ofFloat.addListener(new ei2(this, (byte) 12));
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

    @Override // pm0, mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
        rl3.H4 = f;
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

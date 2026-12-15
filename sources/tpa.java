// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tpa extends gsa {
    public final /* synthetic */ qsa A3;
    public float w3;
    public float x3;
    public final /* synthetic */ qpa y3;
    public final /* synthetic */ rpa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpa(qsa qsaVar, Context context, yxb yxbVar, qpa qpaVar, rpa rpaVar) {
        super(context, yxbVar);
        this.A3 = qsaVar;
        this.y3 = qpaVar;
        this.z3 = rpaVar;
    }

    @Override // gsa
    public final void G1(tsa tsaVar) {
        int messageId = tsaVar.getMessageId();
        qpa qpaVar = this.y3;
        if (messageId != qpaVar.J || !tsaVar.c.B()) {
            tsaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!qpaVar.K) {
            qpaVar.L = 0.0f;
            qpaVar.K = true;
        }
        float f = qpaVar.L;
        tsaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // gsa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // gsa
    public final boolean I1() {
        return qsa.m0(this.A3.s1);
    }

    @Override // gsa
    public final boolean J1() {
        return this == this.y3.h;
    }

    public final View K1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            bg4.g(e, true);
            return null;
        }
    }

    @Override // dg9
    public final Integer c1(int i) {
        ig9 adapter = getAdapter();
        bra braVar = this.A3.T;
        if (adapter == braVar && braVar.e > 0 && i == braVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override // gsa, dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        ig9 adapter = getAdapter();
        qsa qsaVar = this.A3;
        e eVar = qsaVar.y1;
        yqa yqaVar = qsaVar.f0;
        jpa jpaVar = qsaVar.h0;
        qpa qpaVar = this.y3;
        if ((adapter == jpaVar || getAdapter() == yqaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (qsaVar.r1) {
                if (qsaVar.s1 == (getAdapter() == yqaVar ? 8 : 9) && qpaVar.n.getChildCount() > 0 && (childAt2 = qpaVar.n.getChildAt(0)) != null) {
                    qpaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(qsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != yqaVar && getMeasuredWidth() > bm.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(cyb.u0(cyb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(hi6.M0(qsaVar.n0() ? eVar != null && bf2.V(eVar.getMessagesController().M0(Long.valueOf(-qsaVar.m1))) ? 2131746275 : 2131746271 : 2131746270, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                ps9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qpaVar.K) {
            float f = qpaVar.L + 0.010666667f;
            qpaVar.L = f;
            if (f >= 1.0f) {
                qpaVar.L = 0.0f;
                qpaVar.K = false;
                qpaVar.J = 0;
            }
            invalidate();
        }
        olc olcVar = this.t3;
        if (olcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            olc[] olcVarArr = olc.f;
            if (olcVarArr[currentAccount] == null) {
                olcVarArr[currentAccount] = new olc(currentAccount);
            }
            olcVar = olcVarArr[currentAccount];
            this.t3 = olcVar;
        }
        olcVar.a(this);
        if (qsaVar.r1) {
            return;
        }
        qsaVar.s1 = -1;
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.A3.y1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.w3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.x3 - this.w3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.x3 = this.w3;
            }
        }
        return true;
    }

    @Override // gsa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // gsa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // gsa
    public final int getColumnsCount() {
        qsa qsaVar = this.A3;
        boolean m0 = qsa.m0(qsaVar.s1);
        int[] iArr = qsaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // gsa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // gsa
    public final lf9 getMovingAdapter() {
        qsa qsaVar = this.A3;
        return qsa.m0(qsaVar.s1) ? qsaVar.A1(qsaVar.s1) : qsaVar.K;
    }

    @Override // gsa
    public final lf9 getSupportingAdapter() {
        qsa qsaVar = this.A3;
        return qsa.m0(qsaVar.s1) ? qsaVar.B1(qsaVar.s1) : qsaVar.L;
    }

    @Override // gsa
    public final jra getSupportingListView() {
        return this.y3.n;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qpa qpaVar = this.y3;
        this.A3.A(qpaVar, qpaVar.h, this.z3);
        if (qpaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        qsa qsaVar = this.A3;
        if (z && qsaVar.getSelectedTab() == 11 && (eVar = qsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        qsaVar.D();
        ig9 adapter = getAdapter();
        zra zraVar = qsaVar.Q;
        if (adapter == zraVar) {
            ArrayList arrayList = zraVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            lj7.s1(zraVar.d).i(arrayList, zraVar.s.m1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0033, code lost:
    
        if (r2.performAccessibilityAction(r4, r5) != false) goto L26;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        try {
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (i == 4096) {
            View K1 = K1();
            if (K1 != null && K1.canScrollVertically(1) && K1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View K12 = K1();
                if (K12 != null) {
                    if (K12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }
}

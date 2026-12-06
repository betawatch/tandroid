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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tna extends eqa {
    public final /* synthetic */ oqa A3;
    public float w3;
    public float x3;
    public final /* synthetic */ qna y3;
    public final /* synthetic */ rna z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tna(oqa oqaVar, Context context, nvb nvbVar, qna qnaVar, rna rnaVar) {
        super(context, nvbVar);
        this.A3 = oqaVar;
        this.y3 = qnaVar;
        this.z3 = rnaVar;
    }

    @Override // eqa
    public final void G1(sqa sqaVar) {
        int messageId = sqaVar.getMessageId();
        qna qnaVar = this.y3;
        if (messageId != qnaVar.J || !sqaVar.c.B()) {
            sqaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!qnaVar.K) {
            qnaVar.L = 0.0f;
            qnaVar.K = true;
        }
        float f = qnaVar.L;
        sqaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // eqa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // eqa
    public final boolean I1() {
        return oqa.m0(this.A3.s1);
    }

    @Override // eqa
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
            if4.g(e, true);
            return null;
        }
    }

    @Override // ce9
    public final Integer b1(int i) {
        ie9 adapter = getAdapter();
        apa apaVar = this.A3.T;
        if (adapter == apaVar && apaVar.e > 0 && i == apaVar.d.size() - 1) {
            return 0;
        }
        return super.b1(i);
    }

    @Override // eqa, ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        ie9 adapter = getAdapter();
        oqa oqaVar = this.A3;
        e eVar = oqaVar.y1;
        yoa yoaVar = oqaVar.f0;
        jna jnaVar = oqaVar.h0;
        qna qnaVar = this.y3;
        if ((adapter == jnaVar || getAdapter() == yoaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (oqaVar.r1) {
                if (oqaVar.s1 == (getAdapter() == yoaVar ? 8 : 9) && qnaVar.n.getChildCount() > 0 && (childAt2 = qnaVar.n.getChildAt(0)) != null) {
                    qnaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = ul.W1(oqaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != yoaVar && getMeasuredWidth() > ul.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(ul.M(14.0f));
                }
                this.p3.setColor(svb.w0(svb.z6, this.o2));
                int measuredWidth = getMeasuredWidth() - ul.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(fg6.M0(oqaVar.n0() ? eVar != null && se2.V(eVar.getMessagesController().M0(Long.valueOf(-oqaVar.m1))) ? 2131746308 : 2131746304 : 2131746303, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                to9.n(this.q3.getHeight() + ul.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qnaVar.K) {
            float f = qnaVar.L + 0.010666667f;
            qnaVar.L = f;
            if (f >= 1.0f) {
                qnaVar.L = 0.0f;
                qnaVar.K = false;
                qnaVar.J = 0;
            }
            invalidate();
        }
        ejc ejcVar = this.t3;
        if (ejcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ejc[] ejcVarArr = ejc.f;
            if (ejcVarArr[currentAccount] == null) {
                ejcVarArr[currentAccount] = new ejc(currentAccount);
            }
            ejcVar = ejcVarArr[currentAccount];
            this.t3 = ejcVar;
        }
        ejcVar.a(this);
        if (oqaVar.r1) {
            return;
        }
        oqaVar.s1 = -1;
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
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

    @Override // eqa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // eqa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // eqa
    public final int getColumnsCount() {
        oqa oqaVar = this.A3;
        boolean m0 = oqa.m0(oqaVar.s1);
        int[] iArr = oqaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // eqa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // eqa
    public final kd9 getMovingAdapter() {
        oqa oqaVar = this.A3;
        return oqa.m0(oqaVar.s1) ? oqaVar.A1(oqaVar.s1) : oqaVar.K;
    }

    @Override // eqa
    public final kd9 getSupportingAdapter() {
        oqa oqaVar = this.A3;
        return oqa.m0(oqaVar.s1) ? oqaVar.B1(oqaVar.s1) : oqaVar.L;
    }

    @Override // eqa
    public final ipa getSupportingListView() {
        return this.y3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        oqa oqaVar = this.A3;
        if (z && oqaVar.getSelectedTab() == 11 && (eVar = oqaVar.y1) != null) {
            ul.v1(eVar.getParentActivity().getCurrentFocus());
        }
        oqaVar.D();
        ie9 adapter = getAdapter();
        xpa xpaVar = oqaVar.Q;
        if (adapter == xpaVar) {
            ArrayList arrayList = xpaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qd2) {
                    arrayList.add(((qd2) childAt).getMessageObject());
                }
            }
            qh7.s1(xpaVar.d).i(arrayList, xpaVar.s.m1);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qna qnaVar = this.y3;
        this.A3.A(qnaVar, qnaVar.h, this.z3);
        if (qnaVar.F == 0) {
            PhotoViewer.r0().s();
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
            if4.g(e, true);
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

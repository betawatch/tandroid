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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qpa extends dsa {
    public final /* synthetic */ nsa A3;
    public float w3;
    public float x3;
    public final /* synthetic */ npa y3;
    public final /* synthetic */ opa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpa(nsa nsaVar, Context context, rxb rxbVar, npa npaVar, opa opaVar) {
        super(context, rxbVar);
        this.A3 = nsaVar;
        this.y3 = npaVar;
        this.z3 = opaVar;
    }

    @Override // dsa
    public final void G1(qsa qsaVar) {
        int messageId = qsaVar.getMessageId();
        npa npaVar = this.y3;
        if (messageId != npaVar.J || !qsaVar.c.B()) {
            qsaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!npaVar.K) {
            npaVar.L = 0.0f;
            npaVar.K = true;
        }
        float f = npaVar.L;
        qsaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // dsa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // dsa
    public final boolean I1() {
        return nsa.m0(this.A3.s1);
    }

    @Override // dsa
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
            zf4.g(e, true);
            return null;
        }
    }

    @Override // ag9
    public final Integer c1(int i) {
        fg9 adapter = getAdapter();
        xqa xqaVar = this.A3.T;
        if (adapter == xqaVar && xqaVar.e > 0 && i == xqaVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override // dsa, ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        fg9 adapter = getAdapter();
        nsa nsaVar = this.A3;
        e eVar = nsaVar.y1;
        vqa vqaVar = nsaVar.f0;
        gpa gpaVar = nsaVar.h0;
        npa npaVar = this.y3;
        if ((adapter == gpaVar || getAdapter() == vqaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (nsaVar.r1) {
                if (nsaVar.s1 == (getAdapter() == vqaVar ? 8 : 9) && npaVar.n.getChildCount() > 0 && (childAt2 = npaVar.n.getChildAt(0)) != null) {
                    npaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(nsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != vqaVar && getMeasuredWidth() > bm.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(vxb.u0(vxb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(fi6.M0(nsaVar.n0() ? eVar != null && bf2.V(eVar.getMessagesController().M0(Long.valueOf(-nsaVar.m1))) ? 2131746275 : 2131746271 : 2131746270, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                ms9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (npaVar.K) {
            float f = npaVar.L + 0.010666667f;
            npaVar.L = f;
            if (f >= 1.0f) {
                npaVar.L = 0.0f;
                npaVar.K = false;
                npaVar.J = 0;
            }
            invalidate();
        }
        hlc hlcVar = this.t3;
        if (hlcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            hlc[] hlcVarArr = hlc.f;
            if (hlcVarArr[currentAccount] == null) {
                hlcVarArr[currentAccount] = new hlc(currentAccount);
            }
            hlcVar = hlcVarArr[currentAccount];
            this.t3 = hlcVar;
        }
        hlcVar.a(this);
        if (nsaVar.r1) {
            return;
        }
        nsaVar.s1 = -1;
    }

    @Override // ag9, android.view.ViewGroup, android.view.View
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

    @Override // dsa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // dsa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // dsa
    public final int getColumnsCount() {
        nsa nsaVar = this.A3;
        boolean m0 = nsa.m0(nsaVar.s1);
        int[] iArr = nsaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // dsa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // dsa
    public final if9 getMovingAdapter() {
        nsa nsaVar = this.A3;
        return nsa.m0(nsaVar.s1) ? nsaVar.A1(nsaVar.s1) : nsaVar.K;
    }

    @Override // dsa
    public final if9 getSupportingAdapter() {
        nsa nsaVar = this.A3;
        return nsa.m0(nsaVar.s1) ? nsaVar.B1(nsaVar.s1) : nsaVar.L;
    }

    @Override // dsa
    public final fra getSupportingListView() {
        return this.y3.n;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        npa npaVar = this.y3;
        this.A3.A(npaVar, npaVar.h, this.z3);
        if (npaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        nsa nsaVar = this.A3;
        if (z && nsaVar.getSelectedTab() == 11 && (eVar = nsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        nsaVar.D();
        fg9 adapter = getAdapter();
        wra wraVar = nsaVar.Q;
        if (adapter == wraVar) {
            ArrayList arrayList = wraVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            ij7.s1(wraVar.d).i(arrayList, wraVar.s.m1);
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
            zf4.g(e, true);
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

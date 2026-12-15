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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class upa extends hsa {
    public final /* synthetic */ rsa A3;
    public float w3;
    public float x3;
    public final /* synthetic */ rpa y3;
    public final /* synthetic */ spa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public upa(rsa rsaVar, Context context, ayb aybVar, rpa rpaVar, spa spaVar) {
        super(context, aybVar);
        this.A3 = rsaVar;
        this.y3 = rpaVar;
        this.z3 = spaVar;
    }

    @Override // hsa
    public final void G1(usa usaVar) {
        int messageId = usaVar.getMessageId();
        rpa rpaVar = this.y3;
        if (messageId != rpaVar.J || !usaVar.c.B()) {
            usaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!rpaVar.K) {
            rpaVar.L = 0.0f;
            rpaVar.K = true;
        }
        float f = rpaVar.L;
        usaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // hsa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // hsa
    public final boolean I1() {
        return rsa.m0(this.A3.s1);
    }

    @Override // hsa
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
            cg4.g(e, true);
            return null;
        }
    }

    @Override // eg9
    public final Integer c1(int i) {
        jg9 adapter = getAdapter();
        cra craVar = this.A3.T;
        if (adapter == craVar && craVar.e > 0 && i == craVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override // hsa, eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        jg9 adapter = getAdapter();
        rsa rsaVar = this.A3;
        e eVar = rsaVar.y1;
        zqa zqaVar = rsaVar.f0;
        kpa kpaVar = rsaVar.h0;
        rpa rpaVar = this.y3;
        if ((adapter == kpaVar || getAdapter() == zqaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.T(childAt) == 0) {
            int top = childAt.getTop();
            if (rsaVar.r1) {
                if (rsaVar.s1 == (getAdapter() == zqaVar ? 8 : 9) && rpaVar.n.getChildCount() > 0 && (childAt2 = rpaVar.n.getChildAt(0)) != null) {
                    rpaVar.n.getClass();
                    if (RecyclerView.T(childAt2) == 0) {
                        top = bm.X1(rsaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != zqaVar && getMeasuredWidth() > bm.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(bm.M(14.0f));
                }
                this.p3.setColor(eyb.u0(eyb.t6, this.o2));
                int measuredWidth = getMeasuredWidth() - bm.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(ii6.M0(rsaVar.n0() ? eVar != null && bf2.V(eVar.getMessagesController().M0(Long.valueOf(-rsaVar.m1))) ? 2131746275 : 2131746271 : 2131746270, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                qs9.m(this.q3.getHeight() + bm.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (rpaVar.K) {
            float f = rpaVar.L + 0.010666667f;
            rpaVar.L = f;
            if (f >= 1.0f) {
                rpaVar.L = 0.0f;
                rpaVar.K = false;
                rpaVar.J = 0;
            }
            invalidate();
        }
        qlc qlcVar = this.t3;
        if (qlcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            qlc[] qlcVarArr = qlc.f;
            if (qlcVarArr[currentAccount] == null) {
                qlcVarArr[currentAccount] = new qlc(currentAccount);
            }
            qlcVar = qlcVarArr[currentAccount];
            this.t3 = qlcVar;
        }
        qlcVar.a(this);
        if (rsaVar.r1) {
            return;
        }
        rsaVar.s1 = -1;
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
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

    @Override // hsa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // hsa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // hsa
    public final int getColumnsCount() {
        rsa rsaVar = this.A3;
        boolean m0 = rsa.m0(rsaVar.s1);
        int[] iArr = rsaVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // hsa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // hsa
    public final mf9 getMovingAdapter() {
        rsa rsaVar = this.A3;
        return rsa.m0(rsaVar.s1) ? rsaVar.A1(rsaVar.s1) : rsaVar.K;
    }

    @Override // hsa
    public final mf9 getSupportingAdapter() {
        rsa rsaVar = this.A3;
        return rsa.m0(rsaVar.s1) ? rsaVar.B1(rsaVar.s1) : rsaVar.L;
    }

    @Override // hsa
    public final kra getSupportingListView() {
        return this.y3.n;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rpa rpaVar = this.y3;
        this.A3.A(rpaVar, rpaVar.h, this.z3);
        if (rpaVar.F == 0) {
            PhotoViewer.r0().r();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        e eVar;
        boolean z = this.J1;
        rsa rsaVar = this.A3;
        if (z && rsaVar.getSelectedTab() == 11 && (eVar = rsaVar.y1) != null) {
            bm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        rsaVar.D();
        jg9 adapter = getAdapter();
        asa asaVar = rsaVar.Q;
        if (adapter == asaVar) {
            ArrayList arrayList = asaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yd2) {
                    arrayList.add(((yd2) childAt).getMessageObject());
                }
            }
            mj7.s1(asaVar.d).i(arrayList, asaVar.s.m1);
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
            cg4.g(e, true);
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

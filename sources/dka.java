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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dka extends oma {
    public float v3;
    public float w3;
    public final /* synthetic */ aka x3;
    public final /* synthetic */ bka y3;
    public final /* synthetic */ yma z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dka(yma ymaVar, Context context, trb trbVar, aka akaVar, bka bkaVar) {
        super(context, trbVar);
        this.z3 = ymaVar;
        this.x3 = akaVar;
        this.y3 = bkaVar;
    }

    @Override // oma
    public final void C1(cna cnaVar) {
        int messageId = cnaVar.getMessageId();
        aka akaVar = this.x3;
        if (messageId != akaVar.J || !cnaVar.c.B()) {
            cnaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!akaVar.K) {
            akaVar.L = 0.0f;
            akaVar.K = true;
        }
        float f = akaVar.L;
        cnaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // oma
    public final boolean D1() {
        return this.z3.r1;
    }

    @Override // oma
    public final boolean E1() {
        return yma.j0(this.z3.s1);
    }

    @Override // oma
    public final boolean F1() {
        return this == this.x3.h;
    }

    public final View G1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            ed4.g(e, true);
            return null;
        }
    }

    @Override // ra9
    public final Integer Z0(int i) {
        xa9 adapter = getAdapter();
        kla klaVar = this.z3.T;
        if (adapter == klaVar && klaVar.e > 0 && i == klaVar.d.size() - 1) {
            return 0;
        }
        return super.Z0(i);
    }

    @Override // oma, ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        xa9 adapter = getAdapter();
        yma ymaVar = this.z3;
        e eVar = ymaVar.y1;
        ila ilaVar = ymaVar.f0;
        uja ujaVar = ymaVar.h0;
        aka akaVar = this.x3;
        if ((adapter == ujaVar || getAdapter() == ilaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (ymaVar.r1) {
                if (ymaVar.s1 == (getAdapter() == ilaVar ? 8 : 9) && akaVar.n.getChildCount() > 0 && (childAt2 = akaVar.n.getChildAt(0)) != null) {
                    akaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = hl.V1(ymaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != ilaVar && getMeasuredWidth() > hl.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(hl.M(14.0f));
                    this.o3.setColor(xrb.v0(xrb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - hl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(xd6.M0(ymaVar.k0() ? eVar != null && gd2.V(eVar.getMessagesController().M0(Long.valueOf(-ymaVar.m1))) ? 2131746352 : 2131746348 : 2131746347, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                jl9.m(this.p3.getHeight() + hl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (akaVar.K) {
            float f = akaVar.L + 0.010666667f;
            akaVar.L = f;
            if (f >= 1.0f) {
                akaVar.L = 0.0f;
                akaVar.K = false;
                akaVar.J = 0;
            }
            invalidate();
        }
        gfc gfcVar = this.s3;
        if (gfcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            gfc[] gfcVarArr = gfc.f;
            if (gfcVarArr[currentAccount] == null) {
                gfcVarArr[currentAccount] = new gfc(currentAccount);
            }
            gfcVar = gfcVarArr[currentAccount];
            this.s3 = gfcVar;
        }
        gfcVar.a(this);
        if (ymaVar.r1) {
            return;
        }
        ymaVar.s1 = -1;
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.y1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.v3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.w3 - this.v3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.w3 = this.v3;
            }
        }
        return true;
    }

    @Override // oma
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // oma
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // oma
    public final int getColumnsCount() {
        yma ymaVar = this.z3;
        boolean j0 = yma.j0(ymaVar.s1);
        int[] iArr = ymaVar.p1;
        return j0 ? iArr[1] : iArr[0];
    }

    @Override // oma
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override // oma
    public final z99 getMovingAdapter() {
        yma ymaVar = this.z3;
        return yma.j0(ymaVar.s1) ? ymaVar.v1(ymaVar.s1) : ymaVar.K;
    }

    @Override // oma
    public final z99 getSupportingAdapter() {
        yma ymaVar = this.z3;
        return yma.j0(ymaVar.s1) ? ymaVar.w1(ymaVar.s1) : ymaVar.L;
    }

    @Override // oma
    public final sla getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        yma ymaVar = this.z3;
        if (z && ymaVar.getSelectedTab() == 11 && (eVar = ymaVar.y1) != null) {
            hl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        ymaVar.C();
        xa9 adapter = getAdapter();
        hma hmaVar = ymaVar.Q;
        if (adapter == hmaVar) {
            ArrayList arrayList = hmaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof fc2) {
                    arrayList.add(((fc2) childAt).getMessageObject());
                }
            }
            ef7.s1(hmaVar.d).i(arrayList, hmaVar.s.m1);
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        aka akaVar = this.x3;
        this.z3.z(akaVar, akaVar.h, this.y3);
        if (akaVar.F == 0) {
            PhotoViewer.r0().r();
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
            ed4.g(e, true);
        }
        if (i == 4096) {
            View G1 = G1();
            if (G1 != null && G1.canScrollVertically(1) && G1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View G12 = G1();
                if (G12 != null) {
                    if (G12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }
}

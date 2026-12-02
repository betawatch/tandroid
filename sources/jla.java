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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jla extends vna {
    public float v3;
    public float w3;
    public final /* synthetic */ gla x3;
    public final /* synthetic */ hla y3;
    public final /* synthetic */ foa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jla(foa foaVar, Context context, atb atbVar, gla glaVar, hla hlaVar) {
        super(context, atbVar);
        this.z3 = foaVar;
        this.x3 = glaVar;
        this.y3 = hlaVar;
    }

    @Override // vna
    public final void F1(joa joaVar) {
        int messageId = joaVar.getMessageId();
        gla glaVar = this.x3;
        if (messageId != glaVar.J || !joaVar.c.B()) {
            joaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!glaVar.K) {
            glaVar.L = 0.0f;
            glaVar.K = true;
        }
        float f = glaVar.L;
        joaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // vna
    public final boolean G1() {
        return this.z3.r1;
    }

    @Override // vna
    public final boolean H1() {
        return foa.j0(this.z3.s1);
    }

    @Override // vna
    public final boolean I1() {
        return this == this.x3.h;
    }

    public final View J1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    @Override // ub9
    public final Integer a1(int i) {
        cc9 adapter = getAdapter();
        qma qmaVar = this.z3.T;
        if (adapter == qmaVar && qmaVar.e > 0 && i == qmaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override // vna, ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        cc9 adapter = getAdapter();
        foa foaVar = this.z3;
        e eVar = foaVar.y1;
        oma omaVar = foaVar.f0;
        ala alaVar = foaVar.h0;
        gla glaVar = this.x3;
        if ((adapter == alaVar || getAdapter() == omaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (foaVar.r1) {
                if (foaVar.s1 == (getAdapter() == omaVar ? 8 : 9) && glaVar.n.getChildCount() > 0 && (childAt2 = glaVar.n.getChildAt(0)) != null) {
                    glaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = gl.V1(foaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != omaVar && getMeasuredWidth() > gl.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(gl.M(14.0f));
                    this.o3.setColor(etb.v0(etb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - gl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(ue6.M0(foaVar.k0() ? eVar != null && ae2.V(eVar.getMessagesController().M0(Long.valueOf(-foaVar.m1))) ? 2131746347 : 2131746343 : 2131746342, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                nm9.m(this.p3.getHeight() + gl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (glaVar.K) {
            float f = glaVar.L + 0.010666667f;
            glaVar.L = f;
            if (f >= 1.0f) {
                glaVar.L = 0.0f;
                glaVar.K = false;
                glaVar.J = 0;
            }
            invalidate();
        }
        ngc ngcVar = this.s3;
        if (ngcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ngc[] ngcVarArr = ngc.f;
            if (ngcVarArr[currentAccount] == null) {
                ngcVarArr[currentAccount] = new ngc(currentAccount);
            }
            ngcVar = ngcVarArr[currentAccount];
            this.s3 = ngcVar;
        }
        ngcVar.a(this);
        if (foaVar.r1) {
            return;
        }
        foaVar.s1 = -1;
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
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

    @Override // vna
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // vna
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // vna
    public final int getColumnsCount() {
        foa foaVar = this.z3;
        boolean j0 = foa.j0(foaVar.s1);
        int[] iArr = foaVar.p1;
        return j0 ? iArr[1] : iArr[0];
    }

    @Override // vna
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override // vna
    public final cb9 getMovingAdapter() {
        foa foaVar = this.z3;
        return foa.j0(foaVar.s1) ? foaVar.v1(foaVar.s1) : foaVar.K;
    }

    @Override // vna
    public final cb9 getSupportingAdapter() {
        foa foaVar = this.z3;
        return foa.j0(foaVar.s1) ? foaVar.w1(foaVar.s1) : foaVar.L;
    }

    @Override // vna
    public final yma getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        foa foaVar = this.z3;
        if (z && foaVar.getSelectedTab() == 11 && (eVar = foaVar.y1) != null) {
            gl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        foaVar.C();
        cc9 adapter = getAdapter();
        nna nnaVar = foaVar.Q;
        if (adapter == nnaVar) {
            ArrayList arrayList = nnaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yc2) {
                    arrayList.add(((yc2) childAt).getMessageObject());
                }
            }
            fg7.s1(nnaVar.d).i(arrayList, nnaVar.s.m1);
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        gla glaVar = this.x3;
        this.z3.z(glaVar, glaVar.h, this.y3);
        if (glaVar.F == 0) {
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
            zd4.g(e, true);
        }
        if (i == 4096) {
            View J1 = J1();
            if (J1 != null && J1.canScrollVertically(1) && J1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View J12 = J1();
                if (J12 != null) {
                    if (J12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }
}

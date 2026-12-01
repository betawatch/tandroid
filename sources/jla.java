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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jla extends una {
    public float v3;
    public float w3;
    public final /* synthetic */ gla x3;
    public final /* synthetic */ hla y3;
    public final /* synthetic */ eoa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jla(eoa eoaVar, Context context, ysb ysbVar, gla glaVar, hla hlaVar) {
        super(context, ysbVar);
        this.z3 = eoaVar;
        this.x3 = glaVar;
        this.y3 = hlaVar;
    }

    @Override // una
    public final void F1(ioa ioaVar) {
        int messageId = ioaVar.getMessageId();
        gla glaVar = this.x3;
        if (messageId != glaVar.J || !ioaVar.c.B()) {
            ioaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!glaVar.K) {
            glaVar.L = 0.0f;
            glaVar.K = true;
        }
        float f = glaVar.L;
        ioaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // una
    public final boolean G1() {
        return this.z3.r1;
    }

    @Override // una
    public final boolean H1() {
        return eoa.j0(this.z3.s1);
    }

    @Override // una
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
            ae4.g(e, true);
            return null;
        }
    }

    @Override // tb9
    public final Integer a1(int i) {
        bc9 adapter = getAdapter();
        qma qmaVar = this.z3.T;
        if (adapter == qmaVar && qmaVar.e > 0 && i == qmaVar.d.size() - 1) {
            return 0;
        }
        return super.a1(i);
    }

    @Override // una, tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        bc9 adapter = getAdapter();
        eoa eoaVar = this.z3;
        e eVar = eoaVar.y1;
        oma omaVar = eoaVar.f0;
        zka zkaVar = eoaVar.h0;
        gla glaVar = this.x3;
        if ((adapter == zkaVar || getAdapter() == omaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (eoaVar.r1) {
                if (eoaVar.s1 == (getAdapter() == omaVar ? 8 : 9) && glaVar.n.getChildCount() > 0 && (childAt2 = glaVar.n.getChildAt(0)) != null) {
                    glaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = gl.V1(eoaVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != omaVar && getMeasuredWidth() > gl.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(gl.M(14.0f));
                    this.o3.setColor(ctb.v0(ctb.z6, this.o2));
                }
                int measuredWidth = getMeasuredWidth() - gl.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(ve6.M0(eoaVar.k0() ? eVar != null && ae2.V(eVar.getMessagesController().M0(Long.valueOf(-eoaVar.m1))) ? 2131746352 : 2131746348 : 2131746347, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i = 0; i < this.p3.getLineCount(); i++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i));
                    }
                }
                canvas.save();
                mm9.m(this.p3.getHeight() + gl.M(64.0f), 2.0f, top, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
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
        lgc lgcVar = this.s3;
        if (lgcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            lgc[] lgcVarArr = lgc.f;
            if (lgcVarArr[currentAccount] == null) {
                lgcVarArr[currentAccount] = new lgc(currentAccount);
            }
            lgcVar = lgcVarArr[currentAccount];
            this.s3 = lgcVar;
        }
        lgcVar.a(this);
        if (eoaVar.r1) {
            return;
        }
        eoaVar.s1 = -1;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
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

    @Override // una
    public final int getAnimateToColumnsCount() {
        return this.z3.t1;
    }

    @Override // una
    public final float getChangeColumnsProgress() {
        return this.z3.q1;
    }

    @Override // una
    public final int getColumnsCount() {
        eoa eoaVar = this.z3;
        boolean j0 = eoa.j0(eoaVar.s1);
        int[] iArr = eoaVar.p1;
        return j0 ? iArr[1] : iArr[0];
    }

    @Override // una
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.S1;
    }

    @Override // una
    public final bb9 getMovingAdapter() {
        eoa eoaVar = this.z3;
        return eoa.j0(eoaVar.s1) ? eoaVar.v1(eoaVar.s1) : eoaVar.K;
    }

    @Override // una
    public final bb9 getSupportingAdapter() {
        eoa eoaVar = this.z3;
        return eoa.j0(eoaVar.s1) ? eoaVar.w1(eoaVar.s1) : eoaVar.L;
    }

    @Override // una
    public final yma getSupportingListView() {
        return this.x3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        eoa eoaVar = this.z3;
        if (z && eoaVar.getSelectedTab() == 11 && (eVar = eoaVar.y1) != null) {
            gl.u1(eVar.getParentActivity().getCurrentFocus());
        }
        eoaVar.C();
        bc9 adapter = getAdapter();
        nna nnaVar = eoaVar.Q;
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
            ae4.g(e, true);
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

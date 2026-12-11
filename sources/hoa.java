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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hoa extends uqa {
    public final /* synthetic */ era A3;
    public float w3;
    public float x3;
    public final /* synthetic */ eoa y3;
    public final /* synthetic */ foa z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hoa(era eraVar, Context context, ewb ewbVar, eoa eoaVar, foa foaVar) {
        super(context, ewbVar);
        this.A3 = eraVar;
        this.y3 = eoaVar;
        this.z3 = foaVar;
    }

    @Override // uqa
    public final void G1(hra hraVar) {
        int messageId = hraVar.getMessageId();
        eoa eoaVar = this.y3;
        if (messageId != eoaVar.J || !hraVar.c.B()) {
            hraVar.setHighlightProgress(0.0f);
            return;
        }
        if (!eoaVar.K) {
            eoaVar.L = 0.0f;
            eoaVar.K = true;
        }
        float f = eoaVar.L;
        hraVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    @Override // uqa
    public final boolean H1() {
        return this.A3.r1;
    }

    @Override // uqa
    public final boolean I1() {
        return era.m0(this.A3.s1);
    }

    @Override // uqa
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
            lf4.g(e, true);
            return null;
        }
    }

    @Override // ye9
    public final Integer b1(int i) {
        df9 adapter = getAdapter();
        ppa ppaVar = this.A3.T;
        if (adapter == ppaVar && ppaVar.e > 0 && i == ppaVar.d.size() - 1) {
            return 0;
        }
        return super.b1(i);
    }

    @Override // uqa, ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View childAt;
        View childAt2;
        df9 adapter = getAdapter();
        era eraVar = this.A3;
        e eVar = eraVar.y1;
        mpa mpaVar = eraVar.f0;
        yna ynaVar = eraVar.h0;
        eoa eoaVar = this.y3;
        if ((adapter == ynaVar || getAdapter() == mpaVar) && getChildCount() > 0 && (childAt = getChildAt(0)) != null && RecyclerView.S(childAt) == 0) {
            int top = childAt.getTop();
            if (eraVar.r1) {
                if (eraVar.s1 == (getAdapter() == mpaVar ? 8 : 9) && eoaVar.n.getChildCount() > 0 && (childAt2 = eoaVar.n.getChildAt(0)) != null) {
                    eoaVar.n.getClass();
                    if (RecyclerView.S(childAt2) == 0) {
                        top = am.X1(eraVar.q1, top, childAt2.getTop());
                    }
                }
            }
            if (getAdapter() != mpaVar && getMeasuredWidth() > am.M(60.0f)) {
                if (this.p3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.p3 = textPaint;
                    textPaint.setTextSize(am.M(14.0f));
                }
                this.p3.setColor(jwb.w0(jwb.z6, this.o2));
                int measuredWidth = getMeasuredWidth() - am.M(60.0f);
                StaticLayout staticLayout = this.q3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.q3 = new StaticLayout(jh6.M0(eraVar.n0() ? eVar != null && ve2.V(eVar.getMessagesController().M0(Long.valueOf(-eraVar.m1))) ? 2131746291 : 2131746287 : 2131746286, null), this.p3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.r3 = 0.0f;
                    this.s3 = measuredWidth;
                    for (int i = 0; i < this.q3.getLineCount(); i++) {
                        this.r3 = Math.max(this.r3, this.q3.getLineWidth(i));
                        this.s3 = Math.min(this.s3, this.q3.getLineLeft(i));
                    }
                }
                canvas.save();
                gp9.n(this.q3.getHeight() + am.M(64.0f), 2.0f, top, ((getWidth() - this.r3) / 2.0f) - this.s3, canvas);
                this.q3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (eoaVar.K) {
            float f = eoaVar.L + 0.010666667f;
            eoaVar.L = f;
            if (f >= 1.0f) {
                eoaVar.L = 0.0f;
                eoaVar.K = false;
                eoaVar.J = 0;
            }
            invalidate();
        }
        ojc ojcVar = this.t3;
        if (ojcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ojc[] ojcVarArr = ojc.f;
            if (ojcVarArr[currentAccount] == null) {
                ojcVarArr[currentAccount] = new ojc(currentAccount);
            }
            ojcVar = ojcVarArr[currentAccount];
            this.t3 = ojcVar;
        }
        ojcVar.a(this);
        if (eraVar.r1) {
            return;
        }
        eraVar.s1 = -1;
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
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

    @Override // uqa
    public final int getAnimateToColumnsCount() {
        return this.A3.t1;
    }

    @Override // uqa
    public final float getChangeColumnsProgress() {
        return this.A3.q1;
    }

    @Override // uqa
    public final int getColumnsCount() {
        era eraVar = this.A3;
        boolean m0 = era.m0(eraVar.s1);
        int[] iArr = eraVar.p1;
        return m0 ? iArr[1] : iArr[0];
    }

    @Override // uqa
    public final SparseArray getMessageAlphaEnter() {
        return this.A3.U1;
    }

    @Override // uqa
    public final ge9 getMovingAdapter() {
        era eraVar = this.A3;
        return era.m0(eraVar.s1) ? eraVar.A1(eraVar.s1) : eraVar.K;
    }

    @Override // uqa
    public final ge9 getSupportingAdapter() {
        era eraVar = this.A3;
        return era.m0(eraVar.s1) ? eraVar.B1(eraVar.s1) : eraVar.L;
    }

    @Override // uqa
    public final xpa getSupportingListView() {
        return this.y3.n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        e eVar;
        boolean z = this.J1;
        era eraVar = this.A3;
        if (z && eraVar.getSelectedTab() == 11 && (eVar = eraVar.y1) != null) {
            am.w1(eVar.getParentActivity().getCurrentFocus());
        }
        eraVar.D();
        df9 adapter = getAdapter();
        nqa nqaVar = eraVar.Q;
        if (adapter == nqaVar) {
            ArrayList arrayList = nqaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof td2) {
                    arrayList.add(((td2) childAt).getMessageObject());
                }
            }
            li7.s1(nqaVar.d).i(arrayList, nqaVar.s.m1);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        eoa eoaVar = this.y3;
        this.A3.A(eoaVar, eoaVar.h, this.z3);
        if (eoaVar.F == 0) {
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
            lf4.g(e, true);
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

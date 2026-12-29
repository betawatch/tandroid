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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kqa extends esa {
    public float u3;
    public float v3;
    public final /* synthetic */ hqa w3;
    public final /* synthetic */ iqa x3;
    public final /* synthetic */ nsa y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqa(nsa nsaVar, Context context, ule uleVar, hqa hqaVar, iqa iqaVar) {
        super(context, uleVar);
        this.y3 = nsaVar;
        this.w3 = hqaVar;
        this.x3 = iqaVar;
    }

    @Override // esa
    public final void I1(qsa qsaVar) {
        int messageId = qsaVar.getMessageId();
        hqa hqaVar = this.w3;
        if (messageId != hqaVar.K || !qsaVar.c.A()) {
            qsaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!hqaVar.L) {
            hqaVar.M = 0.0f;
            hqaVar.L = true;
        }
        float f = hqaVar.M;
        qsaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
    }

    public final View L1() {
        try {
            for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
                if (parent != this && (parent instanceof RecyclerView)) {
                    return (View) parent;
                }
            }
            return null;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    @Override // ch9
    public final Integer d1(int i) {
        gh9 adapter = getAdapter();
        bra braVar = this.y3.J;
        if (adapter == braVar && braVar.e > 0 && i == braVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // esa, ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gh9 adapter = getAdapter();
        nsa nsaVar = this.y3;
        e eVar = nsaVar.k1;
        ara araVar = nsaVar.T;
        hqa hqaVar = this.w3;
        if (adapter == araVar && getChildCount() > 0) {
            int i = lra.T;
            float d = hqaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > nm.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(nm.M(14.0f));
                }
                this.n3.setColor(yle.u0(yle.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - nm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(fj6.M0(nsaVar.o0() ? eVar != null && qe2.V(eVar.getMessagesController().O0(Long.valueOf(-nsaVar.c1))) ? 2131746164 : 2131746160 : 2131746159, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                y69.m(this.o3.getHeight() + nm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (hqaVar.L) {
            float f = hqaVar.M + 0.010666667f;
            hqaVar.M = f;
            if (f >= 1.0f) {
                hqaVar.M = 0.0f;
                hqaVar.L = false;
                hqaVar.K = 0;
            }
            invalidate();
        }
        fs6 fs6Var = this.r3;
        if (fs6Var == null) {
            int currentAccount = eVar.getCurrentAccount();
            fs6[] fs6VarArr = fs6.n;
            if (fs6VarArr[currentAccount] == null) {
                fs6VarArr[currentAccount] = new fs6(currentAccount, (byte) 2);
            }
            fs6Var = fs6VarArr[currentAccount];
            this.r3 = fs6Var;
        }
        fs6Var.d(this);
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.y3.k1;
        if (eVar == null || !eVar.isInPreviewMode()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.u3 = motionEvent.getY();
        if (motionEvent.getAction() == 1) {
            eVar.finishPreviewFragment();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            float f = this.v3 - this.u3;
            eVar.movePreviewFragment(f);
            if (f < 0.0f) {
                this.v3 = this.u3;
            }
        }
        return true;
    }

    @Override // esa
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // esa, ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hqa hqaVar = this.w3;
        this.y3.A(hqaVar, hqaVar.h, this.x3);
        if (hqaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vd5 vd5Var;
        int measuredWidth = getMeasuredWidth();
        hqa hqaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (vd5Var = hqaVar.O) != null) {
            vd5Var.c();
        }
        nsa.L1(hqaVar, View.MeasureSpec.getSize(i));
        super.onMeasure(i, i2);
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
            ug4.g(e, true);
        }
        if (i == 4096) {
            View L1 = L1();
            if (L1 != null && L1.canScrollVertically(1) && L1.performAccessibilityAction(i, bundle)) {
            }
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 8192) {
            if (!canScrollVertically(-1)) {
                View L12 = L1();
                if (L12 != null) {
                    if (L12.canScrollVertically(-1)) {
                    }
                }
            }
        }
        return super.performAccessibilityAction(i, bundle);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        nsa nsaVar = this.y3;
        if (z && nsaVar.getSelectedTab() == 11 && (eVar = nsaVar.k1) != null) {
            nm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        nsaVar.C();
        gh9 adapter = getAdapter();
        xra xraVar = nsaVar.y;
        if (adapter == xraVar) {
            ArrayList arrayList = xraVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof pd2) {
                    arrayList.add(((pd2) childAt).getMessageObject());
                }
            }
            mk7.w1(xraVar.d).i(arrayList, xraVar.s.c1);
        }
    }
}

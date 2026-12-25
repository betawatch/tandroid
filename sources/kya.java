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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kya extends q0b {
    public float u3;
    public float v3;
    public final /* synthetic */ hya w3;
    public final /* synthetic */ iya x3;
    public final /* synthetic */ a1b y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kya(a1b a1bVar, Context context, z6c z6cVar, hya hyaVar, iya iyaVar) {
        super(context, z6cVar);
        this.y3 = a1bVar;
        this.w3 = hyaVar;
        this.x3 = iyaVar;
    }

    @Override // q0b
    public final void I1(d1b d1bVar) {
        int messageId = d1bVar.getMessageId();
        hya hyaVar = this.w3;
        if (messageId != hyaVar.K || !d1bVar.c.A()) {
            d1bVar.setHighlightProgress(0.0f);
            return;
        }
        if (!hyaVar.L) {
            hyaVar.M = 0.0f;
            hyaVar.L = true;
        }
        float f = hyaVar.M;
        d1bVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            rk4.g(e, true);
            return null;
        }
    }

    @Override // un9
    public final Integer d1(int i) {
        zn9 adapter = getAdapter();
        nza nzaVar = this.y3.J;
        if (adapter == nzaVar && nzaVar.e > 0 && i == nzaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // q0b, un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zn9 adapter = getAdapter();
        a1b a1bVar = this.y3;
        e eVar = a1bVar.k1;
        mza mzaVar = a1bVar.T;
        hya hyaVar = this.w3;
        if (adapter == mzaVar && getChildCount() > 0) {
            int i = wza.T;
            float d = hyaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > cn.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(cn.M(14.0f));
                }
                this.n3.setColor(d7c.u0(d7c.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - cn.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(uo6.M0(a1bVar.n0() ? eVar != null && fh2.V(eVar.getMessagesController().O0(Long.valueOf(-a1bVar.c1))) ? 2131746197 : 2131746193 : 2131746192, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                hd9.m(this.o3.getHeight() + cn.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (hyaVar.L) {
            float f = hyaVar.M + 0.010666667f;
            hyaVar.M = f;
            if (f >= 1.0f) {
                hyaVar.M = 0.0f;
                hyaVar.L = false;
                hyaVar.K = 0;
            }
            invalidate();
        }
        ivc ivcVar = this.r3;
        if (ivcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            ivc[] ivcVarArr = ivc.f;
            if (ivcVarArr[currentAccount] == null) {
                ivcVarArr[currentAccount] = new ivc(currentAccount);
            }
            ivcVar = ivcVarArr[currentAccount];
            this.r3 = ivcVar;
        }
        ivcVar.a(this);
    }

    @Override // un9, android.view.ViewGroup, android.view.View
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

    @Override // q0b
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // q0b, un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hya hyaVar = this.w3;
        this.y3.A(hyaVar, hyaVar.h, this.x3);
        if (hyaVar.y == 0) {
            PhotoViewer.r0().t();
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ci5 ci5Var;
        int measuredWidth = getMeasuredWidth();
        hya hyaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (ci5Var = hyaVar.O) != null) {
            ci5Var.c();
        }
        a1b.K1(hyaVar, View.MeasureSpec.getSize(i));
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
            rk4.g(e, true);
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
        a1b a1bVar = this.y3;
        if (z && a1bVar.getSelectedTab() == 11 && (eVar = a1bVar.k1) != null) {
            cn.x1(eVar.getParentActivity().getCurrentFocus());
        }
        a1bVar.C();
        zn9 adapter = getAdapter();
        j0b j0bVar = a1bVar.y;
        if (adapter == j0bVar) {
            ArrayList arrayList = j0bVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof dg2) {
                    arrayList.add(((dg2) childAt).getMessageObject());
                }
            }
            cq7.w1(j0bVar.d).i(arrayList, j0bVar.s.c1);
        }
    }
}

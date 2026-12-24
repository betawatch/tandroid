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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kza extends q1b {
    public float u3;
    public float v3;
    public final /* synthetic */ hza w3;
    public final /* synthetic */ iza x3;
    public final /* synthetic */ a2b y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kza(a2b a2bVar, Context context, h8c h8cVar, hza hzaVar, iza izaVar) {
        super(context, h8cVar);
        this.y3 = a2bVar;
        this.w3 = hzaVar;
        this.x3 = izaVar;
    }

    @Override // q1b
    public final void H1(d2b d2bVar) {
        int messageId = d2bVar.getMessageId();
        hza hzaVar = this.w3;
        if (messageId != hzaVar.K || !d2bVar.c.A()) {
            d2bVar.setHighlightProgress(0.0f);
            return;
        }
        if (!hzaVar.L) {
            hzaVar.M = 0.0f;
            hzaVar.L = true;
        }
        float f = hzaVar.M;
        d2bVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            tk4.g(e, true);
            return null;
        }
    }

    @Override // uo9
    public final Integer d1(int i) {
        zo9 adapter = getAdapter();
        n0b n0bVar = this.y3.J;
        if (adapter == n0bVar && n0bVar.e > 0 && i == n0bVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // q1b, uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zo9 adapter = getAdapter();
        a2b a2bVar = this.y3;
        e eVar = a2bVar.k1;
        m0b m0bVar = a2bVar.T;
        hza hzaVar = this.w3;
        if (adapter == m0bVar && getChildCount() > 0) {
            int i = w0b.T;
            float d = hzaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > cn.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(cn.M(14.0f));
                }
                this.n3.setColor(l8c.u0(l8c.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - cn.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(xo6.M0(a2bVar.n0() ? eVar != null && hh2.V(eVar.getMessagesController().N0(Long.valueOf(-a2bVar.c1))) ? 2131746194 : 2131746190 : 2131746189, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                dg9.n(this.o3.getHeight() + cn.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (hzaVar.L) {
            float f = hzaVar.M + 0.010666667f;
            hzaVar.M = f;
            if (f >= 1.0f) {
                hzaVar.M = 0.0f;
                hzaVar.L = false;
                hzaVar.K = 0;
            }
            invalidate();
        }
        rwc rwcVar = this.r3;
        if (rwcVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            rwc[] rwcVarArr = rwc.f;
            if (rwcVarArr[currentAccount] == null) {
                rwcVarArr[currentAccount] = new rwc(currentAccount);
            }
            rwcVar = rwcVarArr[currentAccount];
            this.r3 = rwcVar;
        }
        rwcVar.a(this);
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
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

    @Override // q1b
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // q1b, uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        hza hzaVar = this.w3;
        this.y3.A(hzaVar, hzaVar.h, this.x3);
        if (hzaVar.y == 0) {
            PhotoViewer.r0().t();
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        gi5 gi5Var;
        int measuredWidth = getMeasuredWidth();
        hza hzaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (gi5Var = hzaVar.O) != null) {
            gi5Var.c();
        }
        a2b.K1(hzaVar, View.MeasureSpec.getSize(i));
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
            tk4.g(e, true);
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        a2b a2bVar = this.y3;
        if (z && a2bVar.getSelectedTab() == 11 && (eVar = a2bVar.k1) != null) {
            cn.x1(eVar.getParentActivity().getCurrentFocus());
        }
        a2bVar.C();
        zo9 adapter = getAdapter();
        j1b j1bVar = a2bVar.y;
        if (adapter == j1bVar) {
            ArrayList arrayList = j1bVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof eg2) {
                    arrayList.add(((eg2) childAt).getMessageObject());
                }
            }
            pq7.v1(j1bVar.d).i(arrayList, j1bVar.s.c1);
        }
    }
}

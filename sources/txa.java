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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class txa extends c0b {
    public float v3;
    public float w3;
    public final /* synthetic */ qxa x3;
    public final /* synthetic */ rxa y3;
    public final /* synthetic */ m0b z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public txa(m0b m0bVar, Context context, f6c f6cVar, qxa qxaVar, rxa rxaVar) {
        super(context, f6cVar);
        this.z3 = m0bVar;
        this.x3 = qxaVar;
        this.y3 = rxaVar;
    }

    @Override // c0b
    public final void G1(p0b p0bVar) {
        int messageId = p0bVar.getMessageId();
        qxa qxaVar = this.x3;
        if (messageId != qxaVar.K || !p0bVar.c.A()) {
            p0bVar.setHighlightProgress(0.0f);
            return;
        }
        if (!qxaVar.L) {
            qxaVar.M = 0.0f;
            qxaVar.L = true;
        }
        float f = qxaVar.M;
        p0bVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            pj4.g(e, true);
            return null;
        }
    }

    @Override // bn9
    public final Integer c1(int i) {
        gn9 adapter = getAdapter();
        xya xyaVar = this.z3.J;
        if (adapter == xyaVar && xyaVar.e > 0 && i == xyaVar.d.size() - 1) {
            return 0;
        }
        return super.c1(i);
    }

    @Override // c0b, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gn9 adapter = getAdapter();
        m0b m0bVar = this.z3;
        e eVar = m0bVar.i1;
        vya vyaVar = m0bVar.T;
        qxa qxaVar = this.x3;
        if (adapter == vyaVar && getChildCount() > 0) {
            int i = hza.T;
            float d = qxaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > cm.M(60.0f)) {
                if (this.o3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.o3 = textPaint;
                    textPaint.setTextSize(cm.M(14.0f));
                }
                this.o3.setColor(j6c.u0(j6c.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - cm.M(60.0f);
                StaticLayout staticLayout = this.p3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.p3 = new StaticLayout(on6.M0(m0bVar.m0() ? eVar != null && dg2.V(eVar.getMessagesController().M0(Long.valueOf(-m0bVar.a1))) ? 2131746239 : 2131746235 : 2131746234, null), this.o3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.q3 = 0.0f;
                    this.r3 = measuredWidth;
                    for (int i2 = 0; i2 < this.p3.getLineCount(); i2++) {
                        this.q3 = Math.max(this.q3, this.p3.getLineWidth(i2));
                        this.r3 = Math.min(this.r3, this.p3.getLineLeft(i2));
                    }
                }
                canvas.save();
                le9.n(this.p3.getHeight() + cm.M(64.0f), 2.0f, d, ((getWidth() - this.q3) / 2.0f) - this.r3, canvas);
                this.p3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (qxaVar.L) {
            float f = qxaVar.M + 0.010666667f;
            qxaVar.M = f;
            if (f >= 1.0f) {
                qxaVar.M = 0.0f;
                qxaVar.L = false;
                qxaVar.K = 0;
            }
            invalidate();
        }
        juc jucVar = this.s3;
        if (jucVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            juc[] jucVarArr = juc.f;
            if (jucVarArr[currentAccount] == null) {
                jucVarArr[currentAccount] = new juc(currentAccount);
            }
            jucVar = jucVarArr[currentAccount];
            this.s3 = jucVar;
        }
        jucVar.a(this);
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.z3.i1;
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

    @Override // c0b
    public final SparseArray getMessageAlphaEnter() {
        return this.z3.D1;
    }

    @Override // c0b, bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qxa qxaVar = this.x3;
        this.z3.A(qxaVar, qxaVar.h, this.y3);
        if (qxaVar.y == 0) {
            PhotoViewer.q0().r();
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        zg5 zg5Var;
        int measuredWidth = getMeasuredWidth();
        qxa qxaVar = this.x3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (zg5Var = qxaVar.O) != null) {
            zg5Var.c();
        }
        m0b.J1(qxaVar, View.MeasureSpec.getSize(i));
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
            pj4.g(e, true);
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        e eVar;
        boolean z = this.M1;
        m0b m0bVar = this.z3;
        if (z && m0bVar.getSelectedTab() == 11 && (eVar = m0bVar.i1) != null) {
            cm.w1(eVar.getParentActivity().getCurrentFocus());
        }
        m0bVar.C();
        gn9 adapter = getAdapter();
        vza vzaVar = m0bVar.y;
        if (adapter == vzaVar) {
            ArrayList arrayList = vzaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bf2) {
                    arrayList.add(((bf2) childAt).getMessageObject());
                }
            }
            ep7.s1(vzaVar.d).i(arrayList, vzaVar.s.a1);
        }
    }
}

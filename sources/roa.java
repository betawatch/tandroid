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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class roa extends lqa {
    public float u3;
    public float v3;
    public final /* synthetic */ ooa w3;
    public final /* synthetic */ poa x3;
    public final /* synthetic */ uqa y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roa(uqa uqaVar, Context context, wie wieVar, ooa ooaVar, poa poaVar) {
        super(context, wieVar);
        this.y3 = uqaVar;
        this.w3 = ooaVar;
        this.x3 = poaVar;
    }

    @Override // lqa
    public final void I1(xqa xqaVar) {
        int messageId = xqaVar.getMessageId();
        ooa ooaVar = this.w3;
        if (messageId != ooaVar.K || !xqaVar.c.A()) {
            xqaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!ooaVar.L) {
            ooaVar.M = 0.0f;
            ooaVar.L = true;
        }
        float f = ooaVar.M;
        xqaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            tg4.g(e, true);
            return null;
        }
    }

    @Override // kf9
    public final Integer d1(int i) {
        of9 adapter = getAdapter();
        ipa ipaVar = this.y3.J;
        if (adapter == ipaVar && ipaVar.e > 0 && i == ipaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // lqa, kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        of9 adapter = getAdapter();
        uqa uqaVar = this.y3;
        e eVar = uqaVar.k1;
        hpa hpaVar = uqaVar.T;
        ooa ooaVar = this.w3;
        if (adapter == hpaVar && getChildCount() > 0) {
            int i = spa.T;
            float d = ooaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > nm.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(nm.M(14.0f));
                }
                this.n3.setColor(aje.u0(aje.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - nm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(ki6.M0(uqaVar.o0() ? eVar != null && pe2.V(eVar.getMessagesController().O0(Long.valueOf(-uqaVar.c1))) ? 2131746197 : 2131746193 : 2131746192, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                g59.m(this.o3.getHeight() + nm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (ooaVar.L) {
            float f = ooaVar.M + 0.010666667f;
            ooaVar.M = f;
            if (f >= 1.0f) {
                ooaVar.M = 0.0f;
                ooaVar.L = false;
                ooaVar.K = 0;
            }
            invalidate();
        }
        gxe gxeVar = this.r3;
        if (gxeVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            gxe[] gxeVarArr = gxe.h;
            if (gxeVarArr[currentAccount] == null) {
                gxeVarArr[currentAccount] = new gxe(currentAccount, (byte) 1);
            }
            gxeVar = gxeVarArr[currentAccount];
            this.r3 = gxeVar;
        }
        gxeVar.d(this);
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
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

    @Override // lqa
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // lqa, kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ooa ooaVar = this.w3;
        this.y3.A(ooaVar, ooaVar.h, this.x3);
        if (ooaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        td5 td5Var;
        int measuredWidth = getMeasuredWidth();
        ooa ooaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (td5Var = ooaVar.O) != null) {
            td5Var.c();
        }
        uqa.L1(ooaVar, View.MeasureSpec.getSize(i));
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
            tg4.g(e, true);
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
        uqa uqaVar = this.y3;
        if (z && uqaVar.getSelectedTab() == 11 && (eVar = uqaVar.k1) != null) {
            nm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        uqaVar.C();
        of9 adapter = getAdapter();
        eqa eqaVar = uqaVar.y;
        if (adapter == eqaVar) {
            ArrayList arrayList = eqaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof od2) {
                    arrayList.add(((od2) childAt).getMessageObject());
                }
            }
            gj7.w1(eqaVar.d).i(arrayList, eqaVar.s.c1);
        }
    }
}

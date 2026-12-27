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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cya extends j0b {
    public float u3;
    public float v3;
    public final /* synthetic */ zxa w3;
    public final /* synthetic */ aya x3;
    public final /* synthetic */ t0b y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cya(t0b t0bVar, Context context, bqd bqdVar, zxa zxaVar, aya ayaVar) {
        super(context, bqdVar);
        this.y3 = t0bVar;
        this.w3 = zxaVar;
        this.x3 = ayaVar;
    }

    @Override // j0b
    public final void I1(w0b w0bVar) {
        int messageId = w0bVar.getMessageId();
        zxa zxaVar = this.w3;
        if (messageId != zxaVar.K || !w0bVar.c.A()) {
            w0bVar.setHighlightProgress(0.0f);
            return;
        }
        if (!zxaVar.L) {
            zxaVar.M = 0.0f;
            zxaVar.L = true;
        }
        float f = zxaVar.M;
        w0bVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            lk4.g(e, true);
            return null;
        }
    }

    @Override // pn9
    public final Integer d1(int i) {
        un9 adapter = getAdapter();
        gza gzaVar = this.y3.J;
        if (adapter == gzaVar && gzaVar.e > 0 && i == gzaVar.d.size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // j0b, pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        un9 adapter = getAdapter();
        t0b t0bVar = this.y3;
        e eVar = t0bVar.k1;
        fza fzaVar = t0bVar.T;
        zxa zxaVar = this.w3;
        if (adapter == fzaVar && getChildCount() > 0) {
            int i = pza.T;
            float d = zxaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > an.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(an.M(14.0f));
                }
                this.n3.setColor(fqd.u0(fqd.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - an.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(oo6.M0(t0bVar.n0() ? eVar != null && xg2.V(eVar.getMessagesController().O0(Long.valueOf(-t0bVar.c1))) ? 2131746197 : 2131746193 : 2131746192, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                dd9.m(this.o3.getHeight() + an.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (zxaVar.L) {
            float f = zxaVar.M + 0.010666667f;
            zxaVar.M = f;
            if (f >= 1.0f) {
                zxaVar.M = 0.0f;
                zxaVar.L = false;
                zxaVar.K = 0;
            }
            invalidate();
        }
        kee keeVar = this.r3;
        if (keeVar == null) {
            int currentAccount = eVar.getCurrentAccount();
            kee[] keeVarArr = kee.f;
            if (keeVarArr[currentAccount] == null) {
                keeVarArr[currentAccount] = new kee(currentAccount);
            }
            keeVar = keeVarArr[currentAccount];
            this.r3 = keeVar;
        }
        keeVar.a(this);
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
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

    @Override // j0b
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // j0b, pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        zxa zxaVar = this.w3;
        this.y3.A(zxaVar, zxaVar.h, this.x3);
        if (zxaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vh5 vh5Var;
        int measuredWidth = getMeasuredWidth();
        zxa zxaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (vh5Var = zxaVar.O) != null) {
            vh5Var.c();
        }
        t0b.K1(zxaVar, View.MeasureSpec.getSize(i));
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
            lk4.g(e, true);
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
        t0b t0bVar = this.y3;
        if (z && t0bVar.getSelectedTab() == 11 && (eVar = t0bVar.k1) != null) {
            an.x1(eVar.getParentActivity().getCurrentFocus());
        }
        t0bVar.C();
        un9 adapter = getAdapter();
        c0b c0bVar = t0bVar.y;
        if (adapter == c0bVar) {
            ArrayList arrayList = c0bVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof vf2) {
                    arrayList.add(((vf2) childAt).getMessageObject());
                }
            }
            wp7.w1(c0bVar.d).i(arrayList, c0bVar.s.c1);
        }
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ifa extends qga {
    public float u3;
    public float v3;
    public final /* synthetic */ ffa w3;
    public final /* synthetic */ gfa x3;
    public final /* synthetic */ yga y3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifa(yga ygaVar, Context context, ave aveVar, ffa ffaVar, gfa gfaVar) {
        super(context, aveVar);
        this.y3 = ygaVar;
        this.w3 = ffaVar;
        this.x3 = gfaVar;
    }

    @Override // qga
    public final void I1(bha bhaVar) {
        int messageId = bhaVar.getMessageId();
        ffa ffaVar = this.w3;
        if (messageId != ffaVar.K || !bhaVar.c.A()) {
            bhaVar.setHighlightProgress(0.0f);
            return;
        }
        if (!ffaVar.L) {
            ffaVar.M = 0.0f;
            ffaVar.L = true;
        }
        float f = ffaVar.M;
        bhaVar.setHighlightProgress(f < 0.3f ? f / 0.3f : f > 0.7f ? (1.0f - f) / 0.3f : 1.0f);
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
            xc4.g(e, true);
            return null;
        }
    }

    @Override // a89
    public final Integer d1(int i) {
        d89 adapter = getAdapter();
        ci1 ci1Var = this.y3.J;
        if (adapter == ci1Var && ci1Var.d > 0 && i == ((ArrayList) ci1Var.f).size() - 1) {
            return 0;
        }
        return super.d1(i);
    }

    @Override // qga, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d89 adapter = getAdapter();
        yga ygaVar = this.y3;
        e eVar = ygaVar.k1;
        vfa vfaVar = ygaVar.T;
        ffa ffaVar = this.w3;
        if (adapter == vfaVar && getChildCount() > 0) {
            int i = ega.T;
            float d = ffaVar.d();
            if (!Float.isNaN(d) && getMeasuredWidth() > pm.M(60.0f)) {
                if (this.n3 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.n3 = textPaint;
                    textPaint.setTextSize(pm.M(14.0f));
                }
                this.n3.setColor(eve.u0(eve.t6, this.r2));
                int measuredWidth = getMeasuredWidth() - pm.M(60.0f);
                StaticLayout staticLayout = this.o3;
                if (staticLayout == null || staticLayout.getWidth() != measuredWidth) {
                    this.o3 = new StaticLayout(md6.M0(ygaVar.o0() ? eVar != null && lc2.V(eVar.getMessagesController().O0(Long.valueOf(-ygaVar.c1))) ? 2131746164 : 2131746160 : 2131746159, null), this.n3, measuredWidth, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                    this.p3 = 0.0f;
                    this.q3 = measuredWidth;
                    for (int i2 = 0; i2 < this.o3.getLineCount(); i2++) {
                        this.p3 = Math.max(this.p3, this.o3.getLineWidth(i2));
                        this.q3 = Math.min(this.q3, this.o3.getLineLeft(i2));
                    }
                }
                canvas.save();
                dja.q(this.o3.getHeight() + pm.M(64.0f), 2.0f, d, ((getWidth() - this.p3) / 2.0f) - this.q3, canvas);
                this.o3.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
        if (ffaVar.L) {
            float f = ffaVar.M + 0.010666667f;
            ffaVar.M = f;
            if (f >= 1.0f) {
                ffaVar.M = 0.0f;
                ffaVar.L = false;
                ffaVar.K = 0;
            }
            invalidate();
        }
        hm6 hm6Var = this.r3;
        if (hm6Var == null) {
            int currentAccount = eVar.getCurrentAccount();
            hm6[] hm6VarArr = hm6.n;
            if (hm6VarArr[currentAccount] == null) {
                hm6VarArr[currentAccount] = new hm6(currentAccount, (byte) 2);
            }
            hm6Var = hm6VarArr[currentAccount];
            this.r3 = hm6Var;
        }
        hm6Var.f(this);
    }

    @Override // a89, android.view.ViewGroup, android.view.View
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

    @Override // qga
    public final SparseArray getMessageAlphaEnter() {
        return this.y3.F1;
    }

    @Override // qga, a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ffa ffaVar = this.w3;
        this.y3.A(ffaVar, ffaVar.h, this.x3);
        if (ffaVar.y == 0) {
            PhotoViewer.s0().s();
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        f95 f95Var;
        int measuredWidth = getMeasuredWidth();
        ffa ffaVar = this.w3;
        if (measuredWidth > 0 && View.MeasureSpec.getSize(i) != getMeasuredWidth() && (f95Var = ffaVar.O) != null) {
            f95Var.c();
        }
        yga.L1(ffaVar, View.MeasureSpec.getSize(i));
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
            xc4.g(e, true);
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
        yga ygaVar = this.y3;
        if (z && ygaVar.getSelectedTab() == 11 && (eVar = ygaVar.k1) != null) {
            pm.x1(eVar.getParentActivity().getCurrentFocus());
        }
        ygaVar.C();
        d89 adapter = getAdapter();
        kga kgaVar = ygaVar.y;
        if (adapter == kgaVar) {
            ArrayList arrayList = kgaVar.h;
            arrayList.clear();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof nb2) {
                    arrayList.add(((nb2) childAt).getMessageObject());
                }
            }
            rd7.w1(kgaVar.d).i(arrayList, kgaVar.s.c1);
        }
    }
}

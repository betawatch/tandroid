// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i82 extends de0 {
    public final h82 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ trb K;
    public final /* synthetic */ m82 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i82(m82 m82Var, Context context, e eVar, boolean z, trb trbVar) {
        super(context);
        this.L = m82Var;
        this.I = eVar;
        this.J = z;
        this.K = trbVar;
        this.H = new h82(this);
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        m82 m82Var = this.L;
        if (!m82Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        h82 h82Var = this.H;
        h82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        h82Var.a = true;
        h82Var.v = true;
        h82Var.J = this.K;
        Integer num = m82Var.c;
        if (num != null) {
            h82Var.z = num.intValue();
        }
        cv1 cv1Var = m82Var.H;
        if (cv1Var != null) {
            j = cv1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof r3c ? -((r3c) eVar).a : 0L;
        }
        pab.h(j, canvas, this.a, h82Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(xd6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131747536, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}

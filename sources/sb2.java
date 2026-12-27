// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sb2 extends vg0 {
    public final rb2 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ krd N;
    public final /* synthetic */ wb2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb2(wb2 wb2Var, Context context, e eVar, boolean z, krd krdVar) {
        super(context);
        this.O = wb2Var;
        this.L = eVar;
        this.M = z;
        this.N = krdVar;
        this.K = new rb2(this);
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        wb2 wb2Var = this.O;
        if (!wb2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        rb2 rb2Var = this.K;
        rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        rb2Var.a = true;
        rb2Var.v = true;
        rb2Var.J = this.N;
        Integer num = wb2Var.c;
        if (num != null) {
            rb2Var.z = num.intValue();
        }
        rx1 rx1Var = wb2Var.K;
        if (rx1Var != null) {
            j = rx1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof u3e ? -((u3e) eVar).a : 0L;
        }
        dqb.h(j, canvas, this.a, rb2Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(qo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(2131747382, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O.b && this.K.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}

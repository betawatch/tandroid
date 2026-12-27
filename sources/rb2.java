// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rb2 extends vg0 {
    public final qb2 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ bqd N;
    public final /* synthetic */ vb2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(vb2 vb2Var, Context context, e eVar, boolean z, bqd bqdVar) {
        super(context);
        this.O = vb2Var;
        this.L = eVar;
        this.M = z;
        this.N = bqdVar;
        this.K = new qb2(this);
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        vb2 vb2Var = this.O;
        if (!vb2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        qb2 qb2Var = this.K;
        qb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        qb2Var.a = true;
        qb2Var.v = true;
        qb2Var.J = this.N;
        Integer num = vb2Var.c;
        if (num != null) {
            qb2Var.z = num.intValue();
        }
        qx1 qx1Var = vb2Var.K;
        if (qx1Var != null) {
            j = qx1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof h2e ? -((h2e) eVar).a : 0L;
        }
        epb.h(j, canvas, this.a, qb2Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(oo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, oo6.M0(2131747382, null)));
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

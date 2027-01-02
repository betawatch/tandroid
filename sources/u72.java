// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u72 extends vf0 {
    public final t72 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ ave N;
    public final /* synthetic */ x72 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u72(x72 x72Var, Context context, e eVar, boolean z, ave aveVar) {
        super(context);
        this.O = x72Var;
        this.L = eVar;
        this.M = z;
        this.N = aveVar;
        this.K = new t72(this);
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        x72 x72Var = this.O;
        if (!x72Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        t72 t72Var = this.K;
        t72Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        t72Var.a = true;
        t72Var.v = true;
        t72Var.J = this.N;
        Integer num = x72Var.c;
        if (num != null) {
            t72Var.z = num.intValue();
        }
        ku1 ku1Var = x72Var.K;
        if (ku1Var != null) {
            j = ku1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof n6f ? -((n6f) eVar).a : 0L;
        }
        c4b.h(j, canvas, this.a, t72Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(md6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0(2131747349, null)));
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

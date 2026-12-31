// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l82 extends wf0 {
    public final k82 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ wue N;
    public final /* synthetic */ o82 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(o82 o82Var, Context context, e eVar, boolean z, wue wueVar) {
        super(context);
        this.O = o82Var;
        this.L = eVar;
        this.M = z;
        this.N = wueVar;
        this.K = new k82(this);
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        o82 o82Var = this.O;
        if (!o82Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        k82 k82Var = this.K;
        k82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        k82Var.a = true;
        k82Var.v = true;
        k82Var.J = this.N;
        Integer num = o82Var.c;
        if (num != null) {
            k82Var.z = num.intValue();
        }
        wu1 wu1Var = o82Var.K;
        if (wu1Var != null) {
            j = wu1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof l6f ? -((l6f) eVar).a : 0L;
        }
        h9b.h(j, canvas, this.a, k82Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(rf6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, rf6.M0(2131747349, null)));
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

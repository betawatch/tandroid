// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r92 extends cg0 {
    public final q92 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ wie N;
    public final /* synthetic */ u92 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r92(u92 u92Var, Context context, e eVar, boolean z, wie wieVar) {
        super(context);
        this.O = u92Var;
        this.L = eVar;
        this.M = z;
        this.N = wieVar;
        this.K = new q92(this);
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        u92 u92Var = this.O;
        if (!u92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        q92 q92Var = this.K;
        q92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        q92Var.a = true;
        q92Var.v = true;
        q92Var.J = this.N;
        Integer num = u92Var.c;
        if (num != null) {
            q92Var.z = num.intValue();
        }
        yv1 yv1Var = u92Var.K;
        if (yv1Var != null) {
            j = yv1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof uue ? -((uue) eVar).a : 0L;
        }
        teb.h(j, canvas, this.a, q92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(ki6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131747382, null)));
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

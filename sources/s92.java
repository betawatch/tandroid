// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s92 extends cg0 {
    public final r92 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ ule N;
    public final /* synthetic */ v92 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(v92 v92Var, Context context, e eVar, boolean z, ule uleVar) {
        super(context);
        this.O = v92Var;
        this.L = eVar;
        this.M = z;
        this.N = uleVar;
        this.K = new r92(this);
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        v92 v92Var = this.O;
        if (!v92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        r92 r92Var = this.K;
        r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        r92Var.a = true;
        r92Var.v = true;
        r92Var.J = this.N;
        Integer num = v92Var.c;
        if (num != null) {
            r92Var.z = num.intValue();
        }
        yv1 yv1Var = v92Var.K;
        if (yv1Var != null) {
            j = yv1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof xxe ? -((xxe) eVar).a : 0L;
        }
        mgb.h(j, canvas, this.a, r92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(fj6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131747349, null)));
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

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c92 extends ne0 {
    public final b92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ atb K;
    public final /* synthetic */ g92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c92(g92 g92Var, Context context, e eVar, boolean z, atb atbVar) {
        super(context);
        this.L = g92Var;
        this.I = eVar;
        this.J = z;
        this.K = atbVar;
        this.H = new b92(this);
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        g92 g92Var = this.L;
        if (!g92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        b92 b92Var = this.H;
        b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        b92Var.a = true;
        b92Var.v = true;
        b92Var.J = this.K;
        Integer num = g92Var.c;
        if (num != null) {
            b92Var.z = num.intValue();
        }
        ov1 ov1Var = g92Var.H;
        if (ov1Var != null) {
            j = ov1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof y4c ? -((y4c) eVar).a : 0L;
        }
        vbb.h(j, canvas, this.a, b92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(ue6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(2131747531, null)));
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

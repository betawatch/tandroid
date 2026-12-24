// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ac2 extends yg0 {
    public final zb2 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ h8c N;
    public final /* synthetic */ ec2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(ec2 ec2Var, Context context, e eVar, boolean z, h8c h8cVar) {
        super(context);
        this.O = ec2Var;
        this.L = eVar;
        this.M = z;
        this.N = h8cVar;
        this.K = new zb2(this);
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        ec2 ec2Var = this.O;
        if (!ec2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        zb2 zb2Var = this.K;
        zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        zb2Var.a = true;
        zb2Var.v = true;
        zb2Var.J = this.N;
        Integer num = ec2Var.c;
        if (num != null) {
            zb2Var.z = num.intValue();
        }
        yx1 yx1Var = ec2Var.K;
        if (yx1Var != null) {
            j = yx1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof qkc ? -((qkc) eVar).a : 0L;
        }
        kqb.h(j, canvas, this.a, zb2Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(xo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(2131747379, null)));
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

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e92 extends df0 {
    public final d92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ wqb K;
    public final /* synthetic */ i92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e92(i92 i92Var, Context context, e eVar, boolean z, wqb wqbVar) {
        super(context);
        this.L = i92Var;
        this.I = eVar;
        this.J = z;
        this.K = wqbVar;
        this.H = new d92(this);
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        i92 i92Var = this.L;
        if (!i92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        d92 d92Var = this.H;
        d92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        d92Var.a = true;
        d92Var.v = true;
        d92Var.J = this.K;
        Integer num = i92Var.c;
        if (num != null) {
            d92Var.z = num.intValue();
        }
        zv1 zv1Var = i92Var.H;
        if (zv1Var != null) {
            j = zv1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof u2c ? -((u2c) eVar).a : 0L;
        }
        q9b.h(j, canvas, this.a, d92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(nd6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0(2131747512, null)));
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

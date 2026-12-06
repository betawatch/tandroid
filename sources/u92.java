// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u92 extends gf0 {
    public final t92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ nvb K;
    public final /* synthetic */ y92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(y92 y92Var, Context context, e eVar, boolean z, nvb nvbVar) {
        super(context);
        this.L = y92Var;
        this.I = eVar;
        this.J = z;
        this.K = nvbVar;
        this.H = new t92(this);
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        y92 y92Var = this.L;
        if (!y92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        t92 t92Var = this.H;
        t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        t92Var.a = true;
        t92Var.v = true;
        t92Var.J = this.K;
        Integer num = y92Var.c;
        if (num != null) {
            t92Var.z = num.intValue();
        }
        gw1 gw1Var = y92Var.H;
        if (gw1Var != null) {
            j = gw1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof l7c ? -((l7c) eVar).a : 0L;
        }
        meb.h(j, canvas, this.a, t92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(fg6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131747492, null)));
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

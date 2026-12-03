// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q92 extends bf0 {
    public final p92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ stb K;
    public final /* synthetic */ u92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(u92 u92Var, Context context, e eVar, boolean z, stb stbVar) {
        super(context);
        this.L = u92Var;
        this.I = eVar;
        this.J = z;
        this.K = stbVar;
        this.H = new p92(this);
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        u92 u92Var = this.L;
        if (!u92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        p92 p92Var = this.H;
        p92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        p92Var.a = true;
        p92Var.v = true;
        p92Var.J = this.K;
        Integer num = u92Var.c;
        if (num != null) {
            p92Var.z = num.intValue();
        }
        cw1 cw1Var = u92Var.H;
        if (cw1Var != null) {
            j = cw1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof r5c ? -((r5c) eVar).a : 0L;
        }
        ocb.h(j, canvas, this.a, p92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(qf6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qf6.M0(2131747531, null)));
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

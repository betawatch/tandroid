// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p92 extends af0 {
    public final o92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ stb K;
    public final /* synthetic */ t92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p92(t92 t92Var, Context context, e eVar, boolean z, stb stbVar) {
        super(context);
        this.L = t92Var;
        this.I = eVar;
        this.J = z;
        this.K = stbVar;
        this.H = new o92(this);
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        t92 t92Var = this.L;
        if (!t92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        o92 o92Var = this.H;
        o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        o92Var.a = true;
        o92Var.v = true;
        o92Var.J = this.K;
        Integer num = t92Var.c;
        if (num != null) {
            o92Var.z = num.intValue();
        }
        bw1 bw1Var = t92Var.H;
        if (bw1Var != null) {
            j = bw1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof r5c ? -((r5c) eVar).a : 0L;
        }
        ncb.h(j, canvas, this.a, o92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(pf6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, pf6.M0(2131747531, null)));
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

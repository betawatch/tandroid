package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k extends z2d {
    public final /* synthetic */ ow A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ow owVar, Activity activity) {
        super(activity);
        this.A0 = owVar;
    }

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o oVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            oVar.j0.requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            oVar.j0.requestDisallowInterceptTouchEvent(false);
        }
        oVar.h();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // z2d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o oVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            oVar.j0.requestDisallowInterceptTouchEvent(true);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        oVar.j0.requestDisallowInterceptTouchEvent(false);
        return onTouchEvent;
    }
}

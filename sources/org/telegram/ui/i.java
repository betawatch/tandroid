package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i extends dff {
    public final /* synthetic */ yw A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(yw ywVar, Activity activity) {
        super(activity);
        this.A0 = ywVar;
    }

    @Override // dff, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l lVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            lVar.j0.requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            lVar.j0.requestDisallowInterceptTouchEvent(false);
        }
        lVar.h();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // dff, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l lVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            lVar.j0.requestDisallowInterceptTouchEvent(true);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        lVar.j0.requestDisallowInterceptTouchEvent(false);
        return onTouchEvent;
    }
}

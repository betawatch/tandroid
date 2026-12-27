package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k extends ane {
    public final /* synthetic */ mx A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(mx mxVar, Activity activity) {
        super(activity);
        this.A0 = mxVar;
    }

    @Override // ane, android.view.ViewGroup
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

    @Override // ane, android.view.View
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

package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k extends j5d {
    public final /* synthetic */ ox A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ox oxVar, Activity activity) {
        super(activity);
        this.A0 = oxVar;
    }

    @Override // j5d, android.view.ViewGroup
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

    @Override // j5d, android.view.View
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

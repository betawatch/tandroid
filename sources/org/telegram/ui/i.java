package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i extends erf {
    public final /* synthetic */ vw A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(vw vwVar, Activity activity) {
        super(activity);
        this.A0 = vwVar;
    }

    @Override // erf, android.view.ViewGroup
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

    @Override // erf, android.view.View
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

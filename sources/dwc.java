// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dwc extends lm3 {
    public final /* synthetic */ ewc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwc(ewc ewcVar, Context context) {
        super(context);
        this.M = ewcVar;
    }

    @Override // lm3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}

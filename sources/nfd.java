// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nfd extends ks3 {
    public final /* synthetic */ ofd P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfd(ofd ofdVar, Context context) {
        super(context);
        this.P = ofdVar;
    }

    @Override // ks3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}

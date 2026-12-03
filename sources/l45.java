// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu b;

    public /* synthetic */ l45(fu fuVar, byte b) {
        this.a = b;
        this.b = fuVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        fu fuVar = this.b;
        switch (b) {
            case 0:
                return fuVar.c(motionEvent);
            default:
                return fuVar.d(motionEvent);
        }
    }
}

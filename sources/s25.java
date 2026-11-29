// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s25 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su b;

    public /* synthetic */ s25(su suVar, byte b) {
        this.a = b;
        this.b = suVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        su suVar = this.b;
        switch (b) {
            case 0:
                return suVar.c(motionEvent);
            default:
                return suVar.d(motionEvent);
        }
    }
}

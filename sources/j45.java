// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu b;

    public /* synthetic */ j45(eu euVar, byte b) {
        this.a = b;
        this.b = euVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        eu euVar = this.b;
        switch (b) {
            case 0:
                return euVar.c(motionEvent);
            default:
                return euVar.d(motionEvent);
        }
    }
}

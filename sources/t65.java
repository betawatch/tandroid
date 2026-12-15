// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7a b;

    public /* synthetic */ t65(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                return j7aVar.c(motionEvent);
            default:
                return j7aVar.d(motionEvent);
        }
    }
}

// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

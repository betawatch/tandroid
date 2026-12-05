// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu b;

    public /* synthetic */ t45(fu fuVar, byte b) {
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

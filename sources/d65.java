// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu b;

    public /* synthetic */ d65(pu puVar, byte b) {
        this.a = b;
        this.b = puVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        pu puVar = this.b;
        switch (b) {
            case 0:
                return puVar.c(motionEvent);
            default:
                return puVar.d(motionEvent);
        }
    }
}

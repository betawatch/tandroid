// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m85 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;

    public /* synthetic */ m85(u6a u6aVar, byte b) {
        this.a = b;
        this.b = u6aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                return u6aVar.c(motionEvent);
            default:
                return u6aVar.d(motionEvent);
        }
    }
}

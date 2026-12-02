// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt b;

    public /* synthetic */ p35(rt rtVar, byte b) {
        this.a = b;
        this.b = rtVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        rt rtVar = this.b;
        switch (b) {
            case 0:
                return rtVar.c(motionEvent);
            default:
                return rtVar.d(motionEvent);
        }
    }
}

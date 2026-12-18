// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfa b;

    public /* synthetic */ mb5(gfa gfaVar, byte b) {
        this.a = b;
        this.b = gfaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        gfa gfaVar = this.b;
        switch (b) {
            case 0:
                return gfaVar.c(motionEvent);
            default:
                return gfaVar.d(motionEvent);
        }
    }
}

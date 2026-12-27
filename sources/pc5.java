// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pga b;

    public /* synthetic */ pc5(pga pgaVar, byte b) {
        this.a = b;
        this.b = pgaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        pga pgaVar = this.b;
        switch (b) {
            case 0:
                return pgaVar.c(motionEvent);
            default:
                return pgaVar.d(motionEvent);
        }
    }
}

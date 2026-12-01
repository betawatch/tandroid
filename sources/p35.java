// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

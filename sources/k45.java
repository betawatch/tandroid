// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k45 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu b;

    public /* synthetic */ k45(eu euVar, byte b) {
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

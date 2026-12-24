// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g75 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9a b;

    public /* synthetic */ g75(k9a k9aVar, byte b) {
        this.a = b;
        this.b = k9aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        k9a k9aVar = this.b;
        switch (b) {
            case 0:
                return k9aVar.c(motionEvent);
            default:
                return k9aVar.d(motionEvent);
        }
    }
}

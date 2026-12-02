// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

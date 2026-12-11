// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6a b;

    public /* synthetic */ d65(f6a f6aVar, byte b) {
        this.a = b;
        this.b = f6aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        f6a f6aVar = this.b;
        switch (b) {
            case 0:
                return f6aVar.c(motionEvent);
            default:
                return f6aVar.d(motionEvent);
        }
    }
}

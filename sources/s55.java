// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o2a b;

    public /* synthetic */ s55(o2a o2aVar, byte b) {
        this.a = b;
        this.b = o2aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        o2a o2aVar = this.b;
        switch (b) {
            case 0:
                return o2aVar.c(motionEvent);
            default:
                return o2aVar.d(motionEvent);
        }
    }
}

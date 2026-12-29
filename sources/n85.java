// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n85 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8a b;

    public /* synthetic */ n85(p8a p8aVar, byte b) {
        this.a = b;
        this.b = p8aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        p8a p8aVar = this.b;
        switch (b) {
            case 0:
                return p8aVar.c(motionEvent);
            default:
                return p8aVar.d(motionEvent);
        }
    }
}

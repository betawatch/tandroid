// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

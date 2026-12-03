// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d43 implements mu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((vb1) obj2).resumeWith(gfcVar);
                break;
        }
        return gfcVar;
    }
}

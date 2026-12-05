// default package

import android.os.CancellationSignal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d43 implements vu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((CancellationSignal) obj2).cancel();
                break;
            default:
                ((wb1) obj2).resumeWith(vgcVar);
                break;
        }
        return vgcVar;
    }
}

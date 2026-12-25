// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e6c extends OrientationHelper {
    public final /* synthetic */ g6c a;

    public e6c(g6c g6cVar) {
        this.a = g6cVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        g6c g6cVar = this.a;
        if (g6cVar.x) {
            return;
        }
        g6cVar.f();
    }
}

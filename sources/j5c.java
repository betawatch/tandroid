// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j5c extends OrientationHelper {
    public final /* synthetic */ l5c a;

    public j5c(l5c l5cVar) {
        this.a = l5cVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        l5c l5cVar = this.a;
        if (l5cVar.x) {
            return;
        }
        l5cVar.f();
    }
}

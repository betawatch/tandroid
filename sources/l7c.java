// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class l7c extends OrientationHelper {
    public final /* synthetic */ n7c a;

    public l7c(n7c n7cVar) {
        this.a = n7cVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        n7c n7cVar = this.a;
        if (n7cVar.x) {
            return;
        }
        n7cVar.f();
    }
}

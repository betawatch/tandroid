// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rub extends OrientationHelper {
    public final /* synthetic */ tub a;

    public rub(tub tubVar) {
        this.a = tubVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        tub tubVar = this.a;
        if (tubVar.x) {
            return;
        }
        tubVar.f();
    }
}

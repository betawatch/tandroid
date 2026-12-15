// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fxb extends OrientationHelper {
    public final /* synthetic */ hxb a;

    public fxb(hxb hxbVar) {
        this.a = hxbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        hxb hxbVar = this.a;
        if (hxbVar.x) {
            return;
        }
        hxbVar.f();
    }
}

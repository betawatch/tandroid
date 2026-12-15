// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hxb extends OrientationHelper {
    public final /* synthetic */ jxb a;

    public hxb(jxb jxbVar) {
        this.a = jxbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        jxb jxbVar = this.a;
        if (jxbVar.x) {
            return;
        }
        jxbVar.f();
    }
}

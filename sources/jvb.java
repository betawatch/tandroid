// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jvb extends OrientationHelper {
    public final /* synthetic */ lvb a;

    public jvb(lvb lvbVar) {
        this.a = lvbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        lvb lvbVar = this.a;
        if (lvbVar.x) {
            return;
        }
        lvbVar.f();
    }
}

// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class esb extends OrientationHelper {
    public final /* synthetic */ gsb a;

    public esb(gsb gsbVar) {
        this.a = gsbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        gsb gsbVar = this.a;
        if (gsbVar.x) {
            return;
        }
        gsbVar.f();
    }
}

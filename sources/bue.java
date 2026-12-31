// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bue extends OrientationHelper {
    public final /* synthetic */ due a;

    public bue(due dueVar) {
        this.a = dueVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        due dueVar = this.a;
        if (dueVar.x) {
            return;
        }
        dueVar.f();
    }
}

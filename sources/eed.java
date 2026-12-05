// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class eed extends wdd {
    public final WeakReference c;

    public eed(ged gedVar) {
        super((byte) 1);
        this.c = new WeakReference(gedVar);
    }

    @Override // wdd
    public final void U(zfd zfdVar) {
        ged gedVar = (ged) this.c.get();
        if (gedVar == null) {
            return;
        }
        ced cedVar = new ced(this, gedVar, gedVar, zfdVar);
        hed hedVar = gedVar.a.e;
        hedVar.sendMessage(hedVar.obtainMessage(1, cedVar));
    }
}

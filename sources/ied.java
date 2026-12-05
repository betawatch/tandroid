// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ied extends ccf {
    public final WeakReference a;

    public ied(jed jedVar) {
        this.a = new WeakReference(jedVar);
    }

    @Override // ccf
    public final void a() {
        jed jedVar = (jed) this.a.get();
        if (jedVar == null) {
            return;
        }
        jedVar.g();
    }
}

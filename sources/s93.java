// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s93 extends w26 implements ju4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s93(na3 na3Var, byte b) {
        super(0);
        this.b = b;
        this.c = na3Var;
    }

    @Override // ju4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((wf4) this.c.j.getValue()).c;
            default:
                tf4 tf4Var = this.c.a;
                File canonicalFile = ((File) tf4Var.c.invoke()).getCanonicalFile();
                synchronized (tf4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = tf4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new wf4(canonicalFile, tf4Var.a, (hv5) tf4Var.b.invoke(canonicalFile), new sf4(canonicalFile, (byte) 0));
        }
    }
}

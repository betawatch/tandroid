// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ub3 extends va6 implements vz4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pc3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub3(pc3 pc3Var, byte b) {
        super(0);
        this.b = b;
        this.c = pc3Var;
    }

    @Override // vz4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((uk4) this.c.j.getValue()).c;
            default:
                rk4 rk4Var = this.c.a;
                File canonicalFile = ((File) rk4Var.c.invoke()).getCanonicalFile();
                synchronized (rk4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = rk4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new uk4(canonicalFile, rk4Var.a, (c36) rk4Var.b.invoke(canonicalFile), new qk4(canonicalFile, (byte) 0));
        }
    }
}

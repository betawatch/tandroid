// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b93 extends x06 implements us4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b93(w93 w93Var, byte b) {
        super(0);
        this.b = b;
        this.c = w93Var;
    }

    @Override // us4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((he4) this.c.j.getValue()).c;
            default:
                ee4 ee4Var = this.c.a;
                File canonicalFile = ((File) ee4Var.c.invoke()).getCanonicalFile();
                synchronized (ee4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ee4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new he4(canonicalFile, ee4Var.a, (it5) ee4Var.b.invoke(canonicalFile), new de4(canonicalFile, (byte) 0));
        }
    }
}

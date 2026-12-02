// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class s93 extends x26 implements ku4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ na3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s93(na3 na3Var, byte b) {
        super(0);
        this.b = b;
        this.c = na3Var;
    }

    @Override // ku4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((xf4) this.c.j.getValue()).c;
            default:
                uf4 uf4Var = this.c.a;
                File canonicalFile = ((File) uf4Var.c.invoke()).getCanonicalFile();
                synchronized (uf4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = uf4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new xf4(canonicalFile, uf4Var.a, (iv5) uf4Var.b.invoke(canonicalFile), new tf4(canonicalFile, (byte) 0));
        }
    }
}

// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ja3 extends c66 implements yv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja3(eb3 eb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = eb3Var;
    }

    @Override // yv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ch4) this.c.j.getValue()).c;
            default:
                zg4 zg4Var = this.c.a;
                File canonicalFile = ((File) zg4Var.c.invoke()).getCanonicalFile();
                synchronized (zg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = zg4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new ch4(canonicalFile, zg4Var.a, (ky5) zg4Var.b.invoke(canonicalFile), new yg4(canonicalFile, (byte) 0));
        }
    }
}

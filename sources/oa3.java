// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oa3 extends l56 implements ov4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa3(jb3 jb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = jb3Var;
    }

    @Override // ov4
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
                return new ch4(canonicalFile, zg4Var.a, (ux5) zg4Var.b.invoke(canonicalFile), new yg4(canonicalFile, (byte) 0));
        }
    }
}

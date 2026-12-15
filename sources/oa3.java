// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oa3 extends n56 implements qv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa3(jb3 jb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = jb3Var;
    }

    @Override // qv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((eh4) this.c.j.getValue()).c;
            default:
                bh4 bh4Var = this.c.a;
                File canonicalFile = ((File) bh4Var.c.invoke()).getCanonicalFile();
                synchronized (bh4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = bh4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new eh4(canonicalFile, bh4Var.a, (wx5) bh4Var.b.invoke(canonicalFile), new ah4(canonicalFile, (byte) 0));
        }
    }
}

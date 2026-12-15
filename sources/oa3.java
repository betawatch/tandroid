// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oa3 extends q56 implements tv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa3(jb3 jb3Var, byte b) {
        super(0);
        this.b = b;
        this.c = jb3Var;
    }

    @Override // tv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((fh4) this.c.j.getValue()).c;
            default:
                ch4 ch4Var = this.c.a;
                File canonicalFile = ((File) ch4Var.c.invoke()).getCanonicalFile();
                synchronized (ch4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ch4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new fh4(canonicalFile, ch4Var.a, (zx5) ch4Var.b.invoke(canonicalFile), new bh4(canonicalFile, (byte) 0));
        }
    }
}

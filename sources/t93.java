// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t93 extends x56 implements uw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t93(oa3 oa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = oa3Var;
    }

    @Override // uw4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((yh4) this.c.j.getValue()).c;
            default:
                vh4 vh4Var = this.c.a;
                File canonicalFile = ((File) vh4Var.c.invoke()).getCanonicalFile();
                synchronized (vh4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = vh4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new yh4(canonicalFile, vh4Var.a, (ny5) vh4Var.b.invoke(canonicalFile), new uh4(canonicalFile, (byte) 0));
        }
    }
}

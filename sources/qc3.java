// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qc3 extends vb6 implements u05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ld3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qc3(ld3 ld3Var, byte b) {
        super(0);
        this.b = b;
        this.c = ld3Var;
    }

    @Override // u05
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((rl4) this.c.j.getValue()).c;
            default:
                ol4 ol4Var = this.c.a;
                File canonicalFile = ((File) ol4Var.c.invoke()).getCanonicalFile();
                synchronized (ol4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = ol4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new rl4(canonicalFile, ol4Var.a, (b46) ol4Var.b.invoke(canonicalFile), new nl4(canonicalFile, (byte) 0));
        }
    }
}

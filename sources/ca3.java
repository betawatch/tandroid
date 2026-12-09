// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ca3 extends s46 implements dv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca3(xa3 xa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = xa3Var;
    }

    @Override // dv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((pg4) this.c.j.getValue()).c;
            default:
                mg4 mg4Var = this.c.a;
                File canonicalFile = ((File) mg4Var.c.invoke()).getCanonicalFile();
                synchronized (mg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = mg4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new pg4(canonicalFile, mg4Var.a, (ax5) mg4Var.b.invoke(canonicalFile), new lg4(canonicalFile, (byte) 0));
        }
    }
}

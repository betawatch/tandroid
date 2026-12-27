// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pc3 extends tb6 implements t05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kd3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc3(kd3 kd3Var, byte b) {
        super(0);
        this.b = b;
        this.c = kd3Var;
    }

    @Override // t05
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ql4) this.c.j.getValue()).c;
            default:
                nl4 nl4Var = this.c.a;
                File canonicalFile = ((File) nl4Var.c.invoke()).getCanonicalFile();
                synchronized (nl4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = nl4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new ql4(canonicalFile, nl4Var.a, (z36) nl4Var.b.invoke(canonicalFile), new ml4(canonicalFile, (byte) 0));
        }
    }
}

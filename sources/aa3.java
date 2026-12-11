// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aa3 extends p46 implements bv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ va3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aa3(va3 va3Var, byte b) {
        super(0);
        this.b = b;
        this.c = va3Var;
    }

    @Override // bv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((og4) this.c.j.getValue()).c;
            default:
                lg4 lg4Var = this.c.a;
                File canonicalFile = ((File) lg4Var.c.invoke()).getCanonicalFile();
                synchronized (lg4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = lg4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new og4(canonicalFile, lg4Var.a, (yw5) lg4Var.b.invoke(canonicalFile), new kg4(canonicalFile, (byte) 0));
        }
    }
}

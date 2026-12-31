// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f83 extends n26 implements fu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a93 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f83(a93 a93Var, byte b) {
        super(0);
        this.b = b;
        this.c = a93Var;
    }

    @Override // fu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((vf4) this.c.j.getValue()).c;
            default:
                sf4 sf4Var = this.c.a;
                File canonicalFile = ((File) sf4Var.c.invoke()).getCanonicalFile();
                synchronized (sf4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = sf4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new vf4(canonicalFile, sf4Var.a, (ev5) sf4Var.b.invoke(canonicalFile), new rf4(canonicalFile, (byte) 0));
        }
    }
}

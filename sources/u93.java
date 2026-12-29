// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u93 extends y56 implements vw4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(pa3 pa3Var, byte b) {
        super(0);
        this.b = b;
        this.c = pa3Var;
    }

    @Override // vw4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((zh4) this.c.j.getValue()).c;
            default:
                wh4 wh4Var = this.c.a;
                File canonicalFile = ((File) wh4Var.c.invoke()).getCanonicalFile();
                synchronized (wh4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = wh4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new zh4(canonicalFile, wh4Var.a, (oy5) wh4Var.b.invoke(canonicalFile), new vh4(canonicalFile, (byte) 0));
        }
    }
}

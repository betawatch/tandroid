// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c83 extends c06 implements ps4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c83(x83 x83Var, byte b) {
        super(0);
        this.b = b;
        this.c = x83Var;
    }

    @Override // ps4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ae4) this.c.j.getValue()).c;
            default:
                xd4 xd4Var = this.c.a;
                File canonicalFile = ((File) xd4Var.c.invoke()).getCanonicalFile();
                synchronized (xd4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = xd4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new ae4(canonicalFile, xd4Var.a, (ns5) xd4Var.b.invoke(canonicalFile), new wd4(canonicalFile, (byte) 0));
        }
    }
}

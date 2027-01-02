// default package

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b73 extends k06 implements ls4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b73(w73 w73Var, byte b) {
        super(0);
        this.b = b;
        this.c = w73Var;
    }

    @Override // ls4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return ((ce4) this.c.j.getValue()).c;
            default:
                zd4 zd4Var = this.c.a;
                File canonicalFile = ((File) zd4Var.c.invoke()).getCanonicalFile();
                synchronized (zd4.e) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = zd4.d;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new ce4(canonicalFile, zd4Var.a, (ft5) zd4Var.b.invoke(canonicalFile), new yd4(canonicalFile, (byte) 0));
        }
    }
}

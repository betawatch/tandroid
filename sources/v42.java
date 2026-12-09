// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l52 b;

    public /* synthetic */ v42(l52 l52Var, byte b) {
        this.a = b;
        this.b = l52Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        l52 l52Var = this.b;
        e52 e52Var = (e52) obj;
        e52 e52Var2 = (e52) obj2;
        switch (b) {
            case 0:
                File file = e52Var.f;
                if (file != null) {
                    if (e52Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != e52Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || l52Var.q0) {
                            return e52Var.f.getName().compareToIgnoreCase(e52Var2.f.getName());
                        }
                        long lastModified = e52Var.f.lastModified();
                        long lastModified2 = e52Var2.f.lastModified();
                        if (lastModified == lastModified2) {
                            return 0;
                        }
                        if (lastModified <= lastModified2) {
                            return 1;
                        }
                    }
                }
                return -1;
            default:
                if (l52Var.q0) {
                    return e52Var.f.getName().compareToIgnoreCase(e52Var2.f.getName());
                }
                long lastModified3 = e52Var.f.lastModified();
                long lastModified4 = e52Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

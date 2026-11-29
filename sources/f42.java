// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v42 b;

    public /* synthetic */ f42(v42 v42Var, byte b) {
        this.a = b;
        this.b = v42Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        v42 v42Var = this.b;
        o42 o42Var = (o42) obj;
        o42 o42Var2 = (o42) obj2;
        switch (b) {
            case 0:
                File file = o42Var.f;
                if (file != null) {
                    if (o42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != o42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || v42Var.d0) {
                            return o42Var.f.getName().compareToIgnoreCase(o42Var2.f.getName());
                        }
                        long lastModified = o42Var.f.lastModified();
                        long lastModified2 = o42Var2.f.lastModified();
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
                if (v42Var.d0) {
                    return o42Var.f.getName().compareToIgnoreCase(o42Var2.f.getName());
                }
                long lastModified3 = o42Var.f.lastModified();
                long lastModified4 = o42Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

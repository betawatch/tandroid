// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c52 b;

    public /* synthetic */ m42(c52 c52Var, byte b) {
        this.a = b;
        this.b = c52Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        c52 c52Var = this.b;
        v42 v42Var = (v42) obj;
        v42 v42Var2 = (v42) obj2;
        switch (b) {
            case 0:
                File file = v42Var.f;
                if (file != null) {
                    if (v42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != v42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || c52Var.q0) {
                            return v42Var.f.getName().compareToIgnoreCase(v42Var2.f.getName());
                        }
                        long lastModified = v42Var.f.lastModified();
                        long lastModified2 = v42Var2.f.lastModified();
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
                if (c52Var.q0) {
                    return v42Var.f.getName().compareToIgnoreCase(v42Var2.f.getName());
                }
                long lastModified3 = v42Var.f.lastModified();
                long lastModified4 = v42Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

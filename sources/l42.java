// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b52 b;

    public /* synthetic */ l42(b52 b52Var, byte b) {
        this.a = b;
        this.b = b52Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        b52 b52Var = this.b;
        u42 u42Var = (u42) obj;
        u42 u42Var2 = (u42) obj2;
        switch (b) {
            case 0:
                File file = u42Var.f;
                if (file != null) {
                    if (u42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != u42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || b52Var.q0) {
                            return u42Var.f.getName().compareToIgnoreCase(u42Var2.f.getName());
                        }
                        long lastModified = u42Var.f.lastModified();
                        long lastModified2 = u42Var2.f.lastModified();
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
                if (b52Var.q0) {
                    return u42Var.f.getName().compareToIgnoreCase(u42Var2.f.getName());
                }
                long lastModified3 = u42Var.f.lastModified();
                long lastModified4 = u42Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

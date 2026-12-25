// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o62 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e72 b;

    public /* synthetic */ o62(e72 e72Var, byte b) {
        this.a = b;
        this.b = e72Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        e72 e72Var = this.b;
        x62 x62Var = (x62) obj;
        x62 x62Var2 = (x62) obj2;
        switch (b) {
            case 0:
                File file = x62Var.f;
                if (file != null) {
                    if (x62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != x62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || e72Var.t0) {
                            return x62Var.f.getName().compareToIgnoreCase(x62Var2.f.getName());
                        }
                        long lastModified = x62Var.f.lastModified();
                        long lastModified2 = x62Var2.f.lastModified();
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
                if (e72Var.t0) {
                    return x62Var.f.getName().compareToIgnoreCase(x62Var2.f.getName());
                }
                long lastModified3 = x62Var.f.lastModified();
                long lastModified4 = x62Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

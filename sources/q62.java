// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q62 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g72 b;

    public /* synthetic */ q62(g72 g72Var, byte b) {
        this.a = b;
        this.b = g72Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        g72 g72Var = this.b;
        z62 z62Var = (z62) obj;
        z62 z62Var2 = (z62) obj2;
        switch (b) {
            case 0:
                File file = z62Var.f;
                if (file != null) {
                    if (z62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != z62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || g72Var.t0) {
                            return z62Var.f.getName().compareToIgnoreCase(z62Var2.f.getName());
                        }
                        long lastModified = z62Var.f.lastModified();
                        long lastModified2 = z62Var2.f.lastModified();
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
                if (g72Var.t0) {
                    return z62Var.f.getName().compareToIgnoreCase(z62Var2.f.getName());
                }
                long lastModified3 = z62Var.f.lastModified();
                long lastModified4 = z62Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

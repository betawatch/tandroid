// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t52 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j62 b;

    public /* synthetic */ t52(j62 j62Var, byte b) {
        this.a = b;
        this.b = j62Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        j62 j62Var = this.b;
        c62 c62Var = (c62) obj;
        c62 c62Var2 = (c62) obj2;
        switch (b) {
            case 0:
                File file = c62Var.f;
                if (file != null) {
                    if (c62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != c62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || j62Var.t0) {
                            return c62Var.f.getName().compareToIgnoreCase(c62Var2.f.getName());
                        }
                        long lastModified = c62Var.f.lastModified();
                        long lastModified2 = c62Var2.f.lastModified();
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
                if (j62Var.t0) {
                    return c62Var.f.getName().compareToIgnoreCase(c62Var2.f.getName());
                }
                long lastModified3 = c62Var.f.lastModified();
                long lastModified4 = c62Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

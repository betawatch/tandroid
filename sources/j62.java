// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j62 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z62 b;

    public /* synthetic */ j62(z62 z62Var, byte b) {
        this.a = b;
        this.b = z62Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        z62 z62Var = this.b;
        s62 s62Var = (s62) obj;
        s62 s62Var2 = (s62) obj2;
        switch (b) {
            case 0:
                File file = s62Var.f;
                if (file != null) {
                    if (s62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != s62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || z62Var.t0) {
                            return s62Var.f.getName().compareToIgnoreCase(s62Var2.f.getName());
                        }
                        long lastModified = s62Var.f.lastModified();
                        long lastModified2 = s62Var2.f.lastModified();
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
                if (z62Var.t0) {
                    return s62Var.f.getName().compareToIgnoreCase(s62Var2.f.getName());
                }
                long lastModified3 = s62Var.f.lastModified();
                long lastModified4 = s62Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i62 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y62 b;

    public /* synthetic */ i62(y62 y62Var, byte b) {
        this.a = b;
        this.b = y62Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        y62 y62Var = this.b;
        r62 r62Var = (r62) obj;
        r62 r62Var2 = (r62) obj2;
        switch (b) {
            case 0:
                File file = r62Var.f;
                if (file != null) {
                    if (r62Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != r62Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || y62Var.t0) {
                            return r62Var.f.getName().compareToIgnoreCase(r62Var2.f.getName());
                        }
                        long lastModified = r62Var.f.lastModified();
                        long lastModified2 = r62Var2.f.lastModified();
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
                if (y62Var.t0) {
                    return r62Var.f.getName().compareToIgnoreCase(r62Var2.f.getName());
                }
                long lastModified3 = r62Var.f.lastModified();
                long lastModified4 = r62Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

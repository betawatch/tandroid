// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h52 b;

    public /* synthetic */ r42(h52 h52Var, byte b) {
        this.a = b;
        this.b = h52Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        h52 h52Var = this.b;
        a52 a52Var = (a52) obj;
        a52 a52Var2 = (a52) obj2;
        switch (b) {
            case 0:
                File file = a52Var.f;
                if (file != null) {
                    if (a52Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != a52Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || h52Var.q0) {
                            return a52Var.f.getName().compareToIgnoreCase(a52Var2.f.getName());
                        }
                        long lastModified = a52Var.f.lastModified();
                        long lastModified2 = a52Var2.f.lastModified();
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
                if (h52Var.q0) {
                    return a52Var.f.getName().compareToIgnoreCase(a52Var2.f.getName());
                }
                long lastModified3 = a52Var.f.lastModified();
                long lastModified4 = a52Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v22 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l32 b;

    public /* synthetic */ v22(l32 l32Var, byte b) {
        this.a = b;
        this.b = l32Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        l32 l32Var = this.b;
        e32 e32Var = (e32) obj;
        e32 e32Var2 = (e32) obj2;
        switch (b) {
            case 0:
                File file = e32Var.f;
                if (file != null) {
                    if (e32Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != e32Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || l32Var.t0) {
                            return e32Var.f.getName().compareToIgnoreCase(e32Var2.f.getName());
                        }
                        long lastModified = e32Var.f.lastModified();
                        long lastModified2 = e32Var2.f.lastModified();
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
                if (l32Var.t0) {
                    return e32Var.f.getName().compareToIgnoreCase(e32Var2.f.getName());
                }
                long lastModified3 = e32Var.f.lastModified();
                long lastModified4 = e32Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

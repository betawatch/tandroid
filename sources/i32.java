// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y32 b;

    public /* synthetic */ i32(y32 y32Var, byte b) {
        this.a = b;
        this.b = y32Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        y32 y32Var = this.b;
        r32 r32Var = (r32) obj;
        r32 r32Var2 = (r32) obj2;
        switch (b) {
            case 0:
                File file = r32Var.f;
                if (file != null) {
                    if (r32Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != r32Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || y32Var.t0) {
                            return r32Var.f.getName().compareToIgnoreCase(r32Var2.f.getName());
                        }
                        long lastModified = r32Var.f.lastModified();
                        long lastModified2 = r32Var2.f.lastModified();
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
                if (y32Var.t0) {
                    return r32Var.f.getName().compareToIgnoreCase(r32Var2.f.getName());
                }
                long lastModified3 = r32Var.f.lastModified();
                long lastModified4 = r32Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

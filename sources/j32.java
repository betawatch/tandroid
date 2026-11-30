// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j32 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z32 b;

    public /* synthetic */ j32(z32 z32Var, byte b) {
        this.a = b;
        this.b = z32Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        z32 z32Var = this.b;
        s32 s32Var = (s32) obj;
        s32 s32Var2 = (s32) obj2;
        switch (b) {
            case 0:
                File file = s32Var.f;
                if (file != null) {
                    if (s32Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != s32Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || z32Var.d0) {
                            return s32Var.f.getName().compareToIgnoreCase(s32Var2.f.getName());
                        }
                        long lastModified = s32Var.f.lastModified();
                        long lastModified2 = s32Var2.f.lastModified();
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
                if (z32Var.d0) {
                    return s32Var.f.getName().compareToIgnoreCase(s32Var2.f.getName());
                }
                long lastModified3 = s32Var.f.lastModified();
                long lastModified4 = s32Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

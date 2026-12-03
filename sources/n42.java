// default package

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d52 b;

    public /* synthetic */ n42(d52 d52Var, byte b) {
        this.a = b;
        this.b = d52Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        d52 d52Var = this.b;
        w42 w42Var = (w42) obj;
        w42 w42Var2 = (w42) obj2;
        switch (b) {
            case 0:
                File file = w42Var.f;
                if (file != null) {
                    if (w42Var2.f == null) {
                        return 1;
                    }
                    boolean isDirectory = file.isDirectory();
                    if (isDirectory != w42Var2.f.isDirectory()) {
                        if (!isDirectory) {
                            return 1;
                        }
                    } else {
                        if (isDirectory || d52Var.q0) {
                            return w42Var.f.getName().compareToIgnoreCase(w42Var2.f.getName());
                        }
                        long lastModified = w42Var.f.lastModified();
                        long lastModified2 = w42Var2.f.lastModified();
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
                if (d52Var.q0) {
                    return w42Var.f.getName().compareToIgnoreCase(w42Var2.f.getName());
                }
                long lastModified3 = w42Var.f.lastModified();
                long lastModified4 = w42Var2.f.lastModified();
                if (lastModified3 == lastModified4) {
                    return 0;
                }
                return lastModified3 > lastModified4 ? -1 : 1;
        }
    }
}

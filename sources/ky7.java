// default package

import java.io.File;
import java.util.ArrayList;
import java.util.logging.Level;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ky7 {
    public final ArrayList a;

    public ky7(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            default:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.a = new ArrayList();
                break;
        }
    }

    public final void a() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                zwd.f();
                return;
            } else {
                try {
                    throw null;
                } catch (Exception e) {
                    py7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
        }
        arrayList.clear();
    }

    public final void b(StringBuilder sb) {
        sb.append(((Boolean) kl4.n(1, this.a)).booleanValue() ? "</ol>" : "</ul>");
    }

    public final void c(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            b(sb);
        }
    }
}

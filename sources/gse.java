// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class gse {
    public static void a(ca3 ca3Var) {
        if (ca3Var != null) {
            try {
                ca3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}

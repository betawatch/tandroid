// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class boe {
    public static void a(h93 h93Var) {
        if (h93Var != null) {
            try {
                h93Var.close();
            } catch (IOException unused) {
            }
        }
    }
}

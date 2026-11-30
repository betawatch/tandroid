// default package

import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i5c implements ap7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ y57 c;

    public i5c(String str, ep7 ep7Var, y57 y57Var, yb2 yb2Var) {
        this.a = str;
        this.b = ep7Var;
        this.c = y57Var;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            ep7 ep7Var = this.b;
            int i3 = ep7.Y1;
            ep7Var.n(this, i3);
            ep7Var.n(this, ep7.Z1);
            y57 y57Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    l5c.z(y57Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            l5c.o(y57Var);
        }
    }
}

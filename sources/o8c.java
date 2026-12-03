// default package

import java.io.File;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o8c implements zr7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ds7 b;
    public final /* synthetic */ s87 c;

    public o8c(String str, ds7 ds7Var, s87 s87Var, fd2 fd2Var) {
        this.a = str;
        this.b = ds7Var;
        this.c = s87Var;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            ds7 ds7Var = this.b;
            int i3 = ds7.Y1;
            ds7Var.n(this, i3);
            ds7Var.n(this, ds7.Z1);
            s87 s87Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    r8c.D(s87Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            r8c.r(s87Var);
        }
    }
}

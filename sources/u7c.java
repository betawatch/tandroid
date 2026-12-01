// default package

import java.io.File;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u7c implements jr7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ a87 c;

    public u7c(String str, nr7 nr7Var, a87 a87Var, sc2 sc2Var) {
        this.a = str;
        this.b = nr7Var;
        this.c = a87Var;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            nr7 nr7Var = this.b;
            int i3 = nr7.Y1;
            nr7Var.n(this, i3);
            nr7Var.n(this, nr7.Z1);
            a87 a87Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    x7c.D(a87Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            x7c.r(a87Var);
        }
    }
}

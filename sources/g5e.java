// default package

import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g5e implements m28 {
    public final /* synthetic */ String a;
    public final /* synthetic */ q28 b;
    public final /* synthetic */ hh7 c;

    public g5e(String str, q28 q28Var, hh7 hh7Var, of2 of2Var) {
        this.a = str;
        this.b = q28Var;
        this.c = hh7Var;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            q28 q28Var = this.b;
            int i3 = q28.a2;
            q28Var.n(this, i3);
            q28Var.n(this, q28.b2);
            hh7 hh7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    j5e.D(hh7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            j5e.r(hh7Var);
        }
    }
}

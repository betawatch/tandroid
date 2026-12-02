// default package

import java.io.File;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p8c implements as7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ es7 b;
    public final /* synthetic */ t87 c;

    public p8c(String str, es7 es7Var, t87 t87Var, fd2 fd2Var) {
        this.a = str;
        this.b = es7Var;
        this.c = t87Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            es7 es7Var = this.b;
            int i3 = es7.Y1;
            es7Var.n(this, i3);
            es7Var.n(this, es7.Z1);
            t87 t87Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    s8c.D(t87Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            s8c.r(t87Var);
        }
    }
}

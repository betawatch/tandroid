// default package

import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p6c implements hq7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ lq7 b;
    public final /* synthetic */ a77 c;

    public p6c(String str, lq7 lq7Var, a77 a77Var, zb2 zb2Var) {
        this.a = str;
        this.b = lq7Var;
        this.c = a77Var;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            lq7 lq7Var = this.b;
            int i3 = lq7.Y1;
            lq7Var.n(this, i3);
            lq7Var.n(this, lq7.Z1);
            a77 a77Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    s6c.D(a77Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            s6c.r(a77Var);
        }
    }
}

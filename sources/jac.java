// default package

import java.io.File;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jac implements ut7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ yt7 b;
    public final /* synthetic */ k97 c;

    public jac(String str, yt7 yt7Var, k97 k97Var, kd2 kd2Var) {
        this.a = str;
        this.b = yt7Var;
        this.c = k97Var;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            yt7 yt7Var = this.b;
            int i3 = yt7.a2;
            yt7Var.n(this, i3);
            yt7Var.n(this, yt7.b2);
            k97 k97Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    mac.D(k97Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            mac.r(k97Var);
        }
    }
}

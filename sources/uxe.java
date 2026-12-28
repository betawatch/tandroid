// default package

import java.io.File;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uxe implements uv7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ yv7 b;
    public final /* synthetic */ xa7 c;

    public uxe(String str, yv7 yv7Var, xa7 xa7Var, hd2 hd2Var) {
        this.a = str;
        this.b = yv7Var;
        this.c = xa7Var;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            yv7 yv7Var = this.b;
            int i3 = yv7.a2;
            yv7Var.n(this, i3);
            yv7Var.n(this, yv7.b2);
            xa7 xa7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    xxe.D(xa7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            xxe.r(xa7Var);
        }
    }
}

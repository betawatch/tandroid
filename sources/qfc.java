// default package

import java.io.File;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qfc implements tw7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ xw7 b;
    public final /* synthetic */ fc7 c;

    public qfc(String str, xw7 xw7Var, fc7 fc7Var, rd2 rd2Var) {
        this.a = str;
        this.b = xw7Var;
        this.c = fc7Var;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            xw7 xw7Var = this.b;
            int i3 = xw7.a2;
            xw7Var.n(this, i3);
            xw7Var.n(this, xw7.b2);
            fc7 fc7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    tfc.D(fc7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            tfc.r(fc7Var);
        }
    }
}

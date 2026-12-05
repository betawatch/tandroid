// default package

import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dac implements nt7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ rt7 b;
    public final /* synthetic */ e97 c;

    public dac(String str, rt7 rt7Var, e97 e97Var, fd2 fd2Var) {
        this.a = str;
        this.b = rt7Var;
        this.c = e97Var;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            rt7 rt7Var = this.b;
            int i3 = rt7.a2;
            rt7Var.n(this, i3);
            rt7Var.n(this, rt7.b2);
            e97 e97Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    gac.D(e97Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            gac.r(e97Var);
        }
    }
}

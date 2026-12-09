// default package

import java.io.File;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dbc implements zu7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ dv7 b;
    public final /* synthetic */ pa7 c;

    public dbc(String str, dv7 dv7Var, pa7 pa7Var, pd2 pd2Var) {
        this.a = str;
        this.b = dv7Var;
        this.c = pa7Var;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            dv7 dv7Var = this.b;
            int i3 = dv7.a2;
            dv7Var.n(this, i3);
            dv7Var.n(this, dv7.b2);
            pa7 pa7Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    gbc.D(pa7Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            gbc.r(pa7Var);
        }
    }
}

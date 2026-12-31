// default package

import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h9f implements ss7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ws7 b;
    public final /* synthetic */ z77 c;

    public h9f(String str, ws7 ws7Var, z77 z77Var, ac2 ac2Var) {
        this.a = str;
        this.b = ws7Var;
        this.c = z77Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.a.equals(objArr[0])) {
            ws7 ws7Var = this.b;
            int i3 = ws7.a2;
            ws7Var.n(this, i3);
            ws7Var.n(this, ws7.b2);
            z77 z77Var = this.c;
            if (i == i3 && objArr.length > 1) {
                Object obj = objArr[1];
                if (obj instanceof File) {
                    k9f.D(z77Var, ((File) obj).getAbsolutePath());
                    return;
                }
            }
            k9f.r(z77Var);
        }
    }
}

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dp3(ip3 ip3Var, String str, byte b) {
        this.a = b;
        this.b = ip3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                ip3Var.D(str);
                break;
            default:
                ip3Var.L = str;
                fo3 fo3Var = new fo3(jbc.A0(jbc.F0(str, null, null, false)), 0L, null, false);
                fo3Var.e = str;
                fo3Var.f = R.drawable.outline_ai_translate2;
                ip3Var.c(fo3Var);
                break;
        }
    }
}

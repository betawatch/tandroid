// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sp3(xp3 xp3Var, String str, byte b) {
        this.a = b;
        this.b = xp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                xp3Var.D(str);
                break;
            default:
                xp3Var.L = str;
                uo3 uo3Var = new uo3(qdc.A0(qdc.F0(str, null, null, false)), 0L, null, false);
                uo3Var.e = str;
                uo3Var.f = R.drawable.outline_ai_translate2;
                xp3Var.c(uo3Var);
                break;
        }
    }
}

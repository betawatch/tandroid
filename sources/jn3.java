// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jn3(on3 on3Var, String str, byte b) {
        this.a = b;
        this.b = on3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                on3Var.D(str);
                break;
            default:
                on3Var.L = str;
                om3 om3Var = new om3(p7c.F0(p7c.K0(str, null, null)), 0L, null, false);
                om3Var.e = str;
                om3Var.f = R.drawable.outline_ai_translate2;
                on3Var.c(om3Var);
                break;
        }
    }
}

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ co3(io3 io3Var, String str, byte b) {
        this.a = b;
        this.b = io3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                io3Var.D(str);
                break;
            default:
                io3Var.L = str;
                hn3 hn3Var = new hn3(u8c.z0(u8c.E0(str, null, null)), 0L, null, false);
                hn3Var.e = str;
                hn3Var.f = R.drawable.outline_ai_translate2;
                io3Var.c(hn3Var);
                break;
        }
    }
}

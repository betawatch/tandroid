// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr3 b;

    public /* synthetic */ hr3(nr3 nr3Var, byte b) {
        this.a = b;
        this.b = nr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                nr3Var.b();
                break;
            case 1:
                nr3Var.e = false;
                kr3 kr3Var = nr3Var.s;
                if (kr3Var != null) {
                    kr3Var.a(true);
                    nr3Var.s = null;
                }
                mr3 mr3Var = nr3Var.n;
                if (mr3Var != null) {
                    mr3Var.a();
                }
                nr3Var.c = false;
                nr3Var.d();
                break;
            default:
                if (nr3Var.c && nr3Var.r != null) {
                    nr3Var.n.b(R.raw.error, 3500, ve6.N0("VideoConvertFail"));
                    nr3Var.c = false;
                    nr3Var.d();
                    break;
                }
                break;
        }
    }
}

// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ht3(mt3 mt3Var, String str, byte b) {
        this.a = b;
        this.b = mt3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        mt3 mt3Var = this.b;
        switch (b) {
            case 0:
                mt3Var.D(str);
                break;
            default:
                mt3Var.O = str;
                gs3 gs3Var = new gs3(o6e.B0(o6e.G0(str, null, null)), 0L, null, false);
                gs3Var.e = str;
                gs3Var.f = R.drawable.outline_ai_translate2;
                mt3Var.b(gs3Var);
                break;
        }
    }
}

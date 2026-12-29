// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ iq3(nq3 nq3Var, String str, byte b) {
        this.a = b;
        this.b = nq3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nq3 nq3Var = this.b;
        switch (b) {
            case 0:
                nq3Var.D(str);
                break;
            default:
                nq3Var.O = str;
                hp3 hp3Var = new hp3(h2f.B0(h2f.H0(str, null, null)), 0L, null, false);
                hp3Var.e = str;
                hp3Var.f = R.drawable.outline_ai_translate2;
                nq3Var.b(hp3Var);
                break;
        }
    }
}

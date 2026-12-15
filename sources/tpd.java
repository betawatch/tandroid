// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tpd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqd b;

    public /* synthetic */ tpd(pqd pqdVar, byte b) {
        this.a = b;
        this.b = pqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pqd pqdVar = this.b;
        switch (b) {
            case 0:
                hza hzaVar = pqdVar.e;
                r27 r27Var = (r27) hzaVar.c;
                if (r27Var == null) {
                    r27Var = r27.d((Context) hzaVar.b);
                    hzaVar.c = r27Var;
                }
                r27Var.h(pqdVar);
                break;
            default:
                pqdVar.n();
                break;
        }
    }
}

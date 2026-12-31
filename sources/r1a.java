// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class r1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ r1a(t1a t1aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = new z77(t1aVar.currentAccount, (fac) arrayList.get(i), false, true);
                    z77Var.C0 = true;
                    t1aVar.getSendMessagesHelper().j0(0L, z77Var, true);
                }
                break;
            default:
                t1aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    z77 z77Var2 = (z77) t1aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (z77Var2 != null) {
                        z77Var2.Z = true;
                    }
                }
                break;
        }
    }
}

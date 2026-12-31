// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8a b;

    public /* synthetic */ m8a(t8a t8aVar, byte b) {
        this.a = b;
        this.b = t8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t8a t8aVar = this.b;
        switch (b) {
            case 0:
                t8aVar.W0(false);
                break;
            case 1:
                t8aVar.W0(true);
                break;
            case 2:
                t8aVar.dismiss();
                break;
            case 3:
                zxa zxaVar = new zxa(t8aVar.getContext(), t8aVar.S1, t8aVar.T1, t8aVar.K0, null);
                long j = t8aVar.W1.id;
                String str = t8aVar.Z1;
                zxaVar.r3 = true;
                l0b.v(zxaVar.a, false).H(j, new li9(zxaVar, str, (byte) 13));
                break;
            case 4:
                Context context = t8aVar.getContext();
                a10.X0(t8aVar.W1, t8aVar.K0, context);
                break;
            default:
                new d2b(t8aVar.getContext(), t8aVar.K0).show();
                break;
        }
    }
}

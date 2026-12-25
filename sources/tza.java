// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uza b;
    public final /* synthetic */ String c;

    public /* synthetic */ tza(uza uzaVar, String str, byte b) {
        this.a = b;
        this.b = uzaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                uza uzaVar = this.b;
                String str = this.c;
                uzaVar.getClass();
                cn.g3(new tza(uzaVar, str, b));
                break;
            default:
                uza uzaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                uzaVar2.f = null;
                if (!fh2.T(uzaVar2.n) && uzaVar2.s.W0 != null) {
                    arrayList = new ArrayList(uzaVar2.s.W0.participants.participants);
                }
                uzaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new pxa(uzaVar2, str2, arrayList, (byte) 3));
                } else {
                    uzaVar2.r = 1;
                }
                uzaVar2.e.g(str2, false, false, true, false, fh2.T(uzaVar2.n) ? uzaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

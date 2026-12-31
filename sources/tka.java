// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uka b;
    public final /* synthetic */ String c;

    public /* synthetic */ tka(uka ukaVar, String str, byte b) {
        this.a = b;
        this.b = ukaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                uka ukaVar = this.b;
                String str = this.c;
                ukaVar.getClass();
                pm.h3(new tka(ukaVar, str, b));
                break;
            default:
                uka ukaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                ukaVar2.f = null;
                if (!gd2.T(ukaVar2.n) && ukaVar2.s.W0 != null) {
                    arrayList = new ArrayList(ukaVar2.s.W0.participants.participants);
                }
                ukaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new lea(ukaVar2, str2, arrayList, (byte) 5));
                } else {
                    ukaVar2.r = 1;
                }
                ukaVar2.e.g(str2, false, false, true, false, gd2.T(ukaVar2.n) ? ukaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lna b;
    public final /* synthetic */ String c;

    public /* synthetic */ kna(lna lnaVar, String str, byte b) {
        this.a = b;
        this.b = lnaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                lna lnaVar = this.b;
                String str = this.c;
                lnaVar.getClass();
                ol.d3(new kna(lnaVar, str, b));
                break;
            default:
                lna lnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lnaVar2.f = null;
                if (!ne2.T(lnaVar2.n) && lnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(lnaVar2.s.g1.participants.participants);
                }
                lnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new hs9(lnaVar2, str2, arrayList, (byte) 22));
                } else {
                    lnaVar2.r = 1;
                }
                lnaVar2.e.g(str2, false, false, true, false, ne2.T(lnaVar2.n) ? lnaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

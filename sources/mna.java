// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nna b;
    public final /* synthetic */ String c;

    public /* synthetic */ mna(nna nnaVar, String str, byte b) {
        this.a = b;
        this.b = nnaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                nna nnaVar = this.b;
                String str = this.c;
                nnaVar.getClass();
                pl.e3(new mna(nnaVar, str, b));
                break;
            default:
                nna nnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                nnaVar2.f = null;
                if (!oe2.T(nnaVar2.n) && nnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(nnaVar2.s.g1.participants.participants);
                }
                nnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new is9(nnaVar2, str2, arrayList, (byte) 22));
                } else {
                    nnaVar2.r = 1;
                }
                nnaVar2.e.g(str2, false, false, true, false, oe2.T(nnaVar2.n) ? nnaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

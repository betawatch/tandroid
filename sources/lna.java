// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mna b;
    public final /* synthetic */ String c;

    public /* synthetic */ lna(mna mnaVar, String str, byte b) {
        this.a = b;
        this.b = mnaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                mna mnaVar = this.b;
                String str = this.c;
                mnaVar.getClass();
                ol.d3(new lna(mnaVar, str, b));
                break;
            default:
                mna mnaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                mnaVar2.f = null;
                if (!ne2.T(mnaVar2.n) && mnaVar2.s.g1 != null) {
                    arrayList = new ArrayList(mnaVar2.s.g1.participants.participants);
                }
                mnaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new is9(mnaVar2, str2, arrayList, (byte) 22));
                } else {
                    mnaVar2.r = 1;
                }
                mnaVar2.e.g(str2, false, false, true, false, ne2.T(mnaVar2.n) ? mnaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

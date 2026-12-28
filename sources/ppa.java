// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qpa b;
    public final /* synthetic */ String c;

    public /* synthetic */ ppa(qpa qpaVar, String str, byte b) {
        this.a = b;
        this.b = qpaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                qpa qpaVar = this.b;
                String str = this.c;
                qpaVar.getClass();
                nm.h3(new ppa(qpaVar, str, b));
                break;
            default:
                qpa qpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                qpaVar2.f = null;
                if (!pe2.T(qpaVar2.n) && qpaVar2.s.W0 != null) {
                    arrayList = new ArrayList(qpaVar2.s.W0.participants.participants);
                }
                qpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new xna(qpaVar2, str2, arrayList, (byte) 3));
                } else {
                    qpaVar2.r = 1;
                }
                qpaVar2.e.g(str2, false, false, true, false, pe2.T(qpaVar2.n) ? qpaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

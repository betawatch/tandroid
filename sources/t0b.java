// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u0b b;
    public final /* synthetic */ String c;

    public /* synthetic */ t0b(u0b u0bVar, String str, byte b) {
        this.a = b;
        this.b = u0bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                u0b u0bVar = this.b;
                String str = this.c;
                u0bVar.getClass();
                cn.g3(new t0b(u0bVar, str, b));
                break;
            default:
                u0b u0bVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                u0bVar2.f = null;
                if (!hh2.T(u0bVar2.n) && u0bVar2.s.W0 != null) {
                    arrayList = new ArrayList(u0bVar2.s.W0.participants.participants);
                }
                u0bVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new sta(u0bVar2, str2, arrayList, (byte) 4));
                } else {
                    u0bVar2.r = 1;
                }
                u0bVar2.e.g(str2, false, false, true, false, hh2.T(u0bVar2.n) ? u0bVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ira implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jra b;
    public final /* synthetic */ String c;

    public /* synthetic */ ira(jra jraVar, String str, byte b) {
        this.a = b;
        this.b = jraVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                jra jraVar = this.b;
                String str = this.c;
                jraVar.getClass();
                nm.h3(new ira(jraVar, str, b));
                break;
            default:
                jra jraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                jraVar2.f = null;
                if (!qe2.T(jraVar2.n) && jraVar2.s.W0 != null) {
                    arrayList = new ArrayList(jraVar2.s.W0.participants.participants);
                }
                jraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new uka(jraVar2, str2, arrayList, (byte) 5));
                } else {
                    jraVar2.r = 1;
                }
                jraVar2.e.g(str2, false, false, true, false, qe2.T(jraVar2.n) ? jraVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

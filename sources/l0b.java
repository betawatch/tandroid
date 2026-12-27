// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;
    public final /* synthetic */ String c;

    public /* synthetic */ l0b(m0b m0bVar, String str, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                m0b m0bVar = this.b;
                String str = this.c;
                m0bVar.getClass();
                an.h3(new l0b(m0bVar, str, b));
                break;
            default:
                m0b m0bVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                m0bVar2.f = null;
                if (!yg2.T(m0bVar2.n) && m0bVar2.s.W0 != null) {
                    arrayList = new ArrayList(m0bVar2.s.W0.participants.participants);
                }
                m0bVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new kta(m0bVar2, str2, arrayList, (byte) 4));
                } else {
                    m0bVar2.r = 1;
                }
                m0bVar2.e.g(str2, false, false, true, false, yg2.T(m0bVar2.n) ? m0bVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

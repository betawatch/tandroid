// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fza b;
    public final /* synthetic */ String c;

    public /* synthetic */ dza(fza fzaVar, String str, byte b) {
        this.a = b;
        this.b = fzaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                fza fzaVar = this.b;
                String str = this.c;
                fzaVar.getClass();
                cm.f3(new dza(fzaVar, str, b));
                break;
            default:
                fza fzaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                fzaVar2.f = null;
                if (!dg2.T(fzaVar2.n) && fzaVar2.s.U0 != null) {
                    arrayList = new ArrayList(fzaVar2.s.U0.participants.participants);
                }
                fzaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new es9(fzaVar2, str2, arrayList, (byte) 29));
                } else {
                    fzaVar2.r = 1;
                }
                fzaVar2.e.g(str2, false, false, true, false, dg2.T(fzaVar2.n) ? fzaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

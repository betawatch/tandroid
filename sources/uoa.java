// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ voa b;
    public final /* synthetic */ String c;

    public /* synthetic */ uoa(voa voaVar, String str, byte b) {
        this.a = b;
        this.b = voaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                voa voaVar = this.b;
                String str = this.c;
                voaVar.getClass();
                pl.e3(new uoa(voaVar, str, b));
                break;
            default:
                voa voaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                voaVar2.f = null;
                if (!ne2.T(voaVar2.n) && voaVar2.s.g1 != null) {
                    arrayList = new ArrayList(voaVar2.s.g1.participants.participants);
                }
                voaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new ts9(voaVar2, str2, arrayList, (byte) 23));
                } else {
                    voaVar2.r = 1;
                }
                voaVar2.e.g(str2, false, false, true, false, ne2.T(voaVar2.n) ? voaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqa b;
    public final /* synthetic */ String c;

    public /* synthetic */ bqa(cqa cqaVar, String str, byte b) {
        this.a = b;
        this.b = cqaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                cqa cqaVar = this.b;
                String str = this.c;
                cqaVar.getClass();
                bm.f3(new bqa(cqaVar, str, b));
                break;
            default:
                cqa cqaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                cqaVar2.f = null;
                if (!we2.T(cqaVar2.n) && cqaVar2.s.g1 != null) {
                    arrayList = new ArrayList(cqaVar2.s.g1.participants.participants);
                }
                cqaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new zt9(cqaVar2, str2, arrayList, (byte) 23));
                } else {
                    cqaVar2.r = 1;
                }
                cqaVar2.e.g(str2, false, false, true, false, we2.T(cqaVar2.n) ? cqaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}

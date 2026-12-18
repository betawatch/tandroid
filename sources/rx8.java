// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx8 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xx8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.PollAnswer d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ rx8(xx8 xx8Var, boolean z, TLRPC.PollAnswer pollAnswer, e eVar, ArrayList arrayList) {
        this.b = xx8Var;
        this.c = z;
        this.d = pollAnswer;
        this.e = eVar;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        e eVar = this.e;
        TLRPC.PollAnswer pollAnswer = this.d;
        boolean z = this.c;
        xx8 xx8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(pollAnswer);
                    eVar.getSendMessagesHelper().v0(xx8Var.L, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(xx8Var.L, null, null);
                }
                xx8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(xx8Var.L, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(xx8Var.L, arrayList2, null);
                }
                xx8Var.b(true);
                break;
        }
    }

    public /* synthetic */ rx8(xx8 xx8Var, boolean z, e eVar, ArrayList arrayList, TLRPC.PollAnswer pollAnswer) {
        this.b = xx8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = pollAnswer;
    }
}

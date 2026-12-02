// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn8 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pn8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.PollAnswer d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ jn8(pn8 pn8Var, boolean z, TLRPC.PollAnswer pollAnswer, e eVar, ArrayList arrayList) {
        this.b = pn8Var;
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
        pn8 pn8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(pollAnswer);
                    eVar.getSendMessagesHelper().v0(pn8Var.I, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(pn8Var.I, null, null);
                }
                pn8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(pn8Var.I, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(pn8Var.I, arrayList2, null);
                }
                pn8Var.b(true);
                break;
        }
    }

    public /* synthetic */ jn8(pn8 pn8Var, boolean z, e eVar, ArrayList arrayList, TLRPC.PollAnswer pollAnswer) {
        this.b = pn8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = pollAnswer;
    }
}

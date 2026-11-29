// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk8 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ vk8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.PollAnswer d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ pk8(vk8 vk8Var, boolean z, TLRPC.PollAnswer pollAnswer, e eVar, ArrayList arrayList) {
        this.b = vk8Var;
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
        vk8 vk8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(pollAnswer);
                    eVar.getSendMessagesHelper().v0(vk8Var.I, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(vk8Var.I, null, null);
                }
                vk8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(vk8Var.I, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(vk8Var.I, arrayList2, null);
                }
                vk8Var.b(true);
                break;
        }
    }

    public /* synthetic */ pk8(vk8 vk8Var, boolean z, e eVar, ArrayList arrayList, TLRPC.PollAnswer pollAnswer) {
        this.b = vk8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = pollAnswer;
    }
}

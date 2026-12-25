// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey8 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ky8 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.PollAnswer d;
    public final /* synthetic */ e e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ ey8(ky8 ky8Var, boolean z, TLRPC.PollAnswer pollAnswer, e eVar, ArrayList arrayList) {
        this.b = ky8Var;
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
        ky8 ky8Var = this.b;
        switch (b) {
            case 0:
                if (z) {
                    arrayList.remove(pollAnswer);
                    eVar.getSendMessagesHelper().v0(ky8Var.L, arrayList, null);
                } else {
                    eVar.getSendMessagesHelper().v0(ky8Var.L, null, null);
                }
                ky8Var.b(true);
                break;
            default:
                if (z) {
                    arrayList.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(ky8Var.L, arrayList, null);
                } else {
                    ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(pollAnswer);
                    eVar.getSendMessagesHelper().v0(ky8Var.L, arrayList2, null);
                }
                ky8Var.b(true);
                break;
        }
    }

    public /* synthetic */ ey8(ky8 ky8Var, boolean z, e eVar, ArrayList arrayList, TLRPC.PollAnswer pollAnswer) {
        this.b = ky8Var;
        this.c = z;
        this.e = eVar;
        this.f = arrayList;
        this.d = pollAnswer;
    }
}

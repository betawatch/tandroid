// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kc5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kc5(bta btaVar, z0c z0cVar, long j, long j2, xjf xjfVar) {
        this.d = btaVar;
        this.e = z0cVar;
        this.b = j;
        this.c = j2;
        this.f = xjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((ic5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, bvbVar);
                break;
            default:
                final bta btaVar = (bta) obj3;
                final z0c z0cVar = (z0c) obj2;
                final xjf xjfVar = (xjf) obj;
                final long j = this.b;
                final long j2 = this.c;
                pm.h3(new Runnable() { // from class: pqa
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof mqd;
                        bta btaVar2 = bta.this;
                        xjf xjfVar2 = xjfVar;
                        if (!z) {
                            bvb bvbVar2 = bvbVar;
                            xjfVar2.a(bvbVar2);
                            w31 Z = btaVar2.j().Z(bvbVar2);
                            Z.u = true;
                            Z.j();
                            return;
                        }
                        mqd mqdVar = (mqd) tLObject2;
                        int i = 0;
                        rd7.w1(btaVar2.a).o4(mqdVar.users, false);
                        fje fjeVar = new fje();
                        fjeVar.form_id = mqdVar.form_id;
                        fjeVar.invoice = z0cVar;
                        ArrayList<d8c> arrayList = mqdVar.invoice.prices;
                        int size = arrayList.size();
                        long j3 = 0;
                        while (i < size) {
                            d8c d8cVar = arrayList.get(i);
                            i++;
                            j3 += d8cVar.amount;
                        }
                        ConnectionsManager.getInstance(btaVar2.a).sendRequest(fjeVar, new bqa(btaVar2, j, j2, xjfVar2, j3));
                    }
                });
                break;
        }
    }

    public /* synthetic */ kc5(GroupCallMessagesController groupCallMessagesController, ic5 ic5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = ic5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}

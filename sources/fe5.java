// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fe5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fe5(zxa zxaVar, s2c s2cVar, long j, long j2, yjf yjfVar) {
        this.d = zxaVar;
        this.e = s2cVar;
        this.b = j;
        this.c = j2;
        this.f = yjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((ee5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, jxbVar);
                break;
            default:
                final zxa zxaVar = (zxa) obj3;
                final s2c s2cVar = (s2c) obj2;
                final yjf yjfVar = (yjf) obj;
                final long j = this.b;
                final long j2 = this.c;
                pm.h3(new Runnable() { // from class: lva
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof hqd;
                        zxa zxaVar2 = zxa.this;
                        yjf yjfVar2 = yjfVar;
                        if (!z) {
                            jxb jxbVar2 = jxbVar;
                            yjfVar2.a(jxbVar2);
                            c41 Z = zxaVar2.j().Z(jxbVar2);
                            Z.u = true;
                            Z.j();
                            return;
                        }
                        hqd hqdVar = (hqd) tLObject2;
                        int i = 0;
                        gg7.w1(zxaVar2.a).o4(hqdVar.users, false);
                        xie xieVar = new xie();
                        xieVar.form_id = hqdVar.form_id;
                        xieVar.invoice = s2cVar;
                        ArrayList<i9c> arrayList = hqdVar.invoice.prices;
                        int size = arrayList.size();
                        long j3 = 0;
                        while (i < size) {
                            i9c i9cVar = arrayList.get(i);
                            i++;
                            j3 += i9cVar.amount;
                        }
                        ConnectionsManager.getInstance(zxaVar2.a).sendRequest(xieVar, new xua(zxaVar2, j, j2, yjfVar2, j3));
                    }
                });
                break;
        }
    }

    public /* synthetic */ fe5(GroupCallMessagesController groupCallMessagesController, ee5 ee5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = ee5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}

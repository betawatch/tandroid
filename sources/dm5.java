// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dm5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dm5(hdb hdbVar, TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer, long j, long j2, ege egeVar) {
        this.d = hdbVar;
        this.e = tL_inputInvoiceStarGiftTransfer;
        this.b = j;
        this.c = j2;
        this.f = egeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((cm5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                break;
            default:
                final hdb hdbVar = (hdb) obj3;
                final TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = (TLRPC.TL_inputInvoiceStarGiftTransfer) obj2;
                final ege egeVar = (ege) obj;
                final long j = this.b;
                final long j2 = this.c;
                an.h3(new Runnable() { // from class: hab
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.PaymentForm;
                        hdb hdbVar2 = hdb.this;
                        ege egeVar2 = egeVar;
                        if (!z) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            egeVar2.a(tL_error2);
                            p51 Z = hdbVar2.j().Z(tL_error2);
                            Z.u = true;
                            Z.j();
                            return;
                        }
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                        int i = 0;
                        wp7.w1(hdbVar2.a).q4(paymentForm.users, false);
                        rdd rddVar = new rdd();
                        rddVar.form_id = paymentForm.form_id;
                        rddVar.invoice = tL_inputInvoiceStarGiftTransfer;
                        ArrayList<n4c> arrayList = paymentForm.invoice.prices;
                        int size = arrayList.size();
                        long j3 = 0;
                        while (i < size) {
                            n4c n4cVar = arrayList.get(i);
                            i++;
                            j3 += n4cVar.amount;
                        }
                        ConnectionsManager.getInstance(hdbVar2.a).sendRequest(rddVar, new t9b(hdbVar2, j, j2, egeVar2, j3));
                    }
                });
                break;
        }
    }

    public /* synthetic */ dm5(GroupCallMessagesController groupCallMessagesController, cm5 cm5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = cm5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}

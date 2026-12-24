// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class om5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ om5(meb mebVar, TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer, long j, long j2, kyc kycVar) {
        this.d = mebVar;
        this.e = tL_inputInvoiceStarGiftTransfer;
        this.b = j;
        this.c = j2;
        this.f = kycVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((GroupCallMessagesController) obj3).lambda$sendCallMessage$6((nm5) obj2, (GroupCallMessage) obj, this.b, this.c, tLObject, tL_error);
                break;
            default:
                final meb mebVar = (meb) obj3;
                final TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = (TLRPC.TL_inputInvoiceStarGiftTransfer) obj2;
                final kyc kycVar = (kyc) obj;
                final long j = this.b;
                final long j2 = this.c;
                cn.g3(new Runnable() { // from class: nbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.PaymentForm;
                        meb mebVar2 = meb.this;
                        kyc kycVar2 = kycVar;
                        if (!z) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            kycVar2.a(tL_error2);
                            w51 Z = mebVar2.j().Z(tL_error2);
                            Z.u = true;
                            Z.j();
                            return;
                        }
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                        int i = 0;
                        pq7.v1(mebVar2.a).o4(paymentForm.users, false);
                        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                        tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftTransfer;
                        ArrayList<TLRPC.TL_labeledPrice> arrayList = paymentForm.invoice.prices;
                        int size = arrayList.size();
                        long j3 = 0;
                        while (i < size) {
                            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                            i++;
                            j3 += tL_labeledPrice.amount;
                        }
                        ConnectionsManager.getInstance(mebVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new hbb(mebVar2, j, j2, kycVar2, j3));
                    }
                });
                break;
        }
    }

    public /* synthetic */ om5(GroupCallMessagesController groupCallMessagesController, nm5 nm5Var, GroupCallMessage groupCallMessage, long j, long j2) {
        this.d = groupCallMessagesController;
        this.e = nm5Var;
        this.f = groupCallMessage;
        this.b = j;
        this.c = j2;
    }
}

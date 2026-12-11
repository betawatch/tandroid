// default package

import android.app.Activity;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class di implements ud, h69, lj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ di(mj0 mj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, oj0 oj0Var) {
        this.a = (byte) 1;
        this.c = mj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = oj0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // h69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(qj0 qj0Var, List list) {
        mj0 mj0Var = (mj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        oj0 oj0Var = (oj0) this.h;
        if (qj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(qj0Var.a);
            sb.append(" ");
            gp9.s(qj0Var.c, sb);
            mj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, oj0Var, false);
            return;
        }
        lf4.b("BillingController.launchBillingFlow, checked consumables: OK");
        ze7 ze7Var = new ze7((Object) mj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) oj0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((nj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            lf4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            ej0 ej0Var = mj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                ih6.i("Purchase token must be set");
                                return;
                            } else {
                                qv2 qv2Var = new qv2((byte) 0);
                                qv2Var.b = b;
                                ej0Var.a(qv2Var, new qh(purchase, arrayList, str, atomicInteger, ze7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = qj0.a();
                a.a = 0;
                mj0Var.m(a.a(), Collections.singletonList(purchase), new kx6((Object) arrayList, (Object) atomicInteger, (Object) ze7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            ze7Var.run();
        }
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj6;
                tL_inputStorePaymentPremiumGiftCode.currency = ((ow8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new vo0(obj3, (Object) list, (Object) qj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((ow8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new vo0(obj3, (Object) list, (Object) qj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj6;
                k5 k5Var = (k5) obj5;
                hw1 hw1Var = (hw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ca7 ca7Var = (ca7) obj2;
                ri2[] ri2VarArr = (ri2[]) obj;
                if (user != null) {
                    zk7 a0 = zk7.a0(k5Var.a);
                    a0.a.b(new rj7(a0, hw1Var.a(), user.id, (byte) 3));
                } else {
                    zk7 a02 = zk7.a0(k5Var.a);
                    a02.a.b(new rj7(a02, hw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = ca7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ri2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (hw1Var.getParentActivity() != null) {
                        hw1Var.j6();
                        UndoView undoView = hw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new sf(k5Var, b2));
                break;
            default:
                x78 x78Var = (x78) obj6;
                m88 m88Var = x78Var.a;
                m88Var.Z[0].setText((String) obj5);
                m88Var.Z[1].setText((String) obj4);
                m88Var.Z[2].setText((String) obj3);
                m88Var.R1(true, true);
                x78Var.c((w48) obj2, (it4) obj);
                break;
        }
    }

    public /* synthetic */ di(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ di(TLRPC.User user, k5 k5Var, hw1 hw1Var, TLRPC.Chat chat, ca7 ca7Var, ri2[] ri2VarArr, ewb ewbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = hw1Var;
        this.e = chat;
        this.f = ca7Var;
        this.h = ri2VarArr;
    }
}

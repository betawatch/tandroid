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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ei implements vd, r69, kj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ei(lj0 lj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nj0 nj0Var) {
        this.a = (byte) 1;
        this.c = lj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = nj0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // r69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(pj0 pj0Var, List list) {
        lj0 lj0Var = (lj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        nj0 nj0Var = (nj0) this.h;
        if (pj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(pj0Var.a);
            sb.append(" ");
            op9.s(pj0Var.c, sb);
            lj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, nj0Var, false);
            return;
        }
        mf4.b("BillingController.launchBillingFlow, checked consumables: OK");
        lf7 lf7Var = new lf7((Object) lj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) nj0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((mj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            mf4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            dj0 dj0Var = lj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                jh6.j("Purchase token must be set");
                                return;
                            } else {
                                sv2 sv2Var = new sv2((byte) 0);
                                sv2Var.b = b;
                                dj0Var.a(sv2Var, new rh(purchase, arrayList, str, atomicInteger, lf7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = pj0.a();
                a.a = 0;
                lj0Var.m(a.a(), Collections.singletonList(purchase), new wx6((Object) arrayList, (Object) atomicInteger, (Object) lf7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            lf7Var.run();
        }
    }

    @Override // kj0
    public final void b(pj0 pj0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((xw8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, lj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new uo0(obj3, (Object) list, (Object) pj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((xw8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, lj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new uo0(obj3, (Object) list, (Object) pj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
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
                kw1 kw1Var = (kw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                pa7 pa7Var = (pa7) obj2;
                ri2[] ri2VarArr = (ri2[]) obj;
                if (user != null) {
                    ml7 a0 = ml7.a0(k5Var.a);
                    a0.a.b(new ek7(a0, kw1Var.a(), user.id, (byte) 3));
                } else {
                    ml7 a02 = ml7.a0(k5Var.a);
                    a02.a.b(new ek7(a02, kw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = pa7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ri2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (kw1Var.getParentActivity() != null) {
                        kw1Var.i6();
                        UndoView undoView = kw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new tf(k5Var, b2));
                break;
            default:
                h88 h88Var = (h88) obj6;
                w88 w88Var = h88Var.a;
                w88Var.Z[0].setText((String) obj5);
                w88Var.Z[1].setText((String) obj4);
                w88Var.Z[2].setText((String) obj3);
                w88Var.Q1(true, true);
                h88Var.c((o28) obj2, (kt4) obj);
                break;
        }
    }

    public /* synthetic */ ei(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ei(TLRPC.User user, k5 k5Var, kw1 kw1Var, TLRPC.Chat chat, pa7 pa7Var, ri2[] ri2VarArr, iwb iwbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = kw1Var;
        this.e = chat;
        this.f = pa7Var;
        this.h = ri2VarArr;
    }
}

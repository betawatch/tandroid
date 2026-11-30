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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh implements ed, n09, ci0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jh(di0 di0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, bnd bndVar) {
        this.a = (byte) 1;
        this.c = di0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = bndVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // n09
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(gi0 gi0Var, List list) {
        di0 di0Var = (di0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        bnd bndVar = (bnd) this.h;
        if (gi0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(gi0Var.a);
            sb.append(" ");
            ck9.s(gi0Var.c, sb);
            di0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, bndVar, false);
            return;
        }
        yc4.b("BillingController.launchBillingFlow, checked consumables: OK");
        ga7 ga7Var = new ga7((Object) di0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) bndVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((ei0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            yc4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            vh0 vh0Var = di0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                kr5.i("Purchase token must be set");
                                return;
                            } else {
                                vt2 vt2Var = new vt2((byte) 0);
                                vt2Var.b = b;
                                vh0Var.a(vt2Var, new wg(purchase, arrayList, str, atomicInteger, ga7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = gi0.a();
                a.a = 0;
                di0Var.m(a.a(), Collections.singletonList(purchase), new ht6((Object) arrayList, (Object) atomicInteger, (Object) ga7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            ga7Var.run();
        }
    }

    @Override // ci0
    public final void b(gi0 gi0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((cr8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, di0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new mn0(obj3, (Object) list, (Object) gi0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((cr8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, di0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new mn0(obj3, (Object) list, (Object) gi0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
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
                cv1 cv1Var = (cv1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                y57 y57Var = (y57) obj2;
                bh2[] bh2VarArr = (bh2[]) obj;
                if (user != null) {
                    rg7 a0 = rg7.a0(k5Var.a);
                    a0.a.c(new gf7(a0, cv1Var.a(), user.id, (byte) 3));
                } else {
                    rg7 a02 = rg7.a0(k5Var.a);
                    a02.a.c(new gf7(a02, cv1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = y57Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (bh2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (cv1Var.getParentActivity() != null) {
                        cv1Var.h6();
                        UndoView undoView = cv1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new xe(k5Var, b2));
                break;
            default:
                k28 k28Var = (k28) obj6;
                z28 z28Var = k28Var.a;
                z28Var.Z[0].setText((String) obj5);
                z28Var.Z[1].setText((String) obj4);
                z28Var.Z[2].setText((String) obj3);
                z28Var.P1(true, true);
                k28Var.c((vi7) obj2, (rn4) obj);
                break;
        }
    }

    public /* synthetic */ jh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ jh(TLRPC.User user, k5 k5Var, cv1 cv1Var, TLRPC.Chat chat, y57 y57Var, bh2[] bh2VarArr, kqb kqbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = cv1Var;
        this.e = chat;
        this.f = y57Var;
        this.h = bh2VarArr;
    }
}

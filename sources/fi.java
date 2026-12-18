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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi implements wd, ge9, xj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fi(yj0 yj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, p5e p5eVar) {
        this.a = (byte) 1;
        this.c = yj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = p5eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // ge9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(bk0 bk0Var, List list) {
        yj0 yj0Var = (yj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        p5e p5eVar = (p5e) this.h;
        if (bk0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(bk0Var.a);
            sb.append(" ");
            le9.s(bk0Var.c, sb);
            yj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, p5eVar, false);
            return;
        }
        pj4.b("BillingController.launchBillingFlow, checked consumables: OK");
        rl7 rl7Var = new rl7((Object) yj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) p5eVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((zj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            pj4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            qj0 qj0Var = yj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                nn6.k("Purchase token must be set");
                                return;
                            } else {
                                ix2 ix2Var = new ix2();
                                ix2Var.a = b;
                                qj0Var.a(ix2Var, new sh(purchase, arrayList, str, atomicInteger, rl7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = bk0.a();
                a.a = 0;
                yj0Var.m(a.a(), Collections.singletonList(purchase), new e47((Object) arrayList, (Object) atomicInteger, (Object) rl7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            rl7Var.run();
        }
    }

    @Override // xj0
    public final void b(bk0 bk0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((n49) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, yj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new lp0(obj3, (Object) list, (Object) bk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((n49) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, yj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new lp0(obj3, (Object) list, (Object) bk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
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
                zw1 zw1Var = (zw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ug7 ug7Var = (ug7) obj2;
                gk2[] gk2VarArr = (gk2[]) obj;
                if (user != null) {
                    sr7 a0 = sr7.a0(k5Var.a);
                    a0.a.b(new xp7(a0, zw1Var.a(), user.id, (byte) 3));
                } else {
                    sr7 a02 = sr7.a0(k5Var.a);
                    a02.a.b(new xp7(a02, zw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = ug7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (gk2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (zw1Var.getParentActivity() != null) {
                        zw1Var.o6();
                        UndoView undoView = zw1Var.Q3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new uf(k5Var, b2));
                break;
            default:
                vf8 vf8Var = (vf8) obj6;
                lg8 lg8Var = vf8Var.a;
                lg8Var.c0[0].setText((String) obj5);
                lg8Var.c0[1].setText((String) obj4);
                lg8Var.c0[2].setText((String) obj3);
                lg8Var.Y1(true, true);
                vf8Var.c((p88) obj2, (lu4) obj);
                break;
        }
    }

    public /* synthetic */ fi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ fi(TLRPC.User user, k5 k5Var, zw1 zw1Var, TLRPC.Chat chat, ug7 ug7Var, gk2[] gk2VarArr, f6c f6cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zw1Var;
        this.e = chat;
        this.f = ug7Var;
        this.h = gk2VarArr;
    }
}

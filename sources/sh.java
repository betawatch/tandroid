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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh implements nd, a59, aj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ sh(bj0 bj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, dj0 dj0Var) {
        this.a = (byte) 1;
        this.c = bj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = dj0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // a59
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fj0 fj0Var, List list) {
        bj0 bj0Var = (bj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        dj0 dj0Var = (dj0) this.h;
        if (fj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(fj0Var.a);
            sb.append(" ");
            io9.r(fj0Var.c, sb);
            bj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, dj0Var, false);
            return;
        }
        ef4.b("BillingController.launchBillingFlow, checked consumables: OK");
        nd7 nd7Var = new nd7((Object) bj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) dj0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((cj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            ef4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            ti0 ti0Var = bj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                zf6.i("Purchase token must be set");
                                return;
                            } else {
                                iv2 iv2Var = new iv2();
                                iv2Var.a = b;
                                ti0Var.a(iv2Var, new fh(purchase, arrayList, str, atomicInteger, nd7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = fj0.a();
                a.a = 0;
                bj0Var.m(a.a(), Collections.singletonList(purchase), new lw6((Object) arrayList, (Object) atomicInteger, (Object) nd7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            nd7Var.run();
        }
    }

    @Override // aj0
    public final void b(fj0 fj0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((nv8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, bj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new ko0(obj3, (Object) list, (Object) fj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((nv8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, bj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new ko0(obj3, (Object) list, (Object) fj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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
                bw1 bw1Var = (bw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                e97 e97Var = (e97) obj2;
                ii2[] ii2VarArr = (ii2[]) obj;
                if (user != null) {
                    ak7 a0 = ak7.a0(k5Var.a);
                    a0.a.b(new ri7(a0, bw1Var.a(), user.id, (byte) 3));
                } else {
                    ak7 a02 = ak7.a0(k5Var.a);
                    a02.a.b(new ri7(a02, bw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = e97Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ii2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (bw1Var.getParentActivity() != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new gf(k5Var, b2));
                break;
            default:
                v68 v68Var = (v68) obj6;
                k78 k78Var = v68Var.a;
                k78Var.Z[0].setText((String) obj5);
                k78Var.Z[1].setText((String) obj4);
                k78Var.Z[2].setText((String) obj3);
                k78Var.Q1(true, true);
                v68Var.c((s58) obj2, (cq4) obj);
                break;
        }
    }

    public /* synthetic */ sh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ sh(TLRPC.User user, k5 k5Var, bw1 bw1Var, TLRPC.Chat chat, e97 e97Var, ii2[] ii2VarArr, hvb hvbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = bw1Var;
        this.e = chat;
        this.f = e97Var;
        this.h = ii2VarArr;
    }
}

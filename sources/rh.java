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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class rh implements md, r39, zi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ rh(aj0 aj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, cj0 cj0Var) {
        this.a = (byte) 1;
        this.c = aj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = cj0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // r39
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ej0 ej0Var, List list) {
        aj0 aj0Var = (aj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        cj0 cj0Var = (cj0) this.h;
        if (ej0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(ej0Var.a);
            sb.append(" ");
            dn9.s(ej0Var.c, sb);
            aj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, cj0Var, false);
            return;
        }
        ve4.b("BillingController.launchBillingFlow, checked consumables: OK");
        cd7 cd7Var = new cd7((Object) aj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) cj0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((bj0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            ve4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            si0 si0Var = aj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                of6.i("Purchase token must be set");
                                return;
                            } else {
                                iv2 iv2Var = new iv2();
                                iv2Var.a = b;
                                si0Var.a(iv2Var, new eh(purchase, arrayList, str, atomicInteger, cd7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = ej0.a();
                a.a = 0;
                aj0Var.m(a.a(), Collections.singletonList(purchase), new aw6((Object) arrayList, (Object) atomicInteger, (Object) cd7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            cd7Var.run();
        }
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((gu8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, aj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new jo0(obj3, (Object) list, (Object) ej0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((gu8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, aj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new jo0(obj3, (Object) list, (Object) ej0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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
                t87 t87Var = (t87) obj2;
                ii2[] ii2VarArr = (ii2[]) obj;
                if (user != null) {
                    pj7 a0 = pj7.a0(k5Var.a);
                    a0.a.c(new gi7(a0, bw1Var.a(), user.id, (byte) 3));
                } else {
                    pj7 a02 = pj7.a0(k5Var.a);
                    a02.a.c(new gi7(a02, bw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = t87Var.e1();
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
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new ff(k5Var, b2));
                break;
            default:
                l58 l58Var = (l58) obj6;
                b68 b68Var = l58Var.a;
                b68Var.Z[0].setText((String) obj5);
                b68Var.Z[1].setText((String) obj4);
                b68Var.Z[2].setText((String) obj3);
                b68Var.Q1(true, true);
                l58Var.c((of7) obj2, (tp4) obj);
                break;
        }
    }

    public /* synthetic */ rh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ rh(TLRPC.User user, k5 k5Var, bw1 bw1Var, TLRPC.Chat chat, t87 t87Var, ii2[] ii2VarArr, stb stbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = bw1Var;
        this.e = chat;
        this.f = t87Var;
        this.h = ii2VarArr;
    }
}

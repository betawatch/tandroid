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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh implements ed, a39, mi0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ jh(ni0 ni0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, pi0 pi0Var) {
        this.a = (byte) 1;
        this.c = ni0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = pi0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // a39
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ri0 ri0Var, List list) {
        ni0 ni0Var = (ni0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        pi0 pi0Var = (pi0) this.h;
        if (ri0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(ri0Var.a);
            sb.append(" ");
            nm9.r(ri0Var.c, sb);
            ni0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, pi0Var, false);
            return;
        }
        zd4.b("BillingController.launchBillingFlow, checked consumables: OK");
        jc7 jc7Var = new jc7((Object) ni0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) pi0Var, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((oi0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            zd4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            fi0 fi0Var = ni0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                te6.i("Purchase token must be set");
                                return;
                            } else {
                                pu2 pu2Var = new pu2();
                                pu2Var.a = b;
                                fi0Var.a(pu2Var, new wg(purchase, arrayList, str, atomicInteger, jc7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = ri0.a();
                a.a = 0;
                ni0Var.m(a.a(), Collections.singletonList(purchase), new gv6((Object) arrayList, (Object) atomicInteger, (Object) jc7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            jc7Var.run();
        }
    }

    @Override // mi0
    public final void f(ri0 ri0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((pt8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, ni0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new xn0(obj3, (Object) list, (Object) ri0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((pt8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, ni0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new xn0(obj3, (Object) list, (Object) ri0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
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
                ov1 ov1Var = (ov1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                z77 z77Var = (z77) obj2;
                vh2[] vh2VarArr = (vh2[]) obj;
                if (user != null) {
                    vi7 a0 = vi7.a0(k5Var.a);
                    a0.a.c(new mh7(a0, ov1Var.a(), user.id, (byte) 3));
                } else {
                    vi7 a02 = vi7.a0(k5Var.a);
                    a02.a.c(new mh7(a02, ov1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = z77Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (vh2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (ov1Var.getParentActivity() != null) {
                        ov1Var.i6();
                        UndoView undoView = ov1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new xe(k5Var, b2));
                break;
            default:
                v48 v48Var = (v48) obj6;
                l58 l58Var = v48Var.a;
                l58Var.Z[0].setText((String) obj5);
                l58Var.Z[1].setText((String) obj4);
                l58Var.Z[2].setText((String) obj3);
                l58Var.Q1(true, true);
                v48Var.c((ja7) obj2, (zo4) obj);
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

    public /* synthetic */ jh(TLRPC.User user, k5 k5Var, ov1 ov1Var, TLRPC.Chat chat, z77 z77Var, vh2[] vh2VarArr, atb atbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = ov1Var;
        this.e = chat;
        this.f = z77Var;
        this.h = vh2VarArr;
    }
}

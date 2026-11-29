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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki implements fe, v09, cj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ki(dj0 dj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nnd nndVar) {
        this.a = (byte) 1;
        this.c = dj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = nndVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // v09
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(gj0 gj0Var, List list) {
        dj0 dj0Var = (dj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        nnd nndVar = (nnd) this.h;
        if (gj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(gj0Var.a);
            sb.append(" ");
            mk9.s(gj0Var.c, sb);
            dj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, nndVar, false);
            return;
        }
        fd4.b("BillingController.launchBillingFlow, checked consumables: OK");
        cb7 cb7Var = new cb7((Object) dj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) nndVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((ej0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            fd4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            vi0 vi0Var = dj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                no5.i("Purchase token must be set");
                                return;
                            } else {
                                ru2 ru2Var = new ru2();
                                ru2Var.a = b;
                                vi0Var.a(ru2Var, new xh(purchase, arrayList, str, atomicInteger, cb7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = gj0.a();
                a.a = 0;
                dj0Var.m(a.a(), Collections.singletonList(purchase), new bu6((Object) arrayList, (Object) atomicInteger, (Object) cb7Var, (byte) 17));
            }
        }
        if (atomicInteger.get() == 0) {
            cb7Var.run();
        }
    }

    @Override // cj0
    public final void b(gj0 gj0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((kr8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, dj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new mo0(obj3, (Object) list, (Object) gj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((kr8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, dj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new mo0(obj3, (Object) list, (Object) gj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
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
                zv1 zv1Var = (zv1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                s67 s67Var = (s67) obj2;
                ai2[] ai2VarArr = (ai2[]) obj;
                if (user != null) {
                    nh7 a0 = nh7.a0(k5Var.a);
                    a0.a.c(new cg7(a0, zv1Var.a(), user.id, (byte) 3));
                } else {
                    nh7 a02 = nh7.a0(k5Var.a);
                    a02.a.c(new cg7(a02, zv1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = s67Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ai2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (zv1Var.getParentActivity() != null) {
                        zv1Var.i6();
                        UndoView undoView = zv1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new zf(k5Var, b2));
                break;
            default:
                u28 u28Var = (u28) obj6;
                j38 j38Var = u28Var.a;
                j38Var.Z[0].setText((String) obj5);
                j38Var.Z[1].setText((String) obj4);
                j38Var.Z[2].setText((String) obj3);
                j38Var.Q1(true, true);
                u28Var.c((c97) obj2, (do4) obj);
                break;
        }
    }

    public /* synthetic */ ki(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ki(TLRPC.User user, k5 k5Var, zv1 zv1Var, TLRPC.Chat chat, s67 s67Var, ai2[] ai2VarArr, wqb wqbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zv1Var;
        this.e = chat;
        this.f = s67Var;
        this.h = ai2VarArr;
    }
}

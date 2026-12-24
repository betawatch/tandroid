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
import org.telegram.tlgen.TLMethod_contacts_blockFromReplies;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei implements vd, i99, lj0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ei(mj0 mj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, syd sydVar) {
        this.a = (byte) 1;
        this.c = mj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = sydVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // i99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(pj0 pj0Var, List list) {
        mj0 mj0Var = (mj0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        syd sydVar = (syd) this.h;
        if (pj0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(pj0Var.a);
            sb.append(" ");
            nu9.s(pj0Var.c, sb);
            mj0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, sydVar, false);
            return;
        }
        zf4.b("BillingController.launchBillingFlow, checked consumables: OK");
        gg7 gg7Var = new gg7((Object) mj0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) sydVar, (byte) 2);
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
                            zf4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            ej0 ej0Var = mj0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                vi6.i("Purchase token must be set");
                                return;
                            } else {
                                aw2 aw2Var = new aw2();
                                aw2Var.a = b;
                                ej0Var.a(aw2Var, new rh(purchase, arrayList, str, atomicInteger, gg7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                h1 a = pj0.a();
                a.a = 0;
                mj0Var.m(a.a(), Collections.singletonList(purchase), new lz6((Object) arrayList, (Object) atomicInteger, (Object) gg7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            gg7Var.run();
        }
    }

    @Override // lj0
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((jz8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore, new to0(obj3, (Object) list, (Object) pj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((jz8) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore2 = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore2, new to0(obj3, (Object) list, (Object) pj0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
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
                fc7 fc7Var = (fc7) obj2;
                dj2[] dj2VarArr = (dj2[]) obj;
                if (user != null) {
                    en7 a0 = en7.a0(k5Var.a);
                    a0.a.b(new il7(a0, zv1Var.a(), user.id, (byte) 3));
                } else {
                    en7 a02 = en7.a0(k5Var.a);
                    a02.a.b(new il7(a02, zv1Var.a(), -chat.id, (byte) 3));
                }
                TLMethod_contacts_blockFromReplies tLMethod_contacts_blockFromReplies = new TLMethod_contacts_blockFromReplies();
                tLMethod_contacts_blockFromReplies.msg_id = fc7Var.i1();
                tLMethod_contacts_blockFromReplies.delete_message = true;
                tLMethod_contacts_blockFromReplies.delete_history = true;
                if (dj2VarArr[0].b()) {
                    tLMethod_contacts_blockFromReplies.report_spam = true;
                    if (zv1Var.getParentActivity() != null) {
                        zv1Var.h6();
                        UndoView undoView = zv1Var.O3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_contacts_blockFromReplies, new tf(k5Var, b2));
                break;
            default:
                ua8 ua8Var = (ua8) obj6;
                jb8 jb8Var = ua8Var.a;
                jb8Var.Z[0].setText((String) obj5);
                jb8Var.Z[1].setText((String) obj4);
                jb8Var.Z[2].setText((String) obj3);
                jb8Var.R1(true, true);
                ua8Var.c((a58) obj2, (xq4) obj);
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

    public /* synthetic */ ei(TLRPC.User user, k5 k5Var, zv1 zv1Var, TLRPC.Chat chat, fc7 fc7Var, dj2[] dj2VarArr, k0c k0cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zv1Var;
        this.e = chat;
        this.f = fc7Var;
        this.h = dj2VarArr;
    }
}

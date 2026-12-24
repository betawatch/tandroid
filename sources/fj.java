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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fj implements we, yf9, xk0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fj(yk0 yk0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, e8e e8eVar) {
        this.a = (byte) 1;
        this.c = yk0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = e8eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // yf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(bl0 bl0Var, List list) {
        yk0 yk0Var = (yk0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        e8e e8eVar = (e8e) this.h;
        if (bl0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(bl0Var.a);
            sb.append(" ");
            dg9.s(bl0Var.c, sb);
            yk0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, e8eVar, false);
            return;
        }
        tk4.b("BillingController.launchBillingFlow, checked consumables: OK");
        gm7 gm7Var = new gm7((Object) yk0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) e8eVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((zk0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            tk4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            qk0 qk0Var = yk0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                wo6.j("Purchase token must be set");
                                return;
                            } else {
                                ly2 ly2Var = new ly2();
                                ly2Var.a = b;
                                qk0Var.a(ly2Var, new si(purchase, arrayList, str, atomicInteger, gm7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = bl0.a();
                a.a = 0;
                yk0Var.m(a.a(), Collections.singletonList(purchase), new o57((Object) arrayList, (Object) atomicInteger, (Object) gm7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            gm7Var.run();
        }
    }

    @Override // xk0
    public final void b(bl0 bl0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((b69) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, yk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore, new lq0(obj3, (Object) list, (Object) bl0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((b69) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, yk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore2 = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore2, new lq0(obj3, (Object) list, (Object) bl0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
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
                yx1 yx1Var = (yx1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                fi7 fi7Var = (fi7) obj2;
                jl2[] jl2VarArr = (jl2[]) obj;
                if (user != null) {
                    et7 a0 = et7.a0(k5Var.a);
                    a0.a.b(new jr7(a0, yx1Var.a(), user.id, (byte) 3));
                } else {
                    et7 a02 = et7.a0(k5Var.a);
                    a02.a.b(new jr7(a02, yx1Var.a(), -chat.id, (byte) 3));
                }
                TLMethod_contacts_blockFromReplies tLMethod_contacts_blockFromReplies = new TLMethod_contacts_blockFromReplies();
                tLMethod_contacts_blockFromReplies.msg_id = fi7Var.i1();
                tLMethod_contacts_blockFromReplies.delete_message = true;
                tLMethod_contacts_blockFromReplies.delete_history = true;
                if (jl2VarArr[0].b()) {
                    tLMethod_contacts_blockFromReplies.report_spam = true;
                    if (yx1Var.getParentActivity() != null) {
                        yx1Var.o6();
                        UndoView undoView = yx1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_contacts_blockFromReplies, new ug(k5Var, b2));
                break;
            default:
                hh8 hh8Var = (hh8) obj6;
                wh8 wh8Var = hh8Var.a;
                wh8Var.c0[0].setText((String) obj5);
                wh8Var.c0[1].setText((String) obj4);
                wh8Var.c0[2].setText((String) obj3);
                wh8Var.Y1(true, true);
                hh8Var.c((x28) obj2, (ct4) obj);
                break;
        }
    }

    public /* synthetic */ fj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ fj(TLRPC.User user, k5 k5Var, yx1 yx1Var, TLRPC.Chat chat, fi7 fi7Var, jl2[] jl2VarArr, h8c h8cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = yx1Var;
        this.e = chat;
        this.f = fi7Var;
        this.h = jl2VarArr;
    }
}

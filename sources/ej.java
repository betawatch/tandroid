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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ej implements ve, ve9, uk0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ej(vk0 vk0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, wpf wpfVar) {
        this.a = (byte) 1;
        this.c = vk0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = wpfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // ve9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yk0 yk0Var, List list) {
        vk0 vk0Var = (vk0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        wpf wpfVar = (wpf) this.h;
        if (yk0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(yk0Var.a);
            sb.append(" ");
            dd9.r(yk0Var.c, sb);
            vk0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, wpfVar, false);
            return;
        }
        lk4.b("BillingController.launchBillingFlow, checked consumables: OK");
        fl7 fl7Var = new fl7((Object) vk0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) wpfVar, (byte) 2);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (purchase.c.optBoolean("acknowledged", true)) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str = ((wk0) it2.next()).a.c;
                        if (purchase.c().contains(str)) {
                            atomicInteger.incrementAndGet();
                            lk4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            nk0 nk0Var = vk0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                no6.j("Purchase token must be set");
                                return;
                            } else {
                                cy2 cy2Var = new cy2((byte) 0);
                                cy2Var.b = b;
                                nk0Var.a(cy2Var, new ri(purchase, arrayList, str, atomicInteger, fl7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = yk0.a();
                a.a = 0;
                vk0Var.m(a.a(), Collections.singletonList(purchase), new t47(arrayList, atomicInteger, fl7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            fl7Var.run();
        }
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((x49) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                jbd jbdVar = new jbd();
                jbdVar.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(jbdVar, new hq0(obj3, (Object) list, (Object) yk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((x49) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                jbd jbdVar2 = new jbd();
                jbdVar2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(jbdVar2, new hq0(obj3, (Object) list, (Object) yk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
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
                qx1 qx1Var = (qx1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                hh7 hh7Var = (hh7) obj2;
                zk2[] zk2VarArr = (zk2[]) obj;
                if (user != null) {
                    ms7 b0 = ms7.b0(k5Var.a);
                    b0.a.b(new pq7(b0, qx1Var.a(), user.id, (byte) 3));
                } else {
                    ms7 b02 = ms7.b0(k5Var.a);
                    b02.a.b(new pq7(b02, qx1Var.a(), -chat.id, (byte) 3));
                }
                qzc qzcVar = new qzc();
                qzcVar.msg_id = hh7Var.i1();
                qzcVar.delete_message = true;
                qzcVar.delete_history = true;
                if (zk2VarArr[0].b()) {
                    qzcVar.report_spam = true;
                    if (qx1Var.getParentActivity() != null) {
                        qx1Var.o6();
                        UndoView undoView = qx1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(qzcVar, new sg(k5Var, b2));
                break;
            default:
                cg8 cg8Var = (cg8) obj6;
                rg8 rg8Var = cg8Var.a;
                rg8Var.c0[0].setText((String) obj5);
                rg8Var.c0[1].setText((String) obj4);
                rg8Var.c0[2].setText((String) obj3);
                rg8Var.Y1(true, true);
                cg8Var.c((e28) obj2, (ts4) obj);
                break;
        }
    }

    public /* synthetic */ ej(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ej(TLRPC.User user, k5 k5Var, qx1 qx1Var, TLRPC.Chat chat, hh7 hh7Var, zk2[] zk2VarArr, bqd bqdVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = qx1Var;
        this.e = chat;
        this.f = hh7Var;
        this.h = zk2VarArr;
    }
}

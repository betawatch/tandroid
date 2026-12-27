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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ej implements ve, vf9, uk0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ej(vk0 vk0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, lrf lrfVar) {
        this.a = (byte) 1;
        this.c = vk0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = lrfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        continue;
     */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yk0 yk0Var, List list) {
        vk0 vk0Var = (vk0) this.c;
        Activity activity = (Activity) this.d;
        k5 k5Var = (k5) this.b;
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.e;
        List list2 = (List) this.f;
        lrf lrfVar = (lrf) this.h;
        if (yk0Var.a != 0) {
            StringBuilder sb = new StringBuilder("BillingController.launchBillingFlow, checked consumables: ");
            sb.append(yk0Var.a);
            sb.append(" ");
            de9.r(yk0Var.c, sb);
            vk0Var.l(activity, k5Var, inputStorePaymentPurpose, list2, lrfVar, false);
            return;
        }
        mk4.b("BillingController.launchBillingFlow, checked consumables: OK");
        ul7 ul7Var = new ul7((Object) vk0Var, (Object) activity, (Object) k5Var, (Object) inputStorePaymentPurpose, (Object) list2, (Object) lrfVar, (byte) 2);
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
                            mk4.b("BillingController.launchBillingFlow, consuming " + purchase.b());
                            nk0 nk0Var = vk0Var.d;
                            String b = purchase.b();
                            if (b == null) {
                                po6.j("Purchase token must be set");
                                return;
                            } else {
                                dy2 dy2Var = new dy2((byte) 0);
                                dy2Var.b = b;
                                nk0Var.a(dy2Var, new ri(purchase, arrayList, str, atomicInteger, ul7Var));
                            }
                        }
                    }
                }
            } else {
                atomicInteger.incrementAndGet();
                g1 a = yk0.a();
                a.a = 0;
                vk0Var.m(a.a(), Collections.singletonList(purchase), new h57(arrayList, atomicInteger, ul7Var, (byte) 16));
            }
        }
        if (atomicInteger.get() == 0) {
            ul7Var.run();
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
                tL_inputStorePaymentPremiumGiftCode.currency = ((w59) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                tcd tcdVar = new tcd();
                tcdVar.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tcdVar, new hq0(obj3, (Object) list, (Object) yk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                break;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                tL_inputStorePaymentPremiumGiveaway.currency = ((w59) list.get(0)).a().c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (r0.b / 1000000.0d));
                tcd tcdVar2 = new tcd();
                tcdVar2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tcdVar2, new hq0(obj3, (Object) list, (Object) yk0Var, obj2, obj, (Object) tL_inputStorePaymentPremiumGiveaway, (byte) 0));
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
                rx1 rx1Var = (rx1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                vh7 vh7Var = (vh7) obj2;
                al2[] al2VarArr = (al2[]) obj;
                if (user != null) {
                    at7 b0 = at7.b0(k5Var.a);
                    b0.a.b(new er7(b0, rx1Var.a(), user.id, (byte) 3));
                } else {
                    at7 b02 = at7.b0(k5Var.a);
                    b02.a.b(new er7(b02, rx1Var.a(), -chat.id, (byte) 3));
                }
                y0d y0dVar = new y0d();
                y0dVar.msg_id = vh7Var.i1();
                y0dVar.delete_message = true;
                y0dVar.delete_history = true;
                if (al2VarArr[0].b()) {
                    y0dVar.report_spam = true;
                    if (rx1Var.getParentActivity() != null) {
                        rx1Var.o6();
                        UndoView undoView = rx1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(y0dVar, new sg(k5Var, b2));
                break;
            default:
                ch8 ch8Var = (ch8) obj6;
                rh8 rh8Var = ch8Var.a;
                rh8Var.c0[0].setText((String) obj5);
                rh8Var.c0[1].setText((String) obj4);
                rh8Var.c0[2].setText((String) obj3);
                rh8Var.Y1(true, true);
                ch8Var.c((s28) obj2, (us4) obj);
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

    public /* synthetic */ ej(TLRPC.User user, k5 k5Var, rx1 rx1Var, TLRPC.Chat chat, vh7 vh7Var, al2[] al2VarArr, krd krdVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = rx1Var;
        this.e = chat;
        this.f = vh7Var;
        this.h = al2VarArr;
    }
}

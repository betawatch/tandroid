// default package

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class jq0 {
    public static HashMap a;

    public static void a(long j, List list, ege egeVar, ege egeVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
        wp7 w1 = wp7.w1(aee.w0);
        xfd xfdVar = new xfd();
        xfdVar.slots = new ArrayList<>();
        xfdVar.peer = w1.n1(-j);
        xfdVar.flags |= 1;
        xfdVar.slots.addAll(list);
        connectionsManager.sendRequest(xfdVar, new aq0(egeVar2, w1, egeVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) wp7.w1(aee.w0).r4.M0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
            String str = tL_premiumGiftCodeOption.store_product;
            if (tL_premiumGiftCodeOption.users == i) {
                arrayList.add(tL_premiumGiftCodeOption);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) it2.next();
                if (tL_premiumGiftCodeOption2.users == 1) {
                    arrayList.add(tL_premiumGiftCodeOption2);
                }
            }
        }
        return arrayList;
    }

    public static List d(ArrayList arrayList) {
        if (!j()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
            if (tL_premiumGiftCodeOption.store_product != null) {
                arrayList2.add(tL_premiumGiftCodeOption);
            }
        }
        return arrayList2;
    }

    public static void e(hh7 hh7Var, ege egeVar, ege egeVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
        wp7 w1 = wp7.w1(aee.w0);
        gcd gcdVar = new gcd();
        gcdVar.msg_id = hh7Var.i1();
        gcdVar.peer = w1.n1(hh7.F1(hh7Var.k.peer_id));
        connectionsManager.sendRequest(gcdVar, new cq0(egeVar2, egeVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        wp7 w1 = wp7.w1(aee.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i);
            if (cm3.y(dialog.id) && xg2.R(w1.O0(Long.valueOf(-dialog.id)))) {
                long j2 = dialog.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return wp7.w1(aee.w0).r4.P0.f();
    }

    public static int h() {
        return (int) wp7.w1(aee.w0).r4.N0.f();
    }

    public static long i() {
        return wp7.w1(aee.w0).r4.Q0.f();
    }

    public static boolean j() {
        if (z31.b()) {
            return false;
        }
        return vk0.h().j();
    }

    public static boolean k() {
        return wp7.w1(aee.w0).r4.M0.f() > 0;
    }

    public static int l(int i, TLRPC.Chat chat, ege egeVar) {
        Pair pair;
        if (chat == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                egeVar.a(list);
                return -1;
            }
        }
        wp7 w1 = wp7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        kcd kcdVar = new kcd();
        if (chat != null) {
            kcdVar.boost_peer = w1.n1(-chat.id);
        }
        return connectionsManager.sendRequest(kcdVar, new io7((Object) chat, i, (Object) egeVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption, TLRPC.Chat chat, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, ege egeVar, ege egeVar2) {
        int i = aee.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = aee.w0;
        if (j) {
            wp7 w1 = wp7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
            TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = new TLRPC.TL_inputStorePaymentPremiumGiftCode();
            tL_inputStorePaymentPremiumGiftCode.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.User) {
                    tL_inputStorePaymentPremiumGiftCode.users.add(w1.u1((TLRPC.User) tLObject));
                }
            }
            if (chat != null) {
                tL_inputStorePaymentPremiumGiftCode.flags = 1;
                tL_inputStorePaymentPremiumGiftCode.boost_peer = w1.n1(-chat.id);
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputStorePaymentPremiumGiftCode.flags |= 2;
                tL_inputStorePaymentPremiumGiftCode.message = tL_textWithEntities;
            }
            q53 q53Var = new q53();
            q53Var.c = "inapp";
            q53Var.b = tL_premiumGiftCodeOption.store_product;
            vk0.h().o(Arrays.asList(q53Var.a()), new ej((Object) tL_inputStorePaymentPremiumGiftCode, (Object) tL_premiumGiftCodeOption, (Object) connectionsManager, (Object) egeVar2, (Object) egeVar, (Object) eVar, (byte) 2));
            return;
        }
        wp7 w12 = wp7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(aee.w0);
        icd icdVar = new icd();
        TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
        TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode2 = new TLRPC.TL_inputStorePaymentPremiumGiftCode();
        tL_inputStorePaymentPremiumGiftCode2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject2 = (TLObject) obj2;
            if (tLObject2 instanceof TLRPC.User) {
                tL_inputStorePaymentPremiumGiftCode2.users.add(w12.u1((TLRPC.User) tLObject2));
            }
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            tL_inputStorePaymentPremiumGiftCode2.flags |= 2;
            tL_inputStorePaymentPremiumGiftCode2.message = tL_textWithEntities;
        }
        if (chat != null) {
            tL_inputStorePaymentPremiumGiftCode2.flags |= 1;
            tL_inputStorePaymentPremiumGiftCode2.boost_peer = w12.n1(-chat.id);
        }
        tL_inputStorePaymentPremiumGiftCode2.currency = tL_premiumGiftCodeOption.currency;
        tL_inputStorePaymentPremiumGiftCode2.amount = tL_premiumGiftCodeOption.amount;
        tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiftCode2;
        tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption;
        JSONObject u = nz0.u(eVar.getResourceProvider(), false);
        if (u != null) {
            e1c e1cVar = new e1c();
            icdVar.theme_params = e1cVar;
            e1cVar.data = u.toString();
        }
        icdVar.invoice = tL_inputInvoicePremiumGiftCode;
        connectionsManager2.sendRequest(icdVar, new dq0((Object) egeVar2, (Object) w12, (Object) tL_inputInvoicePremiumGiftCode, (Object) eVar, (Object) egeVar, (byte) 1));
    }

    public static int n(long j) {
        if (j < System.currentTimeMillis() + 120000) {
            j = System.currentTimeMillis() + 120000;
        }
        return (int) (j / 1000);
    }

    public static void o(int i, ArrayList arrayList) {
        HashMap hashMap = a;
        if (hashMap == null) {
            hashMap = new HashMap();
            a = hashMap;
        }
        hashMap.put(Integer.valueOf(i), new Pair(Long.valueOf(System.currentTimeMillis()), arrayList));
    }
}

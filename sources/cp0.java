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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class cp0 {
    public static HashMap a;

    public static void a(long j, List list, xjf xjfVar, xjf xjfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
        rd7 w1 = rd7.w1(yhf.w0);
        lle lleVar = new lle();
        lleVar.slots = new ArrayList<>();
        lleVar.peer = w1.n1(-j);
        lleVar.flags |= 1;
        lleVar.slots.addAll(list);
        connectionsManager.sendRequest(lleVar, new to0(xjfVar2, w1, xjfVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) rd7.w1(yhf.w0).r4.O0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zoc zocVar = (zoc) it.next();
            String str = zocVar.store_product;
            if (zocVar.users == i) {
                arrayList.add(zocVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                zoc zocVar2 = (zoc) it2.next();
                if (zocVar2.users == 1) {
                    arrayList.add(zocVar2);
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
            zoc zocVar = (zoc) obj;
            if (zocVar.store_product != null) {
                arrayList2.add(zocVar);
            }
        }
        return arrayList2;
    }

    public static void e(n57 n57Var, xjf xjfVar, xjf xjfVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
        rd7 w1 = rd7.w1(yhf.w0);
        uhe uheVar = new uhe();
        uheVar.msg_id = n57Var.j1();
        uheVar.peer = w1.n1(n57.G1(n57Var.k.peer_id));
        connectionsManager.sendRequest(uheVar, new uo0(xjfVar2, xjfVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        rd7 w1 = rd7.w1(yhf.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            krb krbVar = (krb) arrayList2.get(i);
            if (pth.y(krbVar.id) && lc2.R(w1.O0(Long.valueOf(-krbVar.id)))) {
                long j2 = krbVar.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return rd7.w1(yhf.w0).r4.R0.f();
    }

    public static int h() {
        return (int) rd7.w1(yhf.w0).r4.P0.f();
    }

    public static long i() {
        return rd7.w1(yhf.w0).r4.S0.f();
    }

    public static boolean j() {
        if (i21.b()) {
            return false;
        }
        return vj0.h().j();
    }

    public static boolean k() {
        return rd7.w1(yhf.w0).r4.O0.f() > 0;
    }

    public static int l(int i, jlb jlbVar, xjf xjfVar) {
        Pair pair;
        if (jlbVar == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                xjfVar.a(list);
                return -1;
            }
        }
        rd7 w1 = rd7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        yhe yheVar = new yhe();
        if (jlbVar != null) {
            yheVar.boost_peer = w1.n1(-jlbVar.id);
        }
        return connectionsManager.sendRequest(yheVar, new gc7((Object) jlbVar, i, (Object) xjfVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, zoc zocVar, jlb jlbVar, h1d h1dVar, e eVar, xjf xjfVar, xjf xjfVar2) {
        int i = yhf.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = yhf.w0;
        if (j) {
            rd7 w1 = rd7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
            u5c u5cVar = new u5c();
            u5cVar.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof w8d) {
                    u5cVar.users.add(w1.u1((w8d) tLObject));
                }
            }
            if (jlbVar != null) {
                u5cVar.flags = 1;
                u5cVar.boost_peer = w1.n1(-jlbVar.id);
            }
            if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text)) {
                u5cVar.message = h1dVar;
            }
            k5 k5Var = new k5();
            k5Var.b = "inapp";
            k5Var.a = zocVar.store_product;
            vj0.h().o(Arrays.asList(k5Var.a()), new vi((Object) u5cVar, (Object) zocVar, (Object) connectionsManager, (Object) xjfVar2, (Object) xjfVar, (Object) eVar, (byte) 3));
            return;
        }
        rd7 w12 = rd7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yhf.w0);
        whe wheVar = new whe();
        r0c r0cVar = new r0c();
        u5c u5cVar2 = new u5c();
        u5cVar2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject2 = (TLObject) obj2;
            if (tLObject2 instanceof w8d) {
                u5cVar2.users.add(w12.u1((w8d) tLObject2));
            }
        }
        if (h1dVar != null && !TextUtils.isEmpty(h1dVar.text)) {
            u5cVar2.message = h1dVar;
        }
        if (jlbVar != null) {
            u5cVar2.boost_peer = w12.n1(-jlbVar.id);
        }
        u5cVar2.currency = zocVar.currency;
        u5cVar2.amount = zocVar.amount;
        r0cVar.purpose = u5cVar2;
        r0cVar.option = zocVar;
        JSONObject u = xx0.u(eVar.getResourceProvider(), false);
        if (u != null) {
            vpb vpbVar = new vpb();
            wheVar.theme_params = vpbVar;
            vpbVar.data = u.toString();
        }
        wheVar.invoice = r0cVar;
        connectionsManager2.sendRequest(wheVar, new wo0((Object) xjfVar2, (Object) w12, (Object) r0cVar, (Object) eVar, (Object) xjfVar, (byte) 1));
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

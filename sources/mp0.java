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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class mp0 {
    public static HashMap a;

    public static void a(long j, List list, d8f d8fVar, d8f d8fVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        gj7 w1 = gj7.w1(b6f.w0);
        f9e f9eVar = new f9e();
        f9eVar.slots = new ArrayList<>();
        f9eVar.peer = w1.n1(-j);
        f9eVar.flags |= 1;
        f9eVar.slots.addAll(list);
        connectionsManager.sendRequest(f9eVar, new dp0(d8fVar2, w1, d8fVar, (byte) 0), 66);
    }

    public static int b() {
        return (int) gj7.w1(b6f.w0).r4.M0.f();
    }

    public static ArrayList c(int i, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ckc ckcVar = (ckc) it.next();
            String str = ckcVar.store_product;
            if (ckcVar.users == i) {
                arrayList.add(ckcVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ckc ckcVar2 = (ckc) it2.next();
                if (ckcVar2.users == 1) {
                    arrayList.add(ckcVar2);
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
            ckc ckcVar = (ckc) obj;
            if (ckcVar.store_product != null) {
                arrayList2.add(ckcVar);
            }
        }
        return arrayList2;
    }

    public static void e(xa7 xa7Var, d8f d8fVar, d8f d8fVar2) {
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        gj7 w1 = gj7.w1(b6f.w0);
        o5e o5eVar = new o5e();
        o5eVar.msg_id = xa7Var.j1();
        o5eVar.peer = w1.n1(xa7.G1(xa7Var.k.peer_id));
        connectionsManager.sendRequest(o5eVar, new ep0(d8fVar2, d8fVar, (byte) 1));
    }

    public static ArrayList f(long j) {
        ArrayList arrayList = new ArrayList();
        gj7 w1 = gj7.w1(b6f.w0);
        ArrayList arrayList2 = w1.y;
        for (int i = 0; i < arrayList2.size(); i++) {
            yxb yxbVar = (yxb) arrayList2.get(i);
            if (fj3.y(yxbVar.id) && pe2.R(w1.O0(Long.valueOf(-yxbVar.id)))) {
                long j2 = yxbVar.id;
                if ((-j2) != j) {
                    arrayList.add(w1.n1(j2));
                }
            }
        }
        return arrayList;
    }

    public static long g() {
        return gj7.w1(b6f.w0).r4.P0.f();
    }

    public static int h() {
        return (int) gj7.w1(b6f.w0).r4.N0.f();
    }

    public static long i() {
        return gj7.w1(b6f.w0).r4.Q0.f();
    }

    public static boolean j() {
        if (y21.b()) {
            return false;
        }
        return ck0.h().j();
    }

    public static boolean k() {
        return gj7.w1(b6f.w0).r4.M0.f() > 0;
    }

    public static int l(int i, tub tubVar, d8f d8fVar) {
        Pair pair;
        if (tubVar == null) {
            HashMap hashMap = a;
            List list = null;
            if (hashMap != null && (pair = (Pair) hashMap.get(Integer.valueOf(i))) != null && System.currentTimeMillis() - ((Long) pair.first).longValue() < 1800000) {
                list = (List) pair.second;
            }
            if (list != null) {
                d8fVar.a(list);
                return -1;
            }
        }
        gj7 w1 = gj7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        s5e s5eVar = new s5e();
        if (tubVar != null) {
            s5eVar.boost_peer = w1.n1(-tubVar.id);
        }
        return connectionsManager.sendRequest(s5eVar, new uh7((Object) tubVar, i, (Object) d8fVar, (byte) 1));
    }

    public static void m(ArrayList arrayList, ckc ckcVar, tub tubVar, TLRPC.TL_textWithEntities tL_textWithEntities, e eVar, d8f d8fVar, d8f d8fVar2) {
        int i = b6f.w0;
        HashMap hashMap = a;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
        boolean j = j();
        int i2 = b6f.w0;
        if (j) {
            gj7 w1 = gj7.w1(i2);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
            p8c p8cVar = new p8c();
            p8cVar.users = new ArrayList<>();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof qzc) {
                    p8cVar.users.add(w1.u1((qzc) tLObject));
                }
            }
            if (tubVar != null) {
                p8cVar.flags = 1;
                p8cVar.boost_peer = w1.n1(-tubVar.id);
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                p8cVar.flags |= 2;
                p8cVar.message = tL_textWithEntities;
            }
            q75 q75Var = new q75();
            q75Var.b = "inapp";
            q75Var.a = ckcVar.store_product;
            ck0.h().o(Arrays.asList(q75Var.a()), new ui((Object) p8cVar, (Object) ckcVar, (Object) connectionsManager, (Object) d8fVar2, (Object) d8fVar, (Object) eVar, (byte) 3));
            return;
        }
        gj7 w12 = gj7.w1(i2);
        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(b6f.w0);
        q5e q5eVar = new q5e();
        p4c p4cVar = new p4c();
        p8c p8cVar2 = new p8c();
        p8cVar2.users = new ArrayList<>();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TLObject tLObject2 = (TLObject) obj2;
            if (tLObject2 instanceof qzc) {
                p8cVar2.users.add(w12.u1((qzc) tLObject2));
            }
        }
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            p8cVar2.flags |= 2;
            p8cVar2.message = tL_textWithEntities;
        }
        if (tubVar != null) {
            p8cVar2.flags |= 1;
            p8cVar2.boost_peer = w12.n1(-tubVar.id);
        }
        p8cVar2.currency = ckcVar.currency;
        p8cVar2.amount = ckcVar.amount;
        p4cVar.purpose = p8cVar2;
        p4cVar.option = ckcVar;
        JSONObject u = ny0.u(eVar.getResourceProvider(), false);
        if (u != null) {
            vxb vxbVar = new vxb();
            q5eVar.theme_params = vxbVar;
            vxbVar.data = u.toString();
        }
        q5eVar.invoice = p4cVar;
        connectionsManager2.sendRequest(q5eVar, new hp0((Object) d8fVar2, (Object) w12, (Object) p4cVar, (Object) eVar, (Object) d8fVar, (byte) 1));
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

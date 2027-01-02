// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ i87(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                jq7.f(rd7Var.currentAccount).k(jq7.b3, new Object[0]);
                break;
            case 1:
                md6.D0().j(rd7Var.currentAccount);
                break;
            case 2:
                i87 i87Var = rd7Var.G4;
                pm.r(i87Var);
                long currentTime = rd7Var.N3 - rd7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    pm.i3(i87Var, currentTime);
                    break;
                }
                break;
            case 3:
                a.w();
                ConnectionsManager connectionsManager = rd7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 4:
                yhf userConfig = rd7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 5:
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                rd7Var.B5();
                break;
            case 6:
                rd7Var.h2 = false;
                break;
            case 7:
                if (rd7Var.r4.J0.f) {
                    ConcurrentHashMap concurrentHashMap = l9g.a;
                    pm.h3(new hja((byte) 28));
                    break;
                }
                break;
            case 8:
                rd7Var.c3(true);
                break;
            case 9:
                rd7Var.K(false);
                break;
            case 10:
                SharedPreferences sharedPreferences = rd7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                rd7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 11:
                rd7Var.q(null, null, null);
                break;
            case 12:
                rd7Var.getNotificationCenter().k(jq7.G1, new Object[0]);
                break;
            case 13:
                rd7Var.getNotificationCenter().k(49, new Object[0]);
                rd7Var.getNotificationCenter().k(2, 2);
                rd7Var.getUserConfig().u(true);
                break;
            case 14:
                HashSet hashSet = rd7Var.c5;
                if (!hashSet.isEmpty()) {
                    une uneVar = new une();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        uneVar.id.add(rd7Var.u1(rd7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!uneVar.id.isEmpty()) {
                        rd7Var.getConnectionsManager().sendRequest(uneVar, new c87(rd7Var, arrayList, null == true ? 1 : 0));
                        break;
                    }
                }
                break;
            case 15:
                xj6 xj6Var = new xj6();
                HashSet hashSet2 = rd7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) xj6Var.f(((gva) pair.first).a);
                    if (pair2 == null) {
                        long j = ((gva) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        xj6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((gva) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < xj6Var.m(); i++) {
                    Pair pair3 = (Pair) xj6Var.n(i);
                    long j2 = xj6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    zde zdeVar = new zde();
                    zdeVar.id = new ArrayList<>();
                    zdeVar.peer = rd7Var.n1(j2);
                    zdeVar.id.addAll(hashSet3);
                    zdeVar.push = z;
                    rd7Var.getConnectionsManager().sendRequest(zdeVar, null);
                }
                break;
            case 16:
                rd7Var.getNotificationsController().g(0);
                break;
            case 17:
                rd7Var.getNotificationsController().g(1);
                break;
            case 18:
                rd7Var.getNotificationsController().g(2);
                break;
            case 19:
                rd7Var.getNotificationCenter().k(jq7.W3, new Object[0]);
                break;
            case 20:
                rd7Var.getNotificationCenter().k(jq7.c3, new Object[0]);
                break;
            case 21:
                rd7Var.getNotificationCenter().k(2, 4);
                break;
            case 22:
                rd7Var.getNotificationCenter().k(2, 64);
                break;
            case 23:
                rd7Var.x2 = 0L;
                rd7Var.B2 = null;
                rd7Var.r2 = rd7Var.getConnectionsManager().getCurrentTime() + 3600;
                rd7.g1().edit().putLong("proxy_dialog", rd7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", rd7Var.r2).commit();
                break;
            case 24:
                rd7Var.S = true;
                break;
            case 25:
                rd7Var.s3();
                break;
            case 26:
                rd7Var.s3();
                break;
            case 27:
                krb krbVar = rd7Var.v2;
                if (krbVar != null) {
                    long j3 = krbVar.id;
                    if (j3 < 0) {
                        jlb O0 = rd7Var.O0(Long.valueOf(-j3));
                        if (lc2.r0(O0) || O0.restricted) {
                            rd7Var.v4(rd7Var.v2);
                        }
                    } else {
                        rd7Var.v4(krbVar);
                    }
                    rd7Var.v2 = null;
                    rd7Var.m5(null);
                    rd7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 28:
                rd7Var.getMessagesStorage().z1(false);
                pm.h3(new vb7(rd7Var, (byte) 6));
                break;
            default:
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}

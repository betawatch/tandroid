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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;

    public /* synthetic */ dl7(wp7 wp7Var, byte b) {
        this.a = b;
        this.b = wp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                q28.f(wp7Var.currentAccount).k(q28.b3, new Object[0]);
                break;
            case 1:
                oo6.D0().j(wp7Var.currentAccount);
                break;
            case 2:
                wp7Var.h2 = false;
                break;
            case 3:
                e91 e91Var = wp7Var.C4;
                if (e91Var != null) {
                    e91Var.a(Boolean.TRUE);
                    wp7Var.C4 = null;
                    break;
                }
                break;
            case 4:
                wp7Var.getNotificationCenter().k(q28.P2, new Object[0]);
                break;
            case 5:
                e91 e91Var2 = wp7Var.C4;
                if (e91Var2 != null) {
                    e91Var2.a(Boolean.TRUE);
                    wp7Var.C4 = null;
                    break;
                }
                break;
            case 6:
                e91 e91Var3 = wp7Var.C4;
                if (e91Var3 != null) {
                    e91Var3.a(Boolean.FALSE);
                    wp7Var.C4 = null;
                    break;
                }
                break;
            case 7:
                wp7Var.u3();
                break;
            case 8:
                wp7 messagesController = wp7Var.getMessagesController();
                wp7Var.getNotificationCenter().a(messagesController, q28.W1);
                wp7Var.getNotificationCenter().a(messagesController, q28.X1);
                wp7Var.getNotificationCenter().a(messagesController, q28.Y1);
                wp7Var.getNotificationCenter().a(messagesController, q28.a2);
                wp7Var.getNotificationCenter().a(messagesController, q28.b2);
                wp7Var.getNotificationCenter().a(messagesController, 21);
                wp7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 9:
                dl7 dl7Var = wp7Var.G4;
                an.r(dl7Var);
                long currentTime = wp7Var.N3 - wp7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    an.i3(dl7Var, currentTime);
                    break;
                }
                break;
            case 10:
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                wp7Var.D5();
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = wp7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                aee userConfig = wp7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                if (wp7Var.r4.I0.f) {
                    ConcurrentHashMap concurrentHashMap = g6f.a;
                    an.h3(new xab((byte) 24));
                    break;
                }
                break;
            case 14:
                wp7Var.q(null, null, null);
                break;
            case 15:
                wp7Var.e3(true);
                break;
            case 16:
                wp7Var.K(false);
                break;
            case 17:
                SharedPreferences sharedPreferences = wp7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                wp7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 18:
                wp7Var.getNotificationsController().g(0);
                break;
            case 19:
                wp7Var.getNotificationsController().g(1);
                break;
            case 20:
                wp7Var.getNotificationsController().g(2);
                break;
            case 21:
                wp7Var.getNotificationCenter().k(49, new Object[0]);
                wp7Var.getNotificationCenter().k(2, 2);
                wp7Var.getUserConfig().u(true);
                break;
            case 22:
                wp7Var.getNotificationCenter().k(q28.G1, new Object[0]);
                break;
            case 23:
                wp7Var.getNotificationCenter().k(q28.W3, new Object[0]);
                break;
            case 24:
                wp7Var.getNotificationCenter().k(q28.c3, new Object[0]);
                break;
            case 25:
                HashSet hashSet = wp7Var.c5;
                if (!hashSet.isEmpty()) {
                    iid iidVar = new iid();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        iidVar.id.add(wp7Var.u1(wp7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!iidVar.id.isEmpty()) {
                        wp7Var.getConnectionsManager().sendRequest(iidVar, new k34(wp7Var, arrayList, (byte) 29));
                        break;
                    }
                }
                break;
            case 26:
                wp7Var.S = true;
                break;
            case 27:
                dv6 dv6Var = new dv6();
                HashSet hashSet2 = wp7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) dv6Var.f(((mfb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((mfb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        dv6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((mfb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < dv6Var.m(); i++) {
                    Pair pair3 = (Pair) dv6Var.n(i);
                    long j2 = dv6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    n8d n8dVar = new n8d();
                    n8dVar.id = new ArrayList<>();
                    n8dVar.peer = wp7Var.n1(j2);
                    n8dVar.id.addAll(hashSet3);
                    n8dVar.push = z;
                    wp7Var.getConnectionsManager().sendRequest(n8dVar, null);
                }
                break;
            case 28:
                wp7Var.getNotificationCenter().k(2, 4);
                break;
            default:
                wp7Var.x2 = 0L;
                wp7Var.B2 = null;
                wp7Var.r2 = wp7Var.getConnectionsManager().getCurrentTime() + 3600;
                wp7.g1().edit().putLong("proxy_dialog", wp7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", wp7Var.r2).commit();
                break;
        }
    }
}

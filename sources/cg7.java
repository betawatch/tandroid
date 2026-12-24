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
import org.telegram.tlgen.TLMethod_messages_reportMessagesDelivery;
import org.telegram.tlgen.TLMethod_users_getRequirementsToContact;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;

    public /* synthetic */ cg7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                xw7.f(pk7Var.currentAccount).k(xw7.b3, new Object[0]);
                break;
            case 1:
                wi6.D0().j(pk7Var.currentAccount);
                break;
            case 2:
                pk7Var.e2 = false;
                break;
            case 3:
                r71 r71Var = pk7Var.y4;
                if (r71Var != null) {
                    r71Var.a(Boolean.TRUE);
                    pk7Var.y4 = null;
                    break;
                }
                break;
            case 4:
                pk7Var.getNotificationCenter().k(xw7.P2, new Object[0]);
                break;
            case 5:
                r71 r71Var2 = pk7Var.y4;
                if (r71Var2 != null) {
                    r71Var2.a(Boolean.TRUE);
                    pk7Var.y4 = null;
                    break;
                }
                break;
            case 6:
                r71 r71Var3 = pk7Var.y4;
                if (r71Var3 != null) {
                    r71Var3.a(Boolean.FALSE);
                    pk7Var.y4 = null;
                    break;
                }
                break;
            case 7:
                pk7Var.r3();
                break;
            case 8:
                pk7 messagesController = pk7Var.getMessagesController();
                pk7Var.getNotificationCenter().a(messagesController, xw7.W1);
                pk7Var.getNotificationCenter().a(messagesController, xw7.X1);
                pk7Var.getNotificationCenter().a(messagesController, xw7.Y1);
                pk7Var.getNotificationCenter().a(messagesController, xw7.a2);
                pk7Var.getNotificationCenter().a(messagesController, xw7.b2);
                pk7Var.getNotificationCenter().a(messagesController, 21);
                pk7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 9:
                cg7 cg7Var = pk7Var.C4;
                bm.r(cg7Var);
                long currentTime = pk7Var.K3 - pk7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.h3(cg7Var, currentTime);
                    break;
                }
                break;
            case 10:
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                pk7Var.z5();
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = pk7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                znc userConfig = pk7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                pk7Var.q(null, null, null);
                break;
            case 14:
                if (pk7Var.n4.H0.f) {
                    ConcurrentHashMap concurrentHashMap = zed.a;
                    bm.g3(new g4b((byte) 25));
                    break;
                }
                break;
            case 15:
                pk7Var.b3(true);
                break;
            case 16:
                pk7Var.K(false);
                break;
            case 17:
                SharedPreferences sharedPreferences = pk7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                pk7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 18:
                pk7Var.getNotificationCenter().k(49, new Object[0]);
                pk7Var.getNotificationCenter().k(2, 2);
                pk7Var.getUserConfig().u(true);
                break;
            case 19:
                pk7Var.getNotificationsController().g(0);
                break;
            case 20:
                pk7Var.getNotificationsController().g(1);
                break;
            case 21:
                pk7Var.getNotificationsController().g(2);
                break;
            case 22:
                pk7Var.getNotificationCenter().k(xw7.G1, new Object[0]);
                break;
            case 23:
                pk7Var.getNotificationCenter().k(xw7.W3, new Object[0]);
                break;
            case 24:
                pk7Var.getNotificationCenter().k(xw7.c3, new Object[0]);
                break;
            case 25:
                HashSet hashSet = pk7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        tLMethod_users_getRequirementsToContact.id.add(pk7Var.s1(pk7Var.Z1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!tLMethod_users_getRequirementsToContact.id.isEmpty()) {
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_users_getRequirementsToContact, new ze7(pk7Var, arrayList, null == true ? 1 : 0));
                        break;
                    }
                }
                break;
            case 26:
                kp6 kp6Var = new kp6();
                HashSet hashSet2 = pk7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) kp6Var.f(((t8b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((t8b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        kp6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((t8b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < kp6Var.m(); i++) {
                    Pair pair3 = (Pair) kp6Var.n(i);
                    long j2 = kp6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLMethod_messages_reportMessagesDelivery tLMethod_messages_reportMessagesDelivery = new TLMethod_messages_reportMessagesDelivery();
                    tLMethod_messages_reportMessagesDelivery.peer = pk7Var.l1(j2);
                    tLMethod_messages_reportMessagesDelivery.id.addAll(hashSet3);
                    tLMethod_messages_reportMessagesDelivery.push = z;
                    pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_reportMessagesDelivery, null);
                }
                break;
            case 27:
                pk7Var.P = true;
                break;
            case 28:
                pk7Var.u2 = 0L;
                pk7Var.y2 = null;
                pk7Var.o2 = pk7Var.getConnectionsManager().getCurrentTime() + 3600;
                pk7.e1().edit().putLong("proxy_dialog", pk7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", pk7Var.o2).commit();
                break;
            default:
                pk7Var.getNotificationCenter().k(2, 4);
                break;
        }
    }
}

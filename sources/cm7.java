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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class cm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;

    public /* synthetic */ cm7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                j38.f(pq7Var.currentAccount).k(j38.b3, new Object[0]);
                break;
            case 1:
                xo6.D0().j(pq7Var.currentAccount);
                break;
            case 2:
                pq7Var.h2 = false;
                break;
            case 3:
                l91 l91Var = pq7Var.C4;
                if (l91Var != null) {
                    l91Var.a(Boolean.TRUE);
                    pq7Var.C4 = null;
                    break;
                }
                break;
            case 4:
                pq7Var.getNotificationCenter().k(j38.P2, new Object[0]);
                break;
            case 5:
                l91 l91Var2 = pq7Var.C4;
                if (l91Var2 != null) {
                    l91Var2.a(Boolean.TRUE);
                    pq7Var.C4 = null;
                    break;
                }
                break;
            case 6:
                l91 l91Var3 = pq7Var.C4;
                if (l91Var3 != null) {
                    l91Var3.a(Boolean.FALSE);
                    pq7Var.C4 = null;
                    break;
                }
                break;
            case 7:
                pq7Var.t3();
                break;
            case 8:
                pq7 messagesController = pq7Var.getMessagesController();
                pq7Var.getNotificationCenter().a(messagesController, j38.W1);
                pq7Var.getNotificationCenter().a(messagesController, j38.X1);
                pq7Var.getNotificationCenter().a(messagesController, j38.Y1);
                pq7Var.getNotificationCenter().a(messagesController, j38.a2);
                pq7Var.getNotificationCenter().a(messagesController, j38.b2);
                pq7Var.getNotificationCenter().a(messagesController, 21);
                pq7Var.getNotificationCenter().a(messagesController, 51);
                break;
            case 9:
                cm7 cm7Var = pq7Var.G4;
                cn.r(cm7Var);
                long currentTime = pq7Var.N3 - pq7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    cn.h3(cm7Var, currentTime);
                    break;
                }
                break;
            case 10:
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                pq7Var.B5();
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = pq7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                hwc userConfig = pq7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                pq7Var.q(null, null, null);
                break;
            case 14:
                if (pq7Var.r4.H0.f) {
                    ConcurrentHashMap concurrentHashMap = ood.a;
                    cn.g3(new ccb((byte) 25));
                    break;
                }
                break;
            case 15:
                pq7Var.d3(true);
                break;
            case 16:
                pq7Var.K(false);
                break;
            case 17:
                SharedPreferences sharedPreferences = pq7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                pq7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 18:
                pq7Var.getNotificationCenter().k(49, new Object[0]);
                pq7Var.getNotificationCenter().k(2, 2);
                pq7Var.getUserConfig().u(true);
                break;
            case 19:
                pq7Var.getNotificationsController().g(0);
                break;
            case 20:
                pq7Var.getNotificationsController().g(1);
                break;
            case 21:
                pq7Var.getNotificationsController().g(2);
                break;
            case 22:
                pq7Var.getNotificationCenter().k(j38.G1, new Object[0]);
                break;
            case 23:
                pq7Var.getNotificationCenter().k(j38.W3, new Object[0]);
                break;
            case 24:
                pq7Var.getNotificationCenter().k(j38.c3, new Object[0]);
                break;
            case 25:
                HashSet hashSet = pq7Var.c5;
                if (!hashSet.isEmpty()) {
                    TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        tLMethod_users_getRequirementsToContact.id.add(pq7Var.t1(pq7Var.a2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!tLMethod_users_getRequirementsToContact.id.isEmpty()) {
                        pq7Var.getConnectionsManager().sendRequest(tLMethod_users_getRequirementsToContact, new al7(pq7Var, arrayList, null == true ? 1 : 0));
                        break;
                    }
                }
                break;
            case 26:
                mv6 mv6Var = new mv6();
                HashSet hashSet2 = pq7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) mv6Var.f(((rgb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((rgb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        mv6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((rgb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < mv6Var.m(); i++) {
                    Pair pair3 = (Pair) mv6Var.n(i);
                    long j2 = mv6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLMethod_messages_reportMessagesDelivery tLMethod_messages_reportMessagesDelivery = new TLMethod_messages_reportMessagesDelivery();
                    tLMethod_messages_reportMessagesDelivery.peer = pq7Var.m1(j2);
                    tLMethod_messages_reportMessagesDelivery.id.addAll(hashSet3);
                    tLMethod_messages_reportMessagesDelivery.push = z;
                    pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_reportMessagesDelivery, null);
                }
                break;
            case 27:
                pq7Var.S = true;
                break;
            case 28:
                pq7Var.x2 = 0L;
                pq7Var.B2 = null;
                pq7Var.r2 = pq7Var.getConnectionsManager().getCurrentTime() + 3600;
                pq7.f1().edit().putLong("proxy_dialog", pq7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", pq7Var.r2).commit();
                break;
            default:
                pq7Var.getNotificationCenter().k(2, 4);
                break;
        }
    }
}

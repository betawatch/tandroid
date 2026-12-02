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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;

    public /* synthetic */ oc7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                es7.f(zg7Var.currentAccount).k(es7.Z2, new Object[0]);
                break;
            case 1:
                pf6.D0().j(zg7Var.currentAccount);
                break;
            case 2:
                g71 g71Var = zg7Var.w4;
                if (g71Var != null) {
                    g71Var.a(Boolean.TRUE);
                    zg7Var.w4 = null;
                    break;
                }
                break;
            case 3:
                zg7Var.getNotificationCenter().k(es7.N2, new Object[0]);
                break;
            case 4:
                g71 g71Var2 = zg7Var.w4;
                if (g71Var2 != null) {
                    g71Var2.a(Boolean.TRUE);
                    zg7Var.w4 = null;
                    break;
                }
                break;
            case 5:
                g71 g71Var3 = zg7Var.w4;
                if (g71Var3 != null) {
                    g71Var3.a(Boolean.FALSE);
                    zg7Var.w4 = null;
                    break;
                }
                break;
            case 6:
                zg7Var.o3();
                break;
            case 7:
                zg7 messagesController = zg7Var.getMessagesController();
                zg7Var.getNotificationCenter().a(messagesController, es7.U1);
                zg7Var.getNotificationCenter().a(messagesController, es7.V1);
                zg7Var.getNotificationCenter().a(messagesController, es7.W1);
                zg7Var.getNotificationCenter().a(messagesController, es7.Y1);
                zg7Var.getNotificationCenter().a(messagesController, es7.Z1);
                zg7Var.getNotificationCenter().a(messagesController, 21);
                zg7Var.getNotificationCenter().a(messagesController, 49);
                break;
            case 8:
                oc7 oc7Var = zg7Var.y4;
                ol.r(oc7Var);
                long currentTime = zg7Var.I3 - zg7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    ol.e3(oc7Var, currentTime);
                    break;
                }
                break;
            case 9:
                zg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                zg7Var.v5();
                break;
            case 10:
                zg7Var.getNotificationCenter().k(47, new Object[0]);
                zg7Var.getNotificationCenter().k(2, 2);
                zg7Var.getUserConfig().u(true);
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = zg7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                ygc userConfig = zg7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                if (zg7Var.l4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = c7d.a;
                    ol.d3(new hya((byte) 24));
                    break;
                }
                break;
            case 14:
                zg7Var.Z2(true);
                break;
            case 15:
                zg7Var.getNotificationsController().g(0);
                break;
            case 16:
                zg7Var.getNotificationsController().g(1);
                break;
            case 17:
                zg7Var.K(false);
                break;
            case 18:
                zg7Var.getNotificationsController().g(2);
                break;
            case 19:
                SharedPreferences sharedPreferences = zg7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                zg7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 20:
                zg7Var.q(null, null, null);
                break;
            case 21:
                zg7Var.getNotificationCenter().k(es7.R3, new Object[0]);
                break;
            case 22:
                zg7Var.getNotificationCenter().k(es7.E1, new Object[0]);
                break;
            case 23:
                zg7Var.getNotificationCenter().k(es7.a3, new Object[0]);
                break;
            case 24:
                HashSet hashSet = zg7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(zg7Var.q1(zg7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        zg7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new py3(zg7Var, arrayList, (byte) 28));
                        break;
                    }
                }
                break;
            case 25:
                am6 am6Var = new am6();
                HashSet hashSet2 = zg7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) am6Var.f(((v2b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((v2b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        am6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((v2b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < am6Var.m(); i++) {
                    Pair pair3 = (Pair) am6Var.n(i);
                    long j2 = am6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = zg7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll(hashSet3);
                    tL_reportMessagesDelivery.push = z;
                    zg7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                break;
            case 26:
                zg7Var.s2 = 0L;
                zg7Var.w2 = null;
                zg7Var.m2 = zg7Var.getConnectionsManager().getCurrentTime() + 3600;
                zg7.e1().edit().putLong("proxy_dialog", zg7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", zg7Var.m2).commit();
                break;
            case 27:
                zg7Var.getNotificationCenter().k(2, 4);
                break;
            case 28:
                zg7Var.getNotificationCenter().k(2, 64);
                break;
            default:
                TLRPC.Dialog dialog = zg7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = zg7Var.M0(Long.valueOf(-j3));
                        if (ne2.r0(M0) || M0.restricted) {
                            zg7Var.p4(zg7Var.q2);
                        }
                    } else {
                        zg7Var.p4(dialog);
                    }
                    zg7Var.q2 = null;
                    zg7Var.g5(null);
                    zg7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
        }
    }
}

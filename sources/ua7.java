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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;

    public /* synthetic */ ua7(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                lq7.f(ef7Var.currentAccount).k(lq7.Z2, new Object[0]);
                break;
            case 1:
                xd6.D0().j(ef7Var.currentAccount);
                break;
            case 2:
                j61 j61Var = ef7Var.w4;
                if (j61Var != null) {
                    j61Var.a(Boolean.TRUE);
                    ef7Var.w4 = null;
                    break;
                }
                break;
            case 3:
                ef7Var.getNotificationCenter().k(lq7.N2, new Object[0]);
                break;
            case 4:
                j61 j61Var2 = ef7Var.w4;
                if (j61Var2 != null) {
                    j61Var2.a(Boolean.TRUE);
                    ef7Var.w4 = null;
                    break;
                }
                break;
            case 5:
                j61 j61Var3 = ef7Var.w4;
                if (j61Var3 != null) {
                    j61Var3.a(Boolean.FALSE);
                    ef7Var.w4 = null;
                    break;
                }
                break;
            case 6:
                ef7Var.p3();
                break;
            case 7:
                ef7 messagesController = ef7Var.getMessagesController();
                ef7Var.getNotificationCenter().a(messagesController, lq7.U1);
                ef7Var.getNotificationCenter().a(messagesController, lq7.V1);
                ef7Var.getNotificationCenter().a(messagesController, lq7.W1);
                ef7Var.getNotificationCenter().a(messagesController, lq7.Y1);
                ef7Var.getNotificationCenter().a(messagesController, lq7.Z1);
                ef7Var.getNotificationCenter().a(messagesController, 21);
                ef7Var.getNotificationCenter().a(messagesController, 49);
                break;
            case 8:
                ua7 ua7Var = ef7Var.y4;
                hl.r(ua7Var);
                long currentTime = ef7Var.I3 - ef7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    hl.e3(ua7Var, currentTime);
                    break;
                }
                break;
            case 9:
                ef7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_19));
                ef7Var.w5();
                break;
            case 10:
                ef7Var.getNotificationCenter().k(47, new Object[0]);
                ef7Var.getNotificationCenter().k(2, 2);
                ef7Var.getUserConfig().u(true);
                break;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = ef7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                break;
            case 12:
                wec userConfig = ef7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    break;
                }
                break;
            case 13:
                if (ef7Var.l4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = z4d.a;
                    hl.d3(new jwa((byte) 24));
                    break;
                }
                break;
            case 14:
                ef7Var.a3(true);
                break;
            case 15:
                ef7Var.getNotificationsController().g(0);
                break;
            case 16:
                ef7Var.getNotificationsController().g(1);
                break;
            case 17:
                ef7Var.K(false);
                break;
            case 18:
                ef7Var.getNotificationsController().g(2);
                break;
            case 19:
                SharedPreferences sharedPreferences = ef7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ef7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                break;
            case 20:
                ef7Var.q(null, null, null);
                break;
            case 21:
                ef7Var.getNotificationCenter().k(lq7.R3, new Object[0]);
                break;
            case 22:
                ef7Var.getNotificationCenter().k(lq7.E1, new Object[0]);
                break;
            case 23:
                ef7Var.getNotificationCenter().k(lq7.a3, new Object[0]);
                break;
            case 24:
                HashSet hashSet = ef7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ef7Var.q1(ef7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ef7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new yw3(ef7Var, arrayList, (byte) 28));
                        break;
                    }
                }
                break;
            case 25:
                ik6 ik6Var = new ik6();
                HashSet hashSet2 = ef7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) ik6Var.f(((x0b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((x0b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        ik6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((x0b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < ik6Var.m(); i++) {
                    Pair pair3 = (Pair) ik6Var.n(i);
                    long j2 = ik6Var.j(i);
                    HashSet hashSet3 = (HashSet) pair3.first;
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ef7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll(hashSet3);
                    tL_reportMessagesDelivery.push = z;
                    ef7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                break;
            case 26:
                ef7Var.s2 = 0L;
                ef7Var.w2 = null;
                ef7Var.m2 = ef7Var.getConnectionsManager().getCurrentTime() + 3600;
                ef7.e1().edit().putLong("proxy_dialog", ef7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ef7Var.m2).commit();
                break;
            case 27:
                ef7Var.getNotificationCenter().k(2, 4);
                break;
            case 28:
                ef7Var.getNotificationCenter().k(2, 64);
                break;
            default:
                TLRPC.Dialog dialog = ef7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = ef7Var.M0(Long.valueOf(-j3));
                        if (gd2.r0(M0) || M0.restricted) {
                            ef7Var.q4(ef7Var.q2);
                        }
                    } else {
                        ef7Var.q4(dialog);
                    }
                    ef7Var.q2 = null;
                    ef7Var.h5(null);
                    ef7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
        }
    }
}

// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class mic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mic(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kvb y0;
        r3 = null;
        r3 = null;
        e57 e57Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                nic nicVar = (nic) this.c;
                boolean z = this.b;
                if (nicVar.b) {
                    synchronized (nicVar.a) {
                        try {
                            SharedPreferences.Editor edit = nicVar.j().edit();
                            if (nicVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", nic.t0);
                            }
                            edit.putBoolean("registeredForPush", nicVar.d);
                            edit.putInt("lastSendMessageId", nicVar.e);
                            edit.putInt("contactsSavedCount", nicVar.h);
                            edit.putInt("lastBroadcastId", nicVar.f);
                            edit.putInt("lastContactsSyncTime", nicVar.r);
                            edit.putInt("lastHintsSyncTime", nicVar.s);
                            edit.putBoolean("draftsLoaded", nicVar.w);
                            edit.putBoolean("unreadDialogsLoaded", nicVar.x);
                            edit.putInt("ratingLoadTime", nicVar.E);
                            edit.putInt("botRatingLoadTime", nicVar.F);
                            edit.putInt("botGuestRatingLoadTime", nicVar.G);
                            edit.putInt("webappRatingLoadTime", nicVar.H);
                            edit.putBoolean("contactsReimported", nicVar.I);
                            edit.putInt("loginTime", nicVar.Z);
                            edit.putBoolean("syncContacts", nicVar.V);
                            edit.putBoolean("showCallsTab", nicVar.X);
                            edit.putBoolean("suggestContacts", nicVar.W);
                            edit.putBoolean("hasSecureData", nicVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", nicVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", nicVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", nicVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", nicVar.J);
                            edit.putInt("sharingMyLocationUntil", nicVar.R);
                            edit.putInt("lastMyLocationShareTime", nicVar.S);
                            edit.putBoolean("filtersLoaded", nicVar.Q);
                            edit.putString("premiumGiftsStickerPack", nicVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", nicVar.g0);
                            edit.putString("genericAnimationsStickerPack", nicVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", nicVar.i0);
                            edit.putInt("6migrateOffsetId", nicVar.K);
                            if (nicVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", nicVar.L);
                                edit.putLong("6migrateOffsetUserId", nicVar.M);
                                edit.putLong("6migrateOffsetChatId", nicVar.N);
                                edit.putLong("6migrateOffsetChannelId", nicVar.O);
                                edit.putLong("6migrateOffsetAccess", nicVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = nicVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    nicVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            tla.x();
                            if (nicVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                nicVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (nicVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                nicVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z2 = this.b;
                b1Var.H2 = null;
                b1Var.F2 = z2;
                if (z2) {
                    b1Var.G2 = SystemClock.uptimeMillis();
                }
                b1Var.x2.setLoading(z2);
                return;
            case 2:
                s7 s7Var = (s7) this.c;
                boolean z3 = this.b;
                s7Var.M = null;
                if (s7Var.getParent() != null) {
                    s7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    s7Var.performHapticFeedback(0);
                }
                s7Var.U(null, null);
                s7Var.r0 = true;
                return;
            case 3:
                aj2 aj2Var = (aj2) this.c;
                boolean z4 = this.b;
                m40 m40Var = (m40) aj2Var.c;
                String str = wjc.a;
                t84 t84Var = ((o84) m40Var).a;
                if (t84Var.d0 != z4) {
                    t84Var.d0 = z4;
                    t84Var.m.e(23, new l84(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                es0 es0Var = (es0) this.c;
                boolean z5 = this.b;
                zma zmaVar = es0Var.a0;
                if (z5) {
                    new hs0(zmaVar.a, ag6.M0(2131746367, null), new jg2(zmaVar, r4)).show();
                    return;
                } else {
                    zmaVar.b(es0Var.a.E);
                    return;
                }
            case 5:
                vx0 vx0Var = (vx0) this.c;
                boolean z6 = this.b;
                tx0 tx0Var = vx0Var.F;
                nx0 nx0Var = vx0Var.E;
                if (nx0Var.getWebView() != null) {
                    nx0Var.getWebView().animate().cancel();
                    nx0Var.getWebView().animate().alpha(0.0f).start();
                }
                tx0Var.setLoadProgress(0.0f);
                tx0Var.setAlpha(1.0f);
                tx0Var.setVisibility(0);
                nx0Var.setBotUser(z6 ? null : kh7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J)));
                if (!z6) {
                    nx0Var.p(vx0Var.I, vx0Var.J);
                }
                rt7.f(nx0Var.N).d(new av0(nx0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                f11 f11Var = (f11) this.c;
                boolean z7 = this.b;
                w01 w01Var = f11Var.d;
                boolean z8 = !z7;
                w01Var.getClass();
                w01Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                l11.u((Context) this.c, ag6.M0(this.b ? 2131753014 : 2131748135, null));
                return;
            case 9:
                mu1 mu1Var = (mu1) this.c;
                boolean z9 = this.b;
                jmb jmbVar = mu1Var.b.s1;
                if (jmbVar == null || !z9) {
                    return;
                }
                jmbVar.setVisibility(8);
                return;
            case 10:
                da2 da2Var = (da2) this.c;
                if (this.b) {
                    ((ha2) da2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ua2 ua2Var = (ua2) this.c;
                ua2Var.x0.autotranslation = this.b;
                ua2Var.getMessagesController().b4(ua2Var.x0, false);
                return;
            case 12:
                eg2 eg2Var = (eg2) this.c;
                boolean z10 = this.b;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var == null || cg2Var.d == null || eg2Var.I) {
                    return;
                }
                eg2Var.J0(z10, true);
                if (eg2Var.B1 != null) {
                    eg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = eg2Var.E0() ? null : eg2Var.n1.g;
                    i14 i14Var = eg2Var.B1.a;
                    boolean z11 = i14Var.a;
                    zv1 zv1Var = eg2Var.n1;
                    if (z11) {
                        zv1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        zv1Var.q(i14Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (pl.Q1() && (y0 = eg2.y0(z10)) != null && y0 != lvb.I) {
                    eg2Var.Y1 = z10 != eg2Var.p1;
                    eg2Var.N0(y0);
                }
                if (cg2Var.d != null) {
                    while (b < cg2Var.d.size()) {
                        ((dg2) cg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    cg2Var.f();
                    return;
                }
                return;
            case 13:
                ((wq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                rl3 rl3Var = (rl3) this.c;
                rj.I(rl3Var.getParentActivity(), this.b ? rl3Var.getUserConfig().e() : -1L, new vk3(rl3Var), rl3Var.getResourceProvider());
                return;
            case 16:
                b14 b14Var = (b14) this.c;
                if (this.b) {
                    return;
                }
                b14Var.E.setVisibility(8);
                return;
            case 17:
                ze4 ze4Var = (ze4) this.c;
                boolean z12 = this.b;
                Iterator it = ze4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = ze4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            qg4 qg4Var = (qg4) ((Map.Entry) it2.next()).getValue();
                            if (qg4Var.m == 1) {
                                Utilities.d.b(new mic(b3, qg4Var, z12));
                                pl.e3(new mg4(qg4Var, b2));
                            }
                        }
                        return;
                    }
                    qg4 qg4Var2 = (qg4) ((Map.Entry) it.next()).getValue();
                    if (qg4Var2.m == 1) {
                        Utilities.d.b(new mic(b3, qg4Var2, z12));
                        pl.e3(new mg4(qg4Var2, b2));
                    }
                }
            case 18:
                qg4 qg4Var3 = (qg4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = qg4Var3.p;
                if (qg4Var3.i != z13) {
                    qg4Var3.i = z13;
                    if (e21.a) {
                        ef4.b("network changed to slow = " + qg4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(qg4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    qg4Var3.b();
                    qg4Var3.b = false;
                    qg4Var3.c = false;
                    qg4Var3.k = 0;
                    qg4Var3.r = 0;
                    qg4Var3.v = 0L;
                    qg4Var3.w = 0L;
                    qg4Var3.x = 0;
                    qg4Var3.y = null;
                    qg4Var3.z = null;
                    qg4Var3.A = null;
                    qg4Var3.K = 0;
                    Arrays.fill(qg4Var3.g, 0);
                    qg4Var3.N = 0;
                    qg4Var3.P = false;
                    qg4Var3.Q.clear();
                    qg4Var3.d++;
                    r4 = qg4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r4; i2++) {
                        qg4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                nh4 nh4Var = (nh4) this.c;
                nh4Var.c0(nh4Var.P, this.b);
                return;
            case 20:
                rq4 rq4Var = (rq4) this.c;
                rq4Var.U0(rq4Var.p2, this.b);
                return;
            case 21:
                yw4 yw4Var = (yw4) this.c;
                if (this.b) {
                    return;
                }
                yw4Var.J.setVisibility(8);
                return;
            case 22:
                xi5 xi5Var = (xi5) this.c;
                if (this.b) {
                    return;
                }
                xi5Var.r.setVisibility(8);
                return;
            case 23:
                ((je6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                gh6 gh6Var = (gh6) this.c;
                if (this.b) {
                    return;
                }
                gh6Var.b.setVisibility(8);
                return;
            case 25:
                uh6 uh6Var = (uh6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    uh6Var.L = Boolean.FALSE;
                }
                if (uh6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    uh6Var.p();
                    return;
                }
                try {
                    ((oo3) a.i()).getLastLocation(new nh6(uh6Var, b));
                    ((oo3) a.i()).requestLocationUpdates(uh6Var.O, uh6Var.r);
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
                    return;
                }
            case 26:
                dm6 dm6Var = (dm6) this.c;
                if (this.b) {
                    return;
                }
                dm6Var.X.setVisibility(8);
                return;
            case 27:
                n57 n57Var = (n57) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = n57Var.c;
                boolean isEmpty = TextUtils.isEmpty(n57Var.t);
                String str2 = n57Var.t;
                n57Var.w = true;
                n57Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) a10.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    e57Var = new e57(n57Var, r5 ? (byte) 1 : (byte) 0);
                }
                e57 e57Var2 = e57Var;
                if (isEmpty) {
                    pl.f3(e57Var2, 300L);
                }
                d57 d57Var = n57Var.i;
                long j = n57Var.j;
                LongSparseArray longSparseArray = n57Var.d;
                f57 f57Var = new f57(n57Var, isEmpty, e57Var2, str2, z16);
                d57Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = kh7.s1(d57Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = d57Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                n57Var.v = d57Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new qt0((pg0) d57Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) f57Var, (byte) 2));
                return;
            case 28:
                kh7 kh7Var = (kh7) this.c;
                boolean z17 = this.b;
                kh7Var.J0 = null;
                kh7Var.K0.clear();
                kh7Var.getNotificationCenter().k(rt7.P2, new Object[0]);
                if (z17) {
                    kh7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                j38 j38Var = (j38) this.c;
                if (this.b) {
                    return;
                }
                j38Var.R0.setVisibility(8);
                return;
        }
    }
}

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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class cjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cjc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        iwb y0;
        r3 = null;
        r3 = null;
        c67 c67Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                djc djcVar = (djc) this.c;
                boolean z = this.b;
                if (djcVar.b) {
                    synchronized (djcVar.a) {
                        try {
                            SharedPreferences.Editor edit = djcVar.j().edit();
                            if (djcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", djc.t0);
                            }
                            edit.putBoolean("registeredForPush", djcVar.d);
                            edit.putInt("lastSendMessageId", djcVar.e);
                            edit.putInt("contactsSavedCount", djcVar.h);
                            edit.putInt("lastBroadcastId", djcVar.f);
                            edit.putInt("lastContactsSyncTime", djcVar.r);
                            edit.putInt("lastHintsSyncTime", djcVar.s);
                            edit.putBoolean("draftsLoaded", djcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", djcVar.x);
                            edit.putInt("ratingLoadTime", djcVar.E);
                            edit.putInt("botRatingLoadTime", djcVar.F);
                            edit.putInt("botGuestRatingLoadTime", djcVar.G);
                            edit.putInt("webappRatingLoadTime", djcVar.H);
                            edit.putBoolean("contactsReimported", djcVar.I);
                            edit.putInt("loginTime", djcVar.Z);
                            edit.putBoolean("syncContacts", djcVar.V);
                            edit.putBoolean("showCallsTab", djcVar.X);
                            edit.putBoolean("suggestContacts", djcVar.W);
                            edit.putBoolean("hasSecureData", djcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", djcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", djcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", djcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", djcVar.J);
                            edit.putInt("sharingMyLocationUntil", djcVar.R);
                            edit.putInt("lastMyLocationShareTime", djcVar.S);
                            edit.putBoolean("filtersLoaded", djcVar.Q);
                            edit.putString("premiumGiftsStickerPack", djcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", djcVar.g0);
                            edit.putString("genericAnimationsStickerPack", djcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", djcVar.i0);
                            edit.putInt("6migrateOffsetId", djcVar.K);
                            if (djcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", djcVar.L);
                                edit.putLong("6migrateOffsetUserId", djcVar.M);
                                edit.putLong("6migrateOffsetChatId", djcVar.N);
                                edit.putLong("6migrateOffsetChannelId", djcVar.O);
                                edit.putLong("6migrateOffsetAccess", djcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = djcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    djcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            uma.x();
                            if (djcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                djcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (djcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                djcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            lf4.g(e, true);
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
                t7 t7Var = (t7) this.c;
                boolean z3 = this.b;
                t7Var.M = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.r0 = true;
                return;
            case 3:
                jj2 jj2Var = (jj2) this.c;
                boolean z4 = this.b;
                w40 w40Var = (w40) jj2Var.c;
                String str = nkc.a;
                a94 a94Var = ((v84) w40Var).a;
                if (a94Var.d0 != z4) {
                    a94Var.d0 = z4;
                    a94Var.m.e(23, new s84(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z5 = this.b;
                zna znaVar = ps0Var.a0;
                if (z5) {
                    new ss0(znaVar.a, jh6.M0(2131746351, null), new rg2(znaVar, r4)).show();
                    return;
                } else {
                    znaVar.b(ps0Var.a.E);
                    return;
                }
            case 5:
                fy0 fy0Var = (fy0) this.c;
                boolean z6 = this.b;
                dy0 dy0Var = fy0Var.F;
                xx0 xx0Var = fy0Var.E;
                if (xx0Var.getWebView() != null) {
                    xx0Var.getWebView().animate().cancel();
                    xx0Var.getWebView().animate().alpha(0.0f).start();
                }
                dy0Var.setLoadProgress(0.0f);
                dy0Var.setAlpha(1.0f);
                dy0Var.setVisibility(0);
                xx0Var.setBotUser(z6 ? null : li7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                if (!z6) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                ru7.f(xx0Var.N).d(new kv0(xx0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                p11 p11Var = (p11) this.c;
                boolean z7 = this.b;
                g11 g11Var = p11Var.d;
                boolean z8 = !z7;
                g11Var.getClass();
                g11Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                v11.u((Context) this.c, jh6.M0(this.b ? 2131753016 : 2131748119, null));
                return;
            case 9:
                su1 su1Var = (su1) this.c;
                boolean z9 = this.b;
                jnb jnbVar = su1Var.b.s1;
                if (jnbVar == null || !z9) {
                    return;
                }
                jnbVar.setVisibility(8);
                return;
            case 10:
                ka2 ka2Var = (ka2) this.c;
                if (this.b) {
                    ((oa2) ka2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                cb2 cb2Var = (cb2) this.c;
                cb2Var.x0.autotranslation = this.b;
                cb2Var.getMessagesController().b4(cb2Var.x0, false);
                return;
            case 12:
                mg2 mg2Var = (mg2) this.c;
                boolean z10 = this.b;
                kg2 kg2Var = mg2Var.m1;
                if (kg2Var == null || kg2Var.d == null || mg2Var.I) {
                    return;
                }
                mg2Var.J0(z10, true);
                if (mg2Var.B1 != null) {
                    mg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = mg2Var.E0() ? null : mg2Var.n1.g;
                    p14 p14Var = mg2Var.B1.a;
                    boolean z11 = p14Var.a;
                    fw1 fw1Var = mg2Var.n1;
                    if (z11) {
                        fw1Var.r(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        fw1Var.r(p14Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (am.R1() && (y0 = mg2.y0(z10)) != null && y0 != jwb.I) {
                    mg2Var.Y1 = z10 != mg2Var.p1;
                    mg2Var.N0(y0);
                }
                if (kg2Var.d != null) {
                    while (b < kg2Var.d.size()) {
                        ((lg2) kg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    kg2Var.f();
                    return;
                }
                return;
            case 13:
                ((er2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                am3 am3Var = (am3) this.c;
                ck.I(am3Var.getParentActivity(), this.b ? am3Var.getUserConfig().e() : -1L, new el3(am3Var), am3Var.getResourceProvider());
                return;
            case 16:
                i14 i14Var = (i14) this.c;
                if (this.b) {
                    return;
                }
                i14Var.E.setVisibility(8);
                return;
            case 17:
                gf4 gf4Var = (gf4) this.c;
                boolean z12 = this.b;
                Iterator it = gf4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = gf4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            xg4 xg4Var = (xg4) ((Map.Entry) it2.next()).getValue();
                            if (xg4Var.m == 1) {
                                Utilities.d.b(new cjc(b3, xg4Var, z12));
                                am.f3(new tg4(xg4Var, b2));
                            }
                        }
                        return;
                    }
                    xg4 xg4Var2 = (xg4) ((Map.Entry) it.next()).getValue();
                    if (xg4Var2.m == 1) {
                        Utilities.d.b(new cjc(b3, xg4Var2, z12));
                        am.f3(new tg4(xg4Var2, b2));
                    }
                }
            case 18:
                xg4 xg4Var3 = (xg4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = xg4Var3.p;
                if (xg4Var3.i != z13) {
                    xg4Var3.i = z13;
                    if (o21.a) {
                        lf4.b("network changed to slow = " + xg4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(xg4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    xg4Var3.b();
                    xg4Var3.b = false;
                    xg4Var3.c = false;
                    xg4Var3.k = 0;
                    xg4Var3.r = 0;
                    xg4Var3.v = 0L;
                    xg4Var3.w = 0L;
                    xg4Var3.x = 0;
                    xg4Var3.y = null;
                    xg4Var3.z = null;
                    xg4Var3.A = null;
                    xg4Var3.K = 0;
                    Arrays.fill(xg4Var3.g, 0);
                    xg4Var3.N = 0;
                    xg4Var3.P = false;
                    xg4Var3.Q.clear();
                    xg4Var3.d++;
                    r4 = xg4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r4; i2++) {
                        xg4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                uh4 uh4Var = (uh4) this.c;
                uh4Var.d0(uh4Var.P, this.b);
                return;
            case 20:
                xq4 xq4Var = (xq4) this.c;
                xq4Var.U0(xq4Var.p2, this.b);
                return;
            case 21:
                gx4 gx4Var = (gx4) this.c;
                if (this.b) {
                    return;
                }
                gx4Var.J.setVisibility(8);
                return;
            case 22:
                gk5 gk5Var = (gk5) this.c;
                if (this.b) {
                    return;
                }
                gk5Var.r.setVisibility(8);
                return;
            case 23:
                ((sf6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                pi6 pi6Var = (pi6) this.c;
                if (this.b) {
                    return;
                }
                pi6Var.b.setVisibility(8);
                return;
            case 25:
                dj6 dj6Var = (dj6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    dj6Var.L = Boolean.FALSE;
                }
                if (dj6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    dj6Var.p();
                    return;
                }
                try {
                    ((wo3) a.i()).getLastLocation(new wi6(dj6Var, b));
                    ((wo3) a.i()).requestLocationUpdates(dj6Var.O, dj6Var.r);
                    return;
                } catch (Throwable th) {
                    lf4.g(th, true);
                    return;
                }
            case 26:
                nn6 nn6Var = (nn6) this.c;
                if (this.b) {
                    return;
                }
                nn6Var.X.setVisibility(8);
                return;
            case 27:
                l67 l67Var = (l67) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = l67Var.c;
                boolean isEmpty = TextUtils.isEmpty(l67Var.t);
                String str2 = l67Var.t;
                l67Var.w = true;
                l67Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) j10.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    c67Var = new c67(l67Var, r5 ? (byte) 1 : (byte) 0);
                }
                c67 c67Var2 = c67Var;
                if (isEmpty) {
                    am.g3(c67Var2, 300L);
                }
                b67 b67Var = l67Var.i;
                long j = l67Var.j;
                LongSparseArray longSparseArray = l67Var.d;
                d67 d67Var = new d67(l67Var, isEmpty, c67Var2, str2, z16);
                b67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = li7.s1(b67Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = b67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                l67Var.v = b67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0((zg0) b67Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) d67Var, (byte) 2));
                return;
            case 28:
                li7 li7Var = (li7) this.c;
                boolean z17 = this.b;
                li7Var.J0 = null;
                li7Var.K0.clear();
                li7Var.getNotificationCenter().k(ru7.P2, new Object[0]);
                if (z17) {
                    li7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                m48 m48Var = (m48) this.c;
                if (this.b) {
                    return;
                }
                m48Var.x0.setVisibility(8);
                return;
        }
    }
}

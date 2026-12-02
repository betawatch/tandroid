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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cgc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        dtb y0;
        r4 = null;
        r4 = null;
        z37 z37Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                dgc dgcVar = (dgc) this.c;
                boolean z = this.b;
                if (dgcVar.b) {
                    synchronized (dgcVar.a) {
                        try {
                            SharedPreferences.Editor edit = dgcVar.j().edit();
                            if (dgcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", dgc.t0);
                            }
                            edit.putBoolean("registeredForPush", dgcVar.d);
                            edit.putInt("lastSendMessageId", dgcVar.e);
                            edit.putInt("contactsSavedCount", dgcVar.h);
                            edit.putInt("lastBroadcastId", dgcVar.f);
                            edit.putInt("lastContactsSyncTime", dgcVar.r);
                            edit.putInt("lastHintsSyncTime", dgcVar.s);
                            edit.putBoolean("draftsLoaded", dgcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", dgcVar.x);
                            edit.putInt("ratingLoadTime", dgcVar.E);
                            edit.putInt("botRatingLoadTime", dgcVar.F);
                            edit.putInt("botGuestRatingLoadTime", dgcVar.G);
                            edit.putInt("webappRatingLoadTime", dgcVar.H);
                            edit.putBoolean("contactsReimported", dgcVar.I);
                            edit.putInt("loginTime", dgcVar.Z);
                            edit.putBoolean("syncContacts", dgcVar.V);
                            edit.putBoolean("showCallsTab", dgcVar.X);
                            edit.putBoolean("suggestContacts", dgcVar.W);
                            edit.putBoolean("hasSecureData", dgcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", dgcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", dgcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", dgcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", dgcVar.J);
                            edit.putInt("sharingMyLocationUntil", dgcVar.R);
                            edit.putInt("lastMyLocationShareTime", dgcVar.S);
                            edit.putBoolean("filtersLoaded", dgcVar.Q);
                            edit.putString("premiumGiftsStickerPack", dgcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", dgcVar.g0);
                            edit.putString("genericAnimationsStickerPack", dgcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", dgcVar.i0);
                            edit.putInt("6migrateOffsetId", dgcVar.K);
                            if (dgcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", dgcVar.L);
                                edit.putLong("6migrateOffsetUserId", dgcVar.M);
                                edit.putLong("6migrateOffsetChatId", dgcVar.N);
                                edit.putLong("6migrateOffsetChannelId", dgcVar.O);
                                edit.putLong("6migrateOffsetAccess", dgcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = dgcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    dgcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            wja.x();
                            if (dgcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                dgcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (dgcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                dgcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            zd4.g(e, true);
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
                r7 r7Var = (r7) this.c;
                boolean z3 = this.b;
                r7Var.M = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.U(null, null);
                r7Var.r0 = true;
                return;
            case 3:
                ni2 ni2Var = (ni2) this.c;
                boolean z4 = this.b;
                y30 y30Var = (y30) ni2Var.c;
                String str = mhc.a;
                y74 y74Var = ((t74) y30Var).a;
                if (y74Var.d0 != z4) {
                    y74Var.d0 = z4;
                    y74Var.m.e(23, new q74(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                rr0 rr0Var = (rr0) this.c;
                boolean z5 = this.b;
                bla blaVar = rr0Var.a0;
                if (z5) {
                    new ur0(blaVar.a, ue6.M0(2131746407, null), new wf2(blaVar, r3)).show();
                    return;
                } else {
                    blaVar.b(rr0Var.a.E);
                    return;
                }
            case 5:
                ix0 ix0Var = (ix0) this.c;
                boolean z6 = this.b;
                gx0 gx0Var = ix0Var.F;
                ax0 ax0Var = ix0Var.E;
                if (ax0Var.getWebView() != null) {
                    ax0Var.getWebView().animate().cancel();
                    ax0Var.getWebView().animate().alpha(0.0f).start();
                }
                gx0Var.setLoadProgress(0.0f);
                gx0Var.setAlpha(1.0f);
                gx0Var.setVisibility(0);
                ax0Var.setBotUser(z6 ? null : fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J)));
                if (!z6) {
                    ax0Var.p(ix0Var.I, ix0Var.J);
                }
                or7.f(ax0Var.N).d(new nu0(ax0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                s01 s01Var = (s01) this.c;
                boolean z7 = this.b;
                j01 j01Var = s01Var.d;
                boolean z8 = !z7;
                j01Var.getClass();
                j01Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                y01.u((Context) this.c, ue6.M0(this.b ? 2131753014 : 2131748135, null));
                return;
            case 9:
                zt1 zt1Var = (zt1) this.c;
                boolean z9 = this.b;
                dkb dkbVar = zt1Var.b.s1;
                if (dkbVar == null || !z9) {
                    return;
                }
                dkbVar.setVisibility(8);
                return;
            case 10:
                q92 q92Var = (q92) this.c;
                if (this.b) {
                    ((u92) q92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ha2 ha2Var = (ha2) this.c;
                ha2Var.x0.autotranslation = this.b;
                ha2Var.getMessagesController().a4(ha2Var.x0, false);
                return;
            case 12:
                rf2 rf2Var = (rf2) this.c;
                boolean z10 = this.b;
                pf2 pf2Var = rf2Var.m1;
                if (pf2Var == null || pf2Var.d == null || rf2Var.I) {
                    return;
                }
                rf2Var.J0(z10, true);
                if (rf2Var.B1 != null) {
                    rf2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = rf2Var.E0() ? null : rf2Var.n1.g;
                    m04 m04Var = rf2Var.B1.a;
                    boolean z11 = m04Var.a;
                    mv1 mv1Var = rf2Var.n1;
                    if (z11) {
                        mv1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        mv1Var.q(m04Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (gl.P1() && (y0 = rf2.y0(z10)) != null && y0 != etb.I) {
                    rf2Var.Y1 = z10 != rf2Var.p1;
                    rf2Var.N0(y0);
                }
                if (pf2Var.d != null) {
                    while (b < pf2Var.d.size()) {
                        ((qf2) pf2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    pf2Var.f();
                    return;
                }
                return;
            case 13:
                ((iq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                yk3 yk3Var = (yk3) this.c;
                ij.I(yk3Var.getParentActivity(), this.b ? yk3Var.getUserConfig().e() : -1L, new ck3(yk3Var), yk3Var.getResourceProvider());
                return;
            case 16:
                f04 f04Var = (f04) this.c;
                if (this.b) {
                    return;
                }
                f04Var.E.setVisibility(8);
                return;
            case 17:
                ud4 ud4Var = (ud4) this.c;
                boolean z12 = this.b;
                Iterator it = ud4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = ud4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            kf4 kf4Var = (kf4) ((Map.Entry) it2.next()).getValue();
                            if (kf4Var.m == 1) {
                                Utilities.d.c(new cgc(b3, kf4Var, z12));
                                gl.d3(new gf4(kf4Var, b2));
                            }
                        }
                        return;
                    }
                    kf4 kf4Var2 = (kf4) ((Map.Entry) it.next()).getValue();
                    if (kf4Var2.m == 1) {
                        Utilities.d.c(new cgc(b3, kf4Var2, z12));
                        gl.d3(new gf4(kf4Var2, b2));
                    }
                }
            case 18:
                kf4 kf4Var3 = (kf4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = kf4Var3.p;
                if (kf4Var3.i != z13) {
                    kf4Var3.i = z13;
                    if (r11.a) {
                        zd4.b("network changed to slow = " + kf4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(kf4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    kf4Var3.b();
                    kf4Var3.b = false;
                    kf4Var3.c = false;
                    kf4Var3.k = 0;
                    kf4Var3.r = 0;
                    kf4Var3.v = 0L;
                    kf4Var3.w = 0L;
                    kf4Var3.x = 0;
                    kf4Var3.y = null;
                    kf4Var3.z = null;
                    kf4Var3.A = null;
                    kf4Var3.K = 0;
                    Arrays.fill(kf4Var3.g, 0);
                    kf4Var3.N = 0;
                    kf4Var3.P = false;
                    kf4Var3.Q.clear();
                    kf4Var3.d++;
                    r3 = kf4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        kf4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                hg4 hg4Var = (hg4) this.c;
                hg4Var.c0(hg4Var.P, this.b);
                return;
            case 20:
                op4 op4Var = (op4) this.c;
                op4Var.U0(op4Var.p2, this.b);
                return;
            case 21:
                uv4 uv4Var = (uv4) this.c;
                if (this.b) {
                    return;
                }
                uv4Var.J.setVisibility(8);
                return;
            case 22:
                th5 th5Var = (th5) this.c;
                if (this.b) {
                    return;
                }
                th5Var.r.setVisibility(8);
                return;
            case 23:
                ((dd6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                ag6 ag6Var = (ag6) this.c;
                if (this.b) {
                    return;
                }
                ag6Var.b.setVisibility(8);
                return;
            case 25:
                og6 og6Var = (og6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    og6Var.L = Boolean.FALSE;
                }
                if (og6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    og6Var.p();
                    return;
                }
                try {
                    ((un3) a.i()).getLastLocation(new hg6(og6Var, b));
                    ((un3) a.i()).requestLocationUpdates(og6Var.O, og6Var.r);
                    return;
                } catch (Throwable th) {
                    zd4.g(th, true);
                    return;
                }
            case 26:
                xk6 xk6Var = (xk6) this.c;
                if (this.b) {
                    return;
                }
                xk6Var.X.setVisibility(8);
                return;
            case 27:
                i47 i47Var = (i47) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = i47Var.c;
                boolean isEmpty = TextUtils.isEmpty(i47Var.t);
                String str2 = i47Var.t;
                i47Var.w = true;
                i47Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) m00.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    z37Var = new z37(i47Var, r5 ? (byte) 1 : (byte) 0);
                }
                z37 z37Var2 = z37Var;
                if (isEmpty) {
                    gl.e3(z37Var2, 300L);
                }
                y37 y37Var = i47Var.i;
                long j = i47Var.j;
                LongSparseArray longSparseArray = i47Var.d;
                a47 a47Var = new a47(i47Var, isEmpty, z37Var2, str2, z16);
                y37Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = fg7.s1(y37Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = y37Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                i47Var.v = y37Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new dt0((bg0) y37Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) a47Var, (byte) 2));
                return;
            default:
                fg7 fg7Var = (fg7) this.c;
                boolean z17 = this.b;
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(or7.N2, new Object[0]);
                if (z17) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

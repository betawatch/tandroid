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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class agc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ agc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        btb y0;
        r4 = null;
        r4 = null;
        a47 a47Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                bgc bgcVar = (bgc) this.c;
                boolean z = this.b;
                if (bgcVar.b) {
                    synchronized (bgcVar.a) {
                        try {
                            SharedPreferences.Editor edit = bgcVar.j().edit();
                            if (bgcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", bgc.t0);
                            }
                            edit.putBoolean("registeredForPush", bgcVar.d);
                            edit.putInt("lastSendMessageId", bgcVar.e);
                            edit.putInt("contactsSavedCount", bgcVar.h);
                            edit.putInt("lastBroadcastId", bgcVar.f);
                            edit.putInt("lastContactsSyncTime", bgcVar.r);
                            edit.putInt("lastHintsSyncTime", bgcVar.s);
                            edit.putBoolean("draftsLoaded", bgcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", bgcVar.x);
                            edit.putInt("ratingLoadTime", bgcVar.E);
                            edit.putInt("botRatingLoadTime", bgcVar.F);
                            edit.putInt("botGuestRatingLoadTime", bgcVar.G);
                            edit.putInt("webappRatingLoadTime", bgcVar.H);
                            edit.putBoolean("contactsReimported", bgcVar.I);
                            edit.putInt("loginTime", bgcVar.Z);
                            edit.putBoolean("syncContacts", bgcVar.V);
                            edit.putBoolean("showCallsTab", bgcVar.X);
                            edit.putBoolean("suggestContacts", bgcVar.W);
                            edit.putBoolean("hasSecureData", bgcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", bgcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", bgcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", bgcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", bgcVar.J);
                            edit.putInt("sharingMyLocationUntil", bgcVar.R);
                            edit.putInt("lastMyLocationShareTime", bgcVar.S);
                            edit.putBoolean("filtersLoaded", bgcVar.Q);
                            edit.putString("premiumGiftsStickerPack", bgcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", bgcVar.g0);
                            edit.putString("genericAnimationsStickerPack", bgcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", bgcVar.i0);
                            edit.putInt("6migrateOffsetId", bgcVar.K);
                            if (bgcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", bgcVar.L);
                                edit.putLong("6migrateOffsetUserId", bgcVar.M);
                                edit.putLong("6migrateOffsetChatId", bgcVar.N);
                                edit.putLong("6migrateOffsetChannelId", bgcVar.O);
                                edit.putLong("6migrateOffsetAccess", bgcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = bgcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    bgcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            vja.x();
                            if (bgcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                bgcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (bgcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                bgcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ae4.g(e, true);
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
                String str = jhc.a;
                z74 z74Var = ((u74) y30Var).a;
                if (z74Var.d0 != z4) {
                    z74Var.d0 = z4;
                    z74Var.m.e(23, new r74(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                rr0 rr0Var = (rr0) this.c;
                boolean z5 = this.b;
                ala alaVar = rr0Var.a0;
                if (z5) {
                    new ur0(alaVar.a, ve6.M0(2131746412, null), new wf2(alaVar, r3)).show();
                    return;
                } else {
                    alaVar.b(rr0Var.a.E);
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
                nr7.f(ax0Var.N).d(new nu0(ax0Var, r5 ? (byte) 1 : (byte) 0));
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
                y01.u((Context) this.c, ve6.M0(this.b ? 2131753014 : 2131748138, null));
                return;
            case 9:
                zt1 zt1Var = (zt1) this.c;
                boolean z9 = this.b;
                ckb ckbVar = zt1Var.b.s1;
                if (ckbVar == null || !z9) {
                    return;
                }
                ckbVar.setVisibility(8);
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
                    n04 n04Var = rf2Var.B1.a;
                    boolean z11 = n04Var.a;
                    mv1 mv1Var = rf2Var.n1;
                    if (z11) {
                        mv1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        mv1Var.q(n04Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (gl.P1() && (y0 = rf2.y0(z10)) != null && y0 != ctb.I) {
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
                g04 g04Var = (g04) this.c;
                if (this.b) {
                    return;
                }
                g04Var.E.setVisibility(8);
                return;
            case 17:
                vd4 vd4Var = (vd4) this.c;
                boolean z12 = this.b;
                Iterator it = vd4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = vd4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            lf4 lf4Var = (lf4) ((Map.Entry) it2.next()).getValue();
                            if (lf4Var.m == 1) {
                                Utilities.d.c(new agc(b3, lf4Var, z12));
                                gl.d3(new hf4(lf4Var, b2));
                            }
                        }
                        return;
                    }
                    lf4 lf4Var2 = (lf4) ((Map.Entry) it.next()).getValue();
                    if (lf4Var2.m == 1) {
                        Utilities.d.c(new agc(b3, lf4Var2, z12));
                        gl.d3(new hf4(lf4Var2, b2));
                    }
                }
            case 18:
                lf4 lf4Var3 = (lf4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = lf4Var3.p;
                if (lf4Var3.i != z13) {
                    lf4Var3.i = z13;
                    if (r11.a) {
                        ae4.b("network changed to slow = " + lf4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(lf4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    lf4Var3.b();
                    lf4Var3.b = false;
                    lf4Var3.c = false;
                    lf4Var3.k = 0;
                    lf4Var3.r = 0;
                    lf4Var3.v = 0L;
                    lf4Var3.w = 0L;
                    lf4Var3.x = 0;
                    lf4Var3.y = null;
                    lf4Var3.z = null;
                    lf4Var3.A = null;
                    lf4Var3.K = 0;
                    Arrays.fill(lf4Var3.g, 0);
                    lf4Var3.N = 0;
                    lf4Var3.P = false;
                    lf4Var3.Q.clear();
                    lf4Var3.d++;
                    r3 = lf4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        lf4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                ig4 ig4Var = (ig4) this.c;
                ig4Var.b0(ig4Var.P, this.b);
                return;
            case 20:
                pp4 pp4Var = (pp4) this.c;
                pp4Var.U0(pp4Var.p2, this.b);
                return;
            case 21:
                vv4 vv4Var = (vv4) this.c;
                if (this.b) {
                    return;
                }
                vv4Var.J.setVisibility(8);
                return;
            case 22:
                uh5 uh5Var = (uh5) this.c;
                if (this.b) {
                    return;
                }
                uh5Var.r.setVisibility(8);
                return;
            case 23:
                ((ed6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                bg6 bg6Var = (bg6) this.c;
                if (this.b) {
                    return;
                }
                bg6Var.b.setVisibility(8);
                return;
            case 25:
                pg6 pg6Var = (pg6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    pg6Var.L = Boolean.FALSE;
                }
                if (pg6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    pg6Var.p();
                    return;
                }
                try {
                    ((vn3) a.i()).getLastLocation(new ig6(pg6Var, b));
                    ((vn3) a.i()).requestLocationUpdates(pg6Var.O, pg6Var.r);
                    return;
                } catch (Throwable th) {
                    ae4.g(th, true);
                    return;
                }
            case 26:
                yk6 yk6Var = (yk6) this.c;
                if (this.b) {
                    return;
                }
                yk6Var.X.setVisibility(8);
                return;
            case 27:
                j47 j47Var = (j47) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = j47Var.c;
                boolean isEmpty = TextUtils.isEmpty(j47Var.t);
                String str2 = j47Var.t;
                j47Var.w = true;
                j47Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) m00.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    a47Var = new a47(j47Var, r5 ? (byte) 1 : (byte) 0);
                }
                a47 a47Var2 = a47Var;
                if (isEmpty) {
                    gl.e3(a47Var2, 300L);
                }
                z37 z37Var = j47Var.i;
                long j = j47Var.j;
                LongSparseArray longSparseArray = j47Var.d;
                b47 b47Var = new b47(j47Var, isEmpty, a47Var2, str2, z16);
                z37Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = fg7.s1(z37Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = z37Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                j47Var.v = z37Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new dt0((bg0) z37Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) b47Var, (byte) 2));
                return;
            default:
                fg7 fg7Var = (fg7) this.c;
                boolean z17 = this.b;
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(nr7.N2, new Object[0]);
                if (z17) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

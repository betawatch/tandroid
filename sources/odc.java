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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class odc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ odc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        oqb E0;
        r4 = null;
        r4 = null;
        z17 z17Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                pdc pdcVar = (pdc) this.c;
                boolean z = this.b;
                if (pdcVar.b) {
                    synchronized (pdcVar.a) {
                        try {
                            SharedPreferences.Editor edit = pdcVar.j().edit();
                            if (pdcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", pdc.t0);
                            }
                            edit.putBoolean("registeredForPush", pdcVar.d);
                            edit.putInt("lastSendMessageId", pdcVar.e);
                            edit.putInt("contactsSavedCount", pdcVar.h);
                            edit.putInt("lastBroadcastId", pdcVar.f);
                            edit.putInt("lastContactsSyncTime", pdcVar.r);
                            edit.putInt("lastHintsSyncTime", pdcVar.s);
                            edit.putBoolean("draftsLoaded", pdcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", pdcVar.x);
                            edit.putInt("ratingLoadTime", pdcVar.E);
                            edit.putInt("botRatingLoadTime", pdcVar.F);
                            edit.putInt("botGuestRatingLoadTime", pdcVar.G);
                            edit.putInt("webappRatingLoadTime", pdcVar.H);
                            edit.putBoolean("contactsReimported", pdcVar.I);
                            edit.putInt("loginTime", pdcVar.Z);
                            edit.putBoolean("syncContacts", pdcVar.V);
                            edit.putBoolean("showCallsTab", pdcVar.X);
                            edit.putBoolean("suggestContacts", pdcVar.W);
                            edit.putBoolean("hasSecureData", pdcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", pdcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", pdcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", pdcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", pdcVar.J);
                            edit.putInt("sharingMyLocationUntil", pdcVar.R);
                            edit.putInt("lastMyLocationShareTime", pdcVar.S);
                            edit.putBoolean("filtersLoaded", pdcVar.Q);
                            edit.putString("premiumGiftsStickerPack", pdcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", pdcVar.g0);
                            edit.putString("genericAnimationsStickerPack", pdcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", pdcVar.i0);
                            edit.putInt("6migrateOffsetId", pdcVar.K);
                            if (pdcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", pdcVar.L);
                                edit.putLong("6migrateOffsetUserId", pdcVar.M);
                                edit.putLong("6migrateOffsetChatId", pdcVar.N);
                                edit.putLong("6migrateOffsetChannelId", pdcVar.O);
                                edit.putLong("6migrateOffsetAccess", pdcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = pdcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    pdcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            kha.x();
                            if (pdcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                pdcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (pdcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                pdcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z2 = this.b;
                b1Var.L2 = null;
                b1Var.J2 = z2;
                if (z2) {
                    b1Var.K2 = SystemClock.uptimeMillis();
                }
                b1Var.B2.setLoading(z2);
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
                th2 th2Var = (th2) this.c;
                boolean z4 = this.b;
                o30 o30Var = (o30) th2Var.c;
                String str = xec.a;
                b74 b74Var = ((w64) o30Var).a;
                if (b74Var.d0 != z4) {
                    b74Var.d0 = z4;
                    b74Var.m.e(23, new t64(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                gr0 gr0Var = (gr0) this.c;
                boolean z5 = this.b;
                oia oiaVar = gr0Var.a0;
                if (z5) {
                    new jr0(oiaVar.a, sc6.M0(2131746412, null), new cf2(oiaVar, r3)).show();
                    return;
                } else {
                    oiaVar.b(gr0Var.a.E);
                    return;
                }
            case 5:
                xw0 xw0Var = (xw0) this.c;
                boolean z6 = this.b;
                vw0 vw0Var = xw0Var.F;
                pw0 pw0Var = xw0Var.E;
                if (pw0Var.getWebView() != null) {
                    pw0Var.getWebView().animate().cancel();
                    pw0Var.getWebView().animate().alpha(0.0f).start();
                }
                vw0Var.setLoadProgress(0.0f);
                vw0Var.setAlpha(1.0f);
                vw0Var.setVisibility(0);
                pw0Var.setBotUser(z6 ? null : ce7.s1(xw0Var.I).X1(Long.valueOf(xw0Var.J)));
                if (!z6) {
                    pw0Var.p(xw0Var.I, xw0Var.J);
                }
                ep7.f(pw0Var.N).d(new bu0(pw0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                h01 h01Var = (h01) this.c;
                boolean z7 = this.b;
                yz0 yz0Var = h01Var.d;
                boolean z8 = !z7;
                yz0Var.getClass();
                yz0Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                n01.u((Context) this.c, sc6.M0(this.b ? 2131753014 : 2131748138, null));
                return;
            case 9:
                nt1 nt1Var = (nt1) this.c;
                boolean z9 = this.b;
                qhb qhbVar = nt1Var.b.s1;
                if (qhbVar == null || !z9) {
                    return;
                }
                qhbVar.setVisibility(8);
                return;
            case 10:
                v82 v82Var = (v82) this.c;
                if (this.b) {
                    ((z82) v82Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                m92 m92Var = (m92) this.c;
                m92Var.x0.autotranslation = this.b;
                m92Var.getMessagesController().a4(m92Var.x0, false);
                return;
            case 12:
                xe2 xe2Var = (xe2) this.c;
                boolean z10 = this.b;
                ve2 ve2Var = xe2Var.q1;
                if (ve2Var == null || ve2Var.d == null || xe2Var.J) {
                    return;
                }
                xe2Var.P0(z10, true);
                if (xe2Var.F1 != null) {
                    xe2Var.I1 = true;
                    TLRPC.WallPaper wallPaper = xe2Var.K0() ? null : xe2Var.r1.g;
                    nz3 nz3Var = xe2Var.F1.a;
                    boolean z11 = nz3Var.a;
                    av1 av1Var = xe2Var.r1;
                    if (z11) {
                        av1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        av1Var.q(nz3Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (gl.P1() && (E0 = xe2.E0(z10)) != null && E0 != pqb.I) {
                    xe2Var.c2 = z10 != xe2Var.t1;
                    xe2Var.T0(E0);
                }
                if (ve2Var.d != null) {
                    while (b < ve2Var.d.size()) {
                        ((we2) ve2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    ve2Var.f();
                    return;
                }
                return;
            case 13:
                ((op2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                dk3 dk3Var = (dk3) this.c;
                ij.J(dk3Var.getParentActivity(), this.b ? dk3Var.getUserConfig().e() : -1L, new gj3(dk3Var), dk3Var.getResourceProvider());
                return;
            case 16:
                gz3 gz3Var = (gz3) this.c;
                if (this.b) {
                    return;
                }
                gz3Var.E.setVisibility(8);
                return;
            case 17:
                tc4 tc4Var = (tc4) this.c;
                boolean z12 = this.b;
                Iterator it = tc4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = tc4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            je4 je4Var = (je4) ((Map.Entry) it2.next()).getValue();
                            if (je4Var.m == 1) {
                                Utilities.d.c(new odc(b3, je4Var, z12));
                                gl.d3(new fe4(je4Var, b2));
                            }
                        }
                        return;
                    }
                    je4 je4Var2 = (je4) ((Map.Entry) it.next()).getValue();
                    if (je4Var2.m == 1) {
                        Utilities.d.c(new odc(b3, je4Var2, z12));
                        gl.d3(new fe4(je4Var2, b2));
                    }
                }
            case 18:
                je4 je4Var3 = (je4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = je4Var3.p;
                if (je4Var3.i != z13) {
                    je4Var3.i = z13;
                    if (g11.a) {
                        yc4.b("network changed to slow = " + je4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(je4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    je4Var3.b();
                    je4Var3.b = false;
                    je4Var3.c = false;
                    je4Var3.k = 0;
                    je4Var3.r = 0;
                    je4Var3.v = 0L;
                    je4Var3.w = 0L;
                    je4Var3.x = 0;
                    je4Var3.y = null;
                    je4Var3.z = null;
                    je4Var3.A = null;
                    je4Var3.K = 0;
                    Arrays.fill(je4Var3.g, 0);
                    je4Var3.N = 0;
                    je4Var3.P = false;
                    je4Var3.Q.clear();
                    je4Var3.d++;
                    r3 = je4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        je4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                gf4 gf4Var = (gf4) this.c;
                gf4Var.a0(gf4Var.P, this.b);
                return;
            case 20:
                no4 no4Var = (no4) this.c;
                no4Var.a1(no4Var.t2, this.b);
                return;
            case 21:
                pu4 pu4Var = (pu4) this.c;
                if (this.b) {
                    return;
                }
                pu4Var.J.setVisibility(8);
                return;
            case 22:
                sf5 sf5Var = (sf5) this.c;
                if (this.b) {
                    return;
                }
                sf5Var.r.setVisibility(8);
                return;
            case 23:
                ((bb6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                yd6 yd6Var = (yd6) this.c;
                if (this.b) {
                    return;
                }
                yd6Var.b.setVisibility(8);
                return;
            case 25:
                me6 me6Var = (me6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    me6Var.L = Boolean.FALSE;
                }
                if (me6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    me6Var.p();
                    return;
                }
                try {
                    ((zm3) a.i()).getLastLocation(new fe6(me6Var, b));
                    ((zm3) a.i()).requestLocationUpdates(me6Var.O, me6Var.r);
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 26:
                vi6 vi6Var = (vi6) this.c;
                if (this.b) {
                    return;
                }
                vi6Var.X.setVisibility(8);
                return;
            case 27:
                i27 i27Var = (i27) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = i27Var.c;
                boolean isEmpty = TextUtils.isEmpty(i27Var.t);
                String str2 = i27Var.t;
                i27Var.w = true;
                i27Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) b00.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    z17Var = new z17(i27Var, r5 ? (byte) 1 : (byte) 0);
                }
                z17 z17Var2 = z17Var;
                if (isEmpty) {
                    gl.e3(z17Var2, 300L);
                }
                y17 y17Var = i27Var.i;
                long j = i27Var.j;
                LongSparseArray longSparseArray = i27Var.d;
                a27 a27Var = new a27(i27Var, isEmpty, z17Var2, str2, z16);
                y17Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ce7.s1(y17Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = y17Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                i27Var.v = y17Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new rs0((rf0) y17Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) a27Var, (byte) 2));
                return;
            default:
                ce7 ce7Var = (ce7) this.c;
                boolean z17 = this.b;
                ce7Var.H0 = null;
                ce7Var.I0.clear();
                ce7Var.getNotificationCenter().k(ep7.O2, new Object[0]);
                if (z17) {
                    ce7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

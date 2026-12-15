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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class elc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ elc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        dyb y0;
        r3 = null;
        r3 = null;
        b77 b77Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                glc glcVar = (glc) this.c;
                boolean z = this.b;
                if (glcVar.b) {
                    synchronized (glcVar.a) {
                        try {
                            SharedPreferences.Editor edit = glcVar.j().edit();
                            if (glcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", glc.t0);
                            }
                            edit.putBoolean("registeredForPush", glcVar.d);
                            edit.putInt("lastSendMessageId", glcVar.e);
                            edit.putInt("contactsSavedCount", glcVar.h);
                            edit.putInt("lastBroadcastId", glcVar.f);
                            edit.putInt("lastContactsSyncTime", glcVar.r);
                            edit.putInt("lastHintsSyncTime", glcVar.s);
                            edit.putBoolean("draftsLoaded", glcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", glcVar.x);
                            edit.putInt("ratingLoadTime", glcVar.E);
                            edit.putInt("botRatingLoadTime", glcVar.F);
                            edit.putInt("botGuestRatingLoadTime", glcVar.G);
                            edit.putInt("webappRatingLoadTime", glcVar.H);
                            edit.putBoolean("contactsReimported", glcVar.I);
                            edit.putInt("loginTime", glcVar.Z);
                            edit.putBoolean("syncContacts", glcVar.V);
                            edit.putBoolean("showCallsTab", glcVar.X);
                            edit.putBoolean("suggestContacts", glcVar.W);
                            edit.putBoolean("hasSecureData", glcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", glcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", glcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", glcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", glcVar.J);
                            edit.putInt("sharingMyLocationUntil", glcVar.R);
                            edit.putInt("lastMyLocationShareTime", glcVar.S);
                            edit.putBoolean("filtersLoaded", glcVar.Q);
                            edit.putString("premiumGiftsStickerPack", glcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", glcVar.g0);
                            edit.putString("genericAnimationsStickerPack", glcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", glcVar.i0);
                            edit.putInt("6migrateOffsetId", glcVar.K);
                            if (glcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", glcVar.L);
                                edit.putLong("6migrateOffsetUserId", glcVar.M);
                                edit.putLong("6migrateOffsetChatId", glcVar.N);
                                edit.putLong("6migrateOffsetChannelId", glcVar.O);
                                edit.putLong("6migrateOffsetAccess", glcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = glcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    glcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            hoa.x();
                            if (glcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                glcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (glcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                glcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            cg4.g(e, true);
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
                vj2 vj2Var = (vj2) this.c;
                boolean z4 = this.b;
                x40 x40Var = (x40) vj2Var.c;
                String str = pmc.a;
                r94 r94Var = ((m94) x40Var).a;
                if (r94Var.d0 != z4) {
                    r94Var.d0 = z4;
                    r94Var.m.e(23, new j94(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z5 = this.b;
                lpa lpaVar = ps0Var.a0;
                if (z5) {
                    new ss0(lpaVar.a, ii6.M0(2131746335, null), new ah2(lpaVar, r4)).show();
                    return;
                } else {
                    lpaVar.b(ps0Var.a.E);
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
                xx0Var.setBotUser(z6 ? null : mj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                if (!z6) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                sv7.f(xx0Var.N).d(new kv0(xx0Var, r5 ? (byte) 1 : (byte) 0));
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
                v11.u((Context) this.c, ii6.M0(this.b ? 2131753016 : 2131748103, null));
                return;
            case 9:
                ru1 ru1Var = (ru1) this.c;
                boolean z9 = this.b;
                fpb fpbVar = ru1Var.b.s1;
                if (fpbVar == null || !z9) {
                    return;
                }
                fpbVar.setVisibility(8);
                return;
            case 10:
                na2 na2Var = (na2) this.c;
                if (this.b) {
                    ((ra2) na2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                fb2 fb2Var = (fb2) this.c;
                fb2Var.x0.autotranslation = this.b;
                fb2Var.getMessagesController().b4(fb2Var.x0, false);
                return;
            case 12:
                vg2 vg2Var = (vg2) this.c;
                boolean z10 = this.b;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var == null || tg2Var.d == null || vg2Var.I) {
                    return;
                }
                vg2Var.J0(z10, true);
                if (vg2Var.B1 != null) {
                    vg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = vg2Var.E0() ? null : vg2Var.n1.g;
                    f24 f24Var = vg2Var.B1.a;
                    boolean z11 = f24Var.a;
                    ew1 ew1Var = vg2Var.n1;
                    if (z11) {
                        ew1Var.r(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        ew1Var.r(f24Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (bm.R1() && (y0 = vg2.y0(z10)) != null && y0 != eyb.I) {
                    vg2Var.Y1 = z10 != vg2Var.p1;
                    vg2Var.N0(y0);
                }
                if (tg2Var.d != null) {
                    while (b < tg2Var.d.size()) {
                        ((ug2) tg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    tg2Var.f();
                    return;
                }
                return;
            case 13:
                ((qr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                om3 om3Var = (om3) this.c;
                dk.I(om3Var.getParentActivity(), this.b ? om3Var.getUserConfig().e() : -1L, new sl3(om3Var), om3Var.getResourceProvider());
                return;
            case 16:
                y14 y14Var = (y14) this.c;
                if (this.b) {
                    return;
                }
                y14Var.E.setVisibility(8);
                return;
            case 17:
                xf4 xf4Var = (xf4) this.c;
                boolean z12 = this.b;
                Iterator it = xf4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = xf4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            oh4 oh4Var = (oh4) ((Map.Entry) it2.next()).getValue();
                            if (oh4Var.m == 1) {
                                Utilities.d.b(new elc(b3, oh4Var, z12));
                                bm.f3(new kh4(oh4Var, b2));
                            }
                        }
                        return;
                    }
                    oh4 oh4Var2 = (oh4) ((Map.Entry) it.next()).getValue();
                    if (oh4Var2.m == 1) {
                        Utilities.d.b(new elc(b3, oh4Var2, z12));
                        bm.f3(new kh4(oh4Var2, b2));
                    }
                }
            case 18:
                oh4 oh4Var3 = (oh4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = oh4Var3.p;
                if (oh4Var3.i != z13) {
                    oh4Var3.i = z13;
                    if (o21.a) {
                        cg4.b("network changed to slow = " + oh4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(oh4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    oh4Var3.b();
                    oh4Var3.b = false;
                    oh4Var3.c = false;
                    oh4Var3.k = 0;
                    oh4Var3.r = 0;
                    oh4Var3.v = 0L;
                    oh4Var3.w = 0L;
                    oh4Var3.x = 0;
                    oh4Var3.y = null;
                    oh4Var3.z = null;
                    oh4Var3.A = null;
                    oh4Var3.K = 0;
                    Arrays.fill(oh4Var3.g, 0);
                    oh4Var3.N = 0;
                    oh4Var3.P = false;
                    oh4Var3.Q.clear();
                    oh4Var3.d++;
                    r4 = oh4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r4; i2++) {
                        oh4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                ki4 ki4Var = (ki4) this.c;
                ki4Var.d0(ki4Var.P, this.b);
                return;
            case 20:
                nr4 nr4Var = (nr4) this.c;
                nr4Var.U0(nr4Var.p2, this.b);
                return;
            case 21:
                xx4 xx4Var = (xx4) this.c;
                if (this.b) {
                    return;
                }
                xx4Var.J.setVisibility(8);
                return;
            case 22:
                el5 el5Var = (el5) this.c;
                if (this.b) {
                    return;
                }
                el5Var.r.setVisibility(8);
                return;
            case 23:
                ((rg6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                oj6 oj6Var = (oj6) this.c;
                if (this.b) {
                    return;
                }
                oj6Var.b.setVisibility(8);
                return;
            case 25:
                ck6 ck6Var = (ck6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    ck6Var.L = Boolean.FALSE;
                }
                if (ck6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    ck6Var.p();
                    return;
                }
                try {
                    ((lp3) a.i()).getLastLocation(new vj6(ck6Var, b));
                    ((lp3) a.i()).requestLocationUpdates(ck6Var.O, ck6Var.r);
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 26:
                lo6 lo6Var = (lo6) this.c;
                if (this.b) {
                    return;
                }
                lo6Var.X.setVisibility(8);
                return;
            case 27:
                k77 k77Var = (k77) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = k77Var.c;
                boolean isEmpty = TextUtils.isEmpty(k77Var.t);
                String str2 = k77Var.t;
                k77Var.w = true;
                k77Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) o40.h(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    b77Var = new b77(k77Var, r5 ? (byte) 1 : (byte) 0);
                }
                b77 b77Var2 = b77Var;
                if (isEmpty) {
                    bm.g3(b77Var2, 300L);
                }
                a77 a77Var = k77Var.i;
                long j = k77Var.j;
                LongSparseArray longSparseArray = k77Var.d;
                c77 c77Var = new c77(k77Var, isEmpty, b77Var2, str2, z16);
                a77Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = mj7.s1(a77Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = a77Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                k77Var.v = a77Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0((zg0) a77Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) c77Var, (byte) 2));
                return;
            case 28:
                mj7 mj7Var = (mj7) this.c;
                boolean z17 = this.b;
                mj7Var.J0 = null;
                mj7Var.K0.clear();
                mj7Var.getNotificationCenter().k(sv7.P2, new Object[0]);
                if (z17) {
                    mj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                s58 s58Var = (s58) this.c;
                if (this.b) {
                    return;
                }
                s58Var.y0.setVisibility(8);
                return;
        }
    }
}

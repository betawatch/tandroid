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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a6f(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zie z0;
        r2 = null;
        r2 = null;
        b77 b77Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                b6f b6fVar = (b6f) this.c;
                boolean z = this.b;
                if (b6fVar.b) {
                    synchronized (b6fVar.a) {
                        try {
                            SharedPreferences.Editor edit = b6fVar.j().edit();
                            if (b6fVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", b6f.w0);
                            }
                            edit.putBoolean("registeredForPush", b6fVar.d);
                            edit.putInt("lastSendMessageId", b6fVar.e);
                            edit.putInt("contactsSavedCount", b6fVar.h);
                            edit.putInt("lastBroadcastId", b6fVar.f);
                            edit.putInt("lastContactsSyncTime", b6fVar.r);
                            edit.putInt("lastHintsSyncTime", b6fVar.s);
                            edit.putBoolean("draftsLoaded", b6fVar.w);
                            edit.putBoolean("unreadDialogsLoaded", b6fVar.x);
                            edit.putInt("ratingLoadTime", b6fVar.H);
                            edit.putInt("botRatingLoadTime", b6fVar.I);
                            edit.putInt("botGuestRatingLoadTime", b6fVar.J);
                            edit.putInt("webappRatingLoadTime", b6fVar.K);
                            edit.putBoolean("contactsReimported", b6fVar.L);
                            edit.putInt("loginTime", b6fVar.c0);
                            edit.putBoolean("syncContacts", b6fVar.Y);
                            edit.putBoolean("showCallsTab", b6fVar.a0);
                            edit.putBoolean("suggestContacts", b6fVar.Z);
                            edit.putBoolean("hasSecureData", b6fVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", b6fVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", b6fVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", b6fVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", b6fVar.M);
                            edit.putInt("sharingMyLocationUntil", b6fVar.U);
                            edit.putInt("lastMyLocationShareTime", b6fVar.V);
                            edit.putBoolean("filtersLoaded", b6fVar.T);
                            edit.putString("premiumGiftsStickerPack", b6fVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", b6fVar.j0);
                            edit.putString("genericAnimationsStickerPack", b6fVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", b6fVar.l0);
                            edit.putInt("6migrateOffsetId", b6fVar.N);
                            if (b6fVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", b6fVar.O);
                                edit.putLong("6migrateOffsetUserId", b6fVar.P);
                                edit.putLong("6migrateOffsetChatId", b6fVar.Q);
                                edit.putLong("6migrateOffsetChannelId", b6fVar.R);
                                edit.putLong("6migrateOffsetAccess", b6fVar.S);
                            }
                            o9d o9dVar = b6fVar.d0;
                            if (o9dVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(o9dVar.getObjectSize());
                                    b6fVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            fna.z();
                            if (b6fVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                b6fVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (b6fVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                b6fVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z2 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z2;
                if (z2) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z2);
                return;
            case 2:
                r7 r7Var = (r7) this.c;
                boolean z3 = this.b;
                r7Var.P = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.U(null, null);
                r7Var.u0 = true;
                return;
            case 3:
                v37 v37Var = (v37) this.c;
                boolean z4 = this.b;
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ea4 ea4Var = ((y94) q50Var).a;
                if (ea4Var.d0 != z4) {
                    ea4Var.d0 = z4;
                    ea4Var.m.e(23, new v94(r4 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                bt0 bt0Var = (bt0) this.c;
                boolean z5 = this.b;
                koa koaVar = bt0Var.J;
                if (z5) {
                    new et0(koaVar.a, ki6.M0(2131746257, null), new mg2(koaVar, (byte) 7)).show();
                    return;
                } else {
                    koaVar.b(bt0Var.a.E);
                    return;
                }
            case 5:
                ny0 ny0Var = (ny0) this.c;
                boolean z6 = this.b;
                ly0 ly0Var = ny0Var.I;
                fy0 fy0Var = ny0Var.H;
                if (fy0Var.getWebView() != null) {
                    fy0Var.getWebView().animate().cancel();
                    fy0Var.getWebView().animate().alpha(0.0f).start();
                }
                ly0Var.setLoadProgress(0.0f);
                ly0Var.setAlpha(1.0f);
                ly0Var.setVisibility(0);
                fy0Var.setBotUser(z6 ? null : gj7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M)));
                if (!z6) {
                    fy0Var.p(ny0Var.L, ny0Var.M);
                }
                yv7.f(fy0Var.Q).d(new sv0(fy0Var, r4 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                x11 x11Var = (x11) this.c;
                boolean z7 = this.b;
                o11 o11Var = x11Var.d;
                boolean z8 = !z7;
                o11Var.getClass();
                o11Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                e21.u((Context) this.c, ki6.M0(this.b ? 2131752984 : 2131748026, null));
                return;
            case 9:
                mu1 mu1Var = (mu1) this.c;
                boolean z9 = this.b;
                enb enbVar = mu1Var.b.w1;
                if (enbVar == null || !z9) {
                    return;
                }
                enbVar.setVisibility(8);
                return;
            case 10:
                ha2 ha2Var = (ha2) this.c;
                if (this.b) {
                    ((la2) ha2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ab2 ab2Var = (ab2) this.c;
                ab2Var.B0.autotranslation = this.b;
                ab2Var.getMessagesController().h4(ab2Var.B0, false);
                return;
            case 12:
                hg2 hg2Var = (hg2) this.c;
                boolean z10 = this.b;
                fg2 fg2Var = hg2Var.p1;
                if (fg2Var == null || fg2Var.d == null || hg2Var.L) {
                    return;
                }
                hg2Var.K0(z10, true);
                if (hg2Var.E1 != null) {
                    hg2Var.H1 = true;
                    s1d s1dVar = hg2Var.F0() ? null : hg2Var.q1.g;
                    x24 x24Var = hg2Var.E1.a;
                    boolean z11 = x24Var.a;
                    wv1 wv1Var = hg2Var.q1;
                    if (z11) {
                        wv1Var.s(null, s1dVar, false, Boolean.valueOf(z10), false);
                    } else {
                        wv1Var.s(x24Var, s1dVar, false, Boolean.valueOf(z10), false);
                    }
                }
                if (nm.S1() && (z0 = hg2.z0(z10)) != null && z0 != aje.I) {
                    hg2Var.b2 = z10 != hg2Var.s1;
                    hg2Var.O0(z0);
                }
                if (fg2Var.d != null) {
                    while (b < fg2Var.d.size()) {
                        ((gg2) fg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    fg2Var.f();
                    return;
                }
                return;
            case 13:
                ((br2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                zm3 zm3Var = (zm3) this.c;
                qk.I(zm3Var.getParentActivity(), this.b ? zm3Var.getUserConfig().e() : -1L, new em3(zm3Var), zm3Var.getResourceProvider());
                return;
            case 16:
                q24 q24Var = (q24) this.c;
                if (this.b) {
                    return;
                }
                q24Var.H.setVisibility(8);
                return;
            case 17:
                og4 og4Var = (og4) this.c;
                boolean z12 = this.b;
                Iterator it = og4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = og4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            hi4 hi4Var = (hi4) ((Map.Entry) it2.next()).getValue();
                            if (hi4Var.m == 1) {
                                Utilities.d.b(new a6f(hi4Var, z12, b3));
                                nm.h3(new di4(hi4Var, b2));
                            }
                        }
                        return;
                    }
                    hi4 hi4Var2 = (hi4) ((Map.Entry) it.next()).getValue();
                    if (hi4Var2.m == 1) {
                        Utilities.d.b(new a6f(hi4Var2, z12, b3));
                        nm.h3(new di4(hi4Var2, b2));
                    }
                }
            case 18:
                hi4 hi4Var3 = (hi4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = hi4Var3.p;
                if (hi4Var3.i != z13) {
                    hi4Var3.i = z13;
                    if (y21.a) {
                        tg4.b("network changed to slow = " + hi4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(hi4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    hi4Var3.b();
                    hi4Var3.b = false;
                    hi4Var3.c = false;
                    hi4Var3.k = 0;
                    hi4Var3.r = 0;
                    hi4Var3.v = 0L;
                    hi4Var3.w = 0L;
                    hi4Var3.x = 0;
                    hi4Var3.y = null;
                    hi4Var3.z = null;
                    hi4Var3.A = null;
                    hi4Var3.K = 0;
                    Arrays.fill(hi4Var3.g, 0);
                    hi4Var3.N = 0;
                    hi4Var3.P = false;
                    hi4Var3.Q.clear();
                    hi4Var3.d++;
                    int i2 = hi4Var3.i ? 1 : 8;
                    for (int i3 = 0; i3 < i2; i3++) {
                        hi4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                ej4 ej4Var = (ej4) this.c;
                ej4Var.k0(ej4Var.S, this.b);
                return;
            case 20:
                is4 is4Var = (is4) this.c;
                is4Var.V0(is4Var.s2, this.b);
                return;
            case 21:
                yy4 yy4Var = (yy4) this.c;
                if (this.b) {
                    return;
                }
                yy4Var.M.setVisibility(8);
                return;
            case 22:
                il5 il5Var = (il5) this.c;
                if (this.b) {
                    return;
                }
                il5Var.r.setVisibility(8);
                return;
            case 23:
                ((tg6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                qj6 qj6Var = (qj6) this.c;
                if (this.b) {
                    return;
                }
                qj6Var.b.setVisibility(8);
                return;
            case 25:
                ek6 ek6Var = (ek6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    ek6Var.O = Boolean.FALSE;
                }
                if (ek6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    ek6Var.p();
                    return;
                }
                try {
                    ((bl2) a.i()).getLastLocation(new xj6(ek6Var, b));
                    ((bl2) a.i()).requestLocationUpdates(ek6Var.R, ek6Var.r);
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
            case 26:
                po6 po6Var = (po6) this.c;
                if (this.b) {
                    return;
                }
                po6Var.a0.setVisibility(8);
                return;
            case 27:
                k77 k77Var = (k77) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = k77Var.c;
                boolean isEmpty = TextUtils.isEmpty(k77Var.t);
                String str2 = k77Var.t;
                k77Var.w = true;
                k77Var.A = false;
                ewb ewbVar = (!isEmpty || arrayList.isEmpty()) ? null : (ewb) h50.g(1, arrayList);
                boolean z16 = ewbVar == null;
                if (isEmpty && z16 && z15) {
                    b77Var = new b77(k77Var, r4 ? (byte) 1 : (byte) 0);
                }
                b77 b77Var2 = b77Var;
                if (isEmpty) {
                    nm.i3(b77Var2, 300L);
                }
                a77 a77Var = k77Var.i;
                long j = k77Var.j;
                LongSparseArray longSparseArray = k77Var.d;
                c77 c77Var = new c77(k77Var, isEmpty, b77Var2, str2, z16);
                a77Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                sxd sxdVar = new sxd();
                sxdVar.peer = gj7.w1(a77Var.currentAccount).n1(-j);
                sxdVar.requested = true;
                sxdVar.limit = 30;
                if (!isEmpty2) {
                    sxdVar.q = str2;
                }
                if (ewbVar == null) {
                    sxdVar.offset_user = new d9c();
                } else {
                    sxdVar.offset_user = a77Var.getMessagesController().u1((qzc) longSparseArray.get(ewbVar.user_id));
                    sxdVar.offset_date = ewbVar.date;
                }
                k77Var.v = a77Var.getConnectionsManager().sendRequest(sxdVar, new ju0((ph0) a77Var, (Object) ewbVar, isEmpty2, j, (Object) c77Var, (byte) 2));
                return;
            case 28:
                gj7 gj7Var = (gj7) this.c;
                boolean z17 = this.b;
                gj7Var.M0 = null;
                gj7Var.N0.clear();
                gj7Var.getNotificationCenter().k(yv7.P2, new Object[0]);
                if (z17) {
                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                y58 y58Var = (y58) this.c;
                if (this.b) {
                    return;
                }
                y58Var.B0.setVisibility(8);
                return;
        }
    }
}

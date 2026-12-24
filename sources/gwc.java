// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gwc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    private final void a() {
        byte b;
        byte b2;
        ok4 ok4Var = (ok4) this.c;
        boolean z = this.b;
        Iterator it = ok4Var.h.entrySet().iterator();
        while (true) {
            b = 2;
            b2 = 18;
            if (!it.hasNext()) {
                break;
            }
            hm4 hm4Var = (hm4) ((Map.Entry) it.next()).getValue();
            if (hm4Var.m == 1) {
                Utilities.d.b(new gwc(b2, hm4Var, z));
                cn.g3(new dm4(hm4Var, b));
            }
        }
        Iterator it2 = ok4Var.n.entrySet().iterator();
        while (it2.hasNext()) {
            hm4 hm4Var2 = (hm4) ((Map.Entry) it2.next()).getValue();
            if (hm4Var2.m == 1) {
                Utilities.d.b(new gwc(b2, hm4Var2, z));
                cn.g3(new dm4(hm4Var2, b));
            }
        }
    }

    private final void b() {
        hm4 hm4Var = (hm4) this.c;
        SparseIntArray sparseIntArray = hm4Var.p;
        boolean z = hm4Var.i;
        boolean z2 = this.b;
        if (z != z2) {
            hm4Var.i = z2;
            if (g41.a) {
                tk4.b("network changed to slow = " + hm4Var.i);
            }
            int i = 0;
            while (true) {
                if (i >= sparseIntArray.size()) {
                    break;
                }
                ConnectionsManager.getInstance(hm4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                i++;
            }
            sparseIntArray.clear();
            hm4Var.b();
            hm4Var.b = false;
            hm4Var.c = false;
            hm4Var.k = 0;
            hm4Var.r = 0;
            hm4Var.v = 0L;
            hm4Var.w = 0L;
            hm4Var.x = 0;
            hm4Var.y = null;
            hm4Var.z = null;
            hm4Var.A = null;
            hm4Var.K = 0;
            Arrays.fill(hm4Var.g, 0);
            hm4Var.N = 0;
            hm4Var.P = false;
            hm4Var.Q.clear();
            hm4Var.d++;
            int i2 = hm4Var.i ? 1 : 8;
            for (int i3 = 0; i3 < i2; i3++) {
                hm4Var.d();
            }
        }
    }

    private final void c() {
        sq6 sq6Var = (sq6) this.c;
        boolean z = this.b;
        if (!z) {
            sq6Var.O = Boolean.FALSE;
        }
        if (sq6Var.b.isEmpty()) {
            return;
        }
        if (!z) {
            sq6Var.p();
            return;
        }
        try {
            ((b73) a.i()).getLastLocation(new lq6(sq6Var, (byte) 0));
            ((b73) a.i()).requestLocationUpdates(sq6Var.R, sq6Var.r);
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    private final void d() {
        ev6 ev6Var = (ev6) this.c;
        if (this.b) {
            return;
        }
        ev6Var.a0.setVisibility(8);
    }

    private final void e() {
        qe7 qe7Var = (qe7) this.c;
        ArrayList arrayList = qe7Var.c;
        boolean isEmpty = TextUtils.isEmpty(qe7Var.t);
        String str = qe7Var.t;
        byte b = 1;
        qe7Var.w = true;
        qe7Var.A = false;
        he7 he7Var = null;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) y50.g(1, arrayList);
        boolean z = tL_chatInviteImporter == null;
        if (isEmpty && z && this.b) {
            he7Var = new he7(qe7Var, b);
        }
        if (isEmpty) {
            cn.h3(he7Var, 300L);
        }
        ge7 ge7Var = qe7Var.i;
        long j = qe7Var.j;
        LongSparseArray longSparseArray = qe7Var.d;
        ie7 ie7Var = new ie7(qe7Var, isEmpty, he7Var, str, z);
        ge7Var.getClass();
        boolean isEmpty2 = TextUtils.isEmpty(str);
        TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
        tLMethod_messages_getChatInviteImporters.peer = pq7.v1(ge7Var.currentAccount).m1(-j);
        tLMethod_messages_getChatInviteImporters.requested = true;
        tLMethod_messages_getChatInviteImporters.limit = 30;
        if (!isEmpty2) {
            tLMethod_messages_getChatInviteImporters.q = str;
        }
        if (tL_chatInviteImporter == null) {
            tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            tLMethod_messages_getChatInviteImporters.offset_user = ge7Var.getMessagesController().t1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
            tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        qe7Var.v = ge7Var.getConnectionsManager().sendRequest(tLMethod_messages_getChatInviteImporters, new ov0((li0) ge7Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) ie7Var, (byte) 2));
    }

    private final void f() {
        pq7 pq7Var = (pq7) this.c;
        pq7Var.M0 = null;
        pq7Var.N0.clear();
        pq7Var.getNotificationCenter().k(j38.P2, new Object[0]);
        if (this.b) {
            pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [boolean, byte] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        k8c z0;
        ?? r15;
        char c = 4;
        Bitmap bitmap = null;
        switch (this.a) {
            case 0:
                hwc hwcVar = (hwc) this.c;
                boolean z2 = this.b;
                if (hwcVar.b) {
                    synchronized (hwcVar.a) {
                        try {
                            SharedPreferences.Editor edit = hwcVar.j().edit();
                            if (hwcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", hwc.w0);
                            }
                            edit.putBoolean("registeredForPush", hwcVar.d);
                            edit.putInt("lastSendMessageId", hwcVar.e);
                            edit.putInt("contactsSavedCount", hwcVar.h);
                            edit.putInt("lastBroadcastId", hwcVar.f);
                            edit.putInt("lastContactsSyncTime", hwcVar.r);
                            edit.putInt("lastHintsSyncTime", hwcVar.s);
                            edit.putBoolean("draftsLoaded", hwcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", hwcVar.x);
                            edit.putInt("ratingLoadTime", hwcVar.H);
                            edit.putInt("botRatingLoadTime", hwcVar.I);
                            edit.putInt("botGuestRatingLoadTime", hwcVar.J);
                            edit.putInt("webappRatingLoadTime", hwcVar.K);
                            edit.putBoolean("contactsReimported", hwcVar.L);
                            edit.putInt("loginTime", hwcVar.c0);
                            edit.putBoolean("syncContacts", hwcVar.Y);
                            edit.putBoolean("showCallsTab", hwcVar.a0);
                            edit.putBoolean("suggestContacts", hwcVar.Z);
                            edit.putBoolean("hasSecureData", hwcVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", hwcVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", hwcVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", hwcVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", hwcVar.M);
                            edit.putInt("sharingMyLocationUntil", hwcVar.U);
                            edit.putInt("lastMyLocationShareTime", hwcVar.V);
                            edit.putBoolean("filtersLoaded", hwcVar.T);
                            edit.putString("premiumGiftsStickerPack", hwcVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", hwcVar.j0);
                            edit.putString("genericAnimationsStickerPack", hwcVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", hwcVar.l0);
                            edit.putInt("6migrateOffsetId", hwcVar.N);
                            if (hwcVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", hwcVar.O);
                                edit.putLong("6migrateOffsetUserId", hwcVar.P);
                                edit.putLong("6migrateOffsetChatId", hwcVar.Q);
                                edit.putLong("6migrateOffsetChannelId", hwcVar.R);
                                edit.putLong("6migrateOffsetAccess", hwcVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = hwcVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    hwcVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            yxa.z();
                            if (hwcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                hwcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (hwcVar.c == null) {
                                edit.remove("user");
                            } else if (z2) {
                                SerializedData serializedData3 = new SerializedData();
                                hwcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z3 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z3;
                if (z3) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z3);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z4 = this.b;
                t7Var.P = null;
                if (t7Var.getParent() != null) {
                    z = true;
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    z = true;
                }
                if (z4) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.u0 = z;
                return;
            case 3:
                ab7 ab7Var = (ab7) this.c;
                boolean z5 = this.b;
                h60 h60Var = (h60) ab7Var.c;
                String str = ayc.a;
                ae4 ae4Var = ((ud4) h60Var).a;
                if (ae4Var.d0 != z5) {
                    ae4Var.d0 = z5;
                    ae4Var.m.e(23, new rd4((byte) 1, z5));
                    return;
                }
                return;
            case 4:
                byte b = 7;
                du0 du0Var = (du0) this.c;
                boolean z6 = this.b;
                cza czaVar = du0Var.J;
                if (z6) {
                    new gu0(czaVar.a, xo6.M0(2131746254, null), new hj2(czaVar, b)).show();
                    return;
                } else {
                    czaVar.b(du0Var.a.E);
                    return;
                }
            case 5:
                sz0 sz0Var = (sz0) this.c;
                boolean z7 = this.b;
                qz0 qz0Var = sz0Var.I;
                kz0 kz0Var = sz0Var.H;
                if (kz0Var.getWebView() != null) {
                    kz0Var.getWebView().animate().cancel();
                    kz0Var.getWebView().animate().alpha(0.0f).start();
                }
                qz0Var.setLoadProgress(0.0f);
                qz0Var.setAlpha(1.0f);
                qz0Var.setVisibility(0);
                kz0Var.setBotUser(z7 ? null : pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M)));
                if (!z7) {
                    kz0Var.p(sz0Var.L, sz0Var.M);
                }
                j38.f(kz0Var.Q).d(new xw0(kz0Var, (byte) 1));
                return;
            case 6:
                f31 f31Var = (f31) this.c;
                boolean z8 = this.b;
                w21 w21Var = f31Var.d;
                boolean z9 = !z8;
                w21Var.getClass();
                w21Var.y = z9;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                m31.u((Context) this.c, xo6.M0(this.b ? 2131752984 : 2131748023, null));
                return;
            case 9:
                iw1 iw1Var = (iw1) this.c;
                boolean z10 = this.b;
                izb izbVar = iw1Var.b.w1;
                if (izbVar == null || !z10) {
                    return;
                }
                izbVar.setVisibility(8);
                return;
            case 10:
                rc2 rc2Var = (rc2) this.c;
                if (this.b) {
                    ((vc2) rc2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                jd2 jd2Var = (jd2) this.c;
                jd2Var.B0.autotranslation = this.b;
                jd2Var.getMessagesController().f4(jd2Var.B0, false);
                return;
            case 12:
                cj2 cj2Var = (cj2) this.c;
                boolean z11 = this.b;
                aj2 aj2Var = cj2Var.p1;
                if (aj2Var == null || aj2Var.d == null || cj2Var.L) {
                    return;
                }
                cj2Var.K0(z11, true);
                if (cj2Var.E1 != null) {
                    cj2Var.H1 = true;
                    TLRPC.WallPaper wallPaper = cj2Var.F0() ? null : cj2Var.q1.g;
                    h64 h64Var = cj2Var.E1.a;
                    boolean z12 = h64Var.a;
                    wx1 wx1Var = cj2Var.q1;
                    if (z12) {
                        wx1Var.s(null, wallPaper, false, Boolean.valueOf(z11), false);
                    } else {
                        wx1Var.s(h64Var, wallPaper, false, Boolean.valueOf(z11), false);
                    }
                }
                if (cn.S1() && (z0 = cj2.z0(z11)) != null && z0 != l8c.I) {
                    cj2Var.b2 = z11 != cj2Var.s1;
                    cj2Var.O0(z0);
                }
                if (aj2Var.d != null) {
                    for (int i = 0; i < aj2Var.d.size(); i++) {
                        ((bj2) aj2Var.d.get(i)).c = z11 ? 1 : 0;
                    }
                    aj2Var.f();
                    return;
                }
                return;
            case 13:
                ((yt2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                gq3 gq3Var = (gq3) this.c;
                el.I(gq3Var.getParentActivity(), this.b ? gq3Var.getUserConfig().e() : -1L, new kp3(gq3Var), gq3Var.getResourceProvider());
                return;
            case 16:
                a64 a64Var = (a64) this.c;
                if (this.b) {
                    return;
                }
                a64Var.H.setVisibility(8);
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                dn4 dn4Var = (dn4) this.c;
                dn4Var.j0(dn4Var.S, this.b);
                return;
            case 20:
                nw4 nw4Var = (nw4) this.c;
                nw4Var.V0(nw4Var.s2, this.b);
                return;
            case 21:
                e35 e35Var = (e35) this.c;
                if (this.b) {
                    return;
                }
                e35Var.M.setVisibility(8);
                return;
            case 22:
                fr5 fr5Var = (fr5) this.c;
                if (this.b) {
                    return;
                }
                fr5Var.r.setVisibility(8);
                return;
            case 23:
                ((gn6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                eq6 eq6Var = (eq6) this.c;
                if (this.b) {
                    return;
                }
                eq6Var.b.setVisibility(8);
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                k78 k78Var = (k78) this.c;
                boolean z13 = this.b;
                try {
                    HashMap hashMap = (HashMap) k78Var.c.e;
                    String str2 = (String) hashMap.get(z13 ? "style-dark.json" : "style.json");
                    if (str2 == null) {
                        str2 = (String) hashMap.get("style.json");
                    }
                    jy6 jy6Var = new jy6(str2);
                    int M = cn.M(277.0f);
                    int M2 = cn.M(195.0f);
                    long[] jArr = new long[4];
                    char c2 = 2;
                    long[] jArr2 = new long[2];
                    double[][][] dArr = k78.h;
                    int i2 = k78.n;
                    k78.n = i2 + 1;
                    double[][] dArr2 = dArr[i2 % 3];
                    int length = dArr2.length;
                    int i3 = 0;
                    while (i3 < length) {
                        double[] dArr3 = dArr2[i3];
                        AtomicLong atomicLong = by6.r;
                        long j = atomicLong.get();
                        long nanoTime = System.nanoTime();
                        char c3 = c2;
                        long[] jArr3 = jArr2;
                        fy6.a(new gcc(k78Var.c, jy6Var, cn.p), dArr3[0], dArr3[1], M, M2);
                        jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                        jArr3[0] = (atomicLong.get() - j) + jArr3[0];
                        gcc gccVar = new gcc(k78Var.c, jy6Var, cn.p);
                        long nanoTime2 = System.nanoTime();
                        fy6.a(gccVar, dArr3[0], dArr3[1], M, M2);
                        jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                        long nanoTime3 = System.nanoTime();
                        fy6.a(gccVar, dArr3[0], dArr3[1], M, M2);
                        jArr[c3] = (System.nanoTime() - nanoTime3) + jArr[c3];
                        long j2 = atomicLong.get();
                        long nanoTime4 = System.nanoTime();
                        bitmap = fy6.a(new gcc(k78Var.c, jy6Var, cn.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                        jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                        jArr3[1] = (atomicLong.get() - j2) + jArr3[1];
                        i3++;
                        jArr2 = jArr3;
                        dArr2 = dArr2;
                        length = length;
                        c = c;
                        c2 = c3;
                    }
                    char c4 = c;
                    char c5 = c2;
                    long[] jArr4 = jArr2;
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Integer valueOf3 = Integer.valueOf(length2);
                    r15 = 1;
                    double d = length2;
                    try {
                        Double valueOf4 = Double.valueOf((jArr[0] / 1000000.0d) / d);
                        Double valueOf5 = Double.valueOf((jArr4[0] / 1024.0d) / d);
                        Double valueOf6 = Double.valueOf((jArr[1] / 1000000.0d) / d);
                        Double valueOf7 = Double.valueOf((jArr[c5] / 1000000.0d) / d);
                        Double valueOf8 = Double.valueOf((jArr[3] / 1000000.0d) / d);
                        Double valueOf9 = Double.valueOf((jArr4[1] / 1024.0d) / d);
                        Object[] objArr = new Object[9];
                        objArr[0] = valueOf;
                        objArr[1] = valueOf2;
                        objArr[c5] = valueOf3;
                        objArr[3] = valueOf4;
                        objArr[c4] = valueOf5;
                        objArr[5] = valueOf6;
                        objArr[6] = valueOf7;
                        objArr[7] = valueOf8;
                        objArr[8] = valueOf9;
                        String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", objArr);
                        Log.i("OfflineMap", format.replace('\n', ' '));
                        cn.g3(new vn7(k78Var, format, bitmap, (byte) 27));
                        return;
                    } catch (Throwable th) {
                        th = th;
                        tk4.g(th, r15);
                        cn.g3(new j78(k78Var, th, r15));
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = 1;
                }
        }
    }
}

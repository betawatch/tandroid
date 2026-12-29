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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class s9f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s9f(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xle z0;
        r3 = null;
        r3 = null;
        i87 i87Var = null;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                t9f t9fVar = (t9f) this.c;
                boolean z = this.b;
                if (t9fVar.b) {
                    synchronized (t9fVar.a) {
                        try {
                            SharedPreferences.Editor edit = t9fVar.j().edit();
                            if (t9fVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", t9f.w0);
                            }
                            edit.putBoolean("registeredForPush", t9fVar.d);
                            edit.putInt("lastSendMessageId", t9fVar.e);
                            edit.putInt("contactsSavedCount", t9fVar.h);
                            edit.putInt("lastBroadcastId", t9fVar.f);
                            edit.putInt("lastContactsSyncTime", t9fVar.r);
                            edit.putInt("lastHintsSyncTime", t9fVar.s);
                            edit.putBoolean("draftsLoaded", t9fVar.w);
                            edit.putBoolean("unreadDialogsLoaded", t9fVar.x);
                            edit.putInt("ratingLoadTime", t9fVar.H);
                            edit.putInt("botRatingLoadTime", t9fVar.I);
                            edit.putInt("botGuestRatingLoadTime", t9fVar.J);
                            edit.putInt("webappRatingLoadTime", t9fVar.K);
                            edit.putBoolean("contactsReimported", t9fVar.L);
                            edit.putInt("loginTime", t9fVar.c0);
                            edit.putBoolean("syncContacts", t9fVar.Y);
                            edit.putBoolean("showCallsTab", t9fVar.a0);
                            edit.putBoolean("suggestContacts", t9fVar.Z);
                            edit.putBoolean("hasSecureData", t9fVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", t9fVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", t9fVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", t9fVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", t9fVar.M);
                            edit.putInt("sharingMyLocationUntil", t9fVar.U);
                            edit.putInt("lastMyLocationShareTime", t9fVar.V);
                            edit.putBoolean("filtersLoaded", t9fVar.T);
                            edit.putString("premiumGiftsStickerPack", t9fVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", t9fVar.j0);
                            edit.putString("genericAnimationsStickerPack", t9fVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", t9fVar.l0);
                            edit.putInt("6migrateOffsetId", t9fVar.N);
                            if (t9fVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", t9fVar.O);
                                edit.putLong("6migrateOffsetUserId", t9fVar.P);
                                edit.putLong("6migrateOffsetChatId", t9fVar.Q);
                                edit.putLong("6migrateOffsetChannelId", t9fVar.R);
                                edit.putLong("6migrateOffsetAccess", t9fVar.S);
                            }
                            icd icdVar = t9fVar.d0;
                            if (icdVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(icdVar.getObjectSize());
                                    t9fVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            apa.z();
                            if (t9fVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                t9fVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (t9fVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                t9fVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ug4.g(e, true);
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
                r7Var.V(null, null);
                r7Var.u0 = true;
                return;
            case 3:
                c57 c57Var = (c57) this.c;
                boolean z4 = this.b;
                q50 q50Var = (q50) c57Var.c;
                String str = lbf.a;
                fa4 fa4Var = ((z94) q50Var).a;
                if (fa4Var.d0 != z4) {
                    fa4Var.d0 = z4;
                    fa4Var.m.e(23, new w94(r4 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                bt0 bt0Var = (bt0) this.c;
                boolean z5 = this.b;
                dqa dqaVar = bt0Var.J;
                if (z5) {
                    new et0(dqaVar.a, fj6.M0(2131746224, null), new ng2(dqaVar, (byte) 7)).show();
                    return;
                } else {
                    dqaVar.b(bt0Var.a.E);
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
                fy0Var.setBotUser(z6 ? null : mk7.w1(ny0Var.L).b2(Long.valueOf(ny0Var.M)));
                if (!z6) {
                    fy0Var.p(ny0Var.L, ny0Var.M);
                }
                ex7.f(fy0Var.Q).d(new sv0(fy0Var, r4 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                y11 y11Var = (y11) this.c;
                boolean z7 = this.b;
                p11 p11Var = y11Var.d;
                boolean z8 = !z7;
                p11Var.getClass();
                p11Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                f21.u((Context) this.c, fj6.M0(this.b ? 2131752984 : 2131747993, null));
                return;
            case 9:
                nu1 nu1Var = (nu1) this.c;
                boolean z9 = this.b;
                mpb mpbVar = nu1Var.b.w1;
                if (mpbVar == null || !z9) {
                    return;
                }
                mpbVar.setVisibility(8);
                return;
            case 10:
                ia2 ia2Var = (ia2) this.c;
                if (this.b) {
                    ((ma2) ia2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                bb2 bb2Var = (bb2) this.c;
                bb2Var.B0.autotranslation = this.b;
                bb2Var.getMessagesController().f4(bb2Var.B0, false);
                return;
            case 12:
                ig2 ig2Var = (ig2) this.c;
                boolean z10 = this.b;
                gg2 gg2Var = ig2Var.p1;
                if (gg2Var == null || gg2Var.d == null || ig2Var.L) {
                    return;
                }
                ig2Var.K0(z10, true);
                if (ig2Var.E1 != null) {
                    ig2Var.H1 = true;
                    m4d m4dVar = ig2Var.F0() ? null : ig2Var.q1.g;
                    y24 y24Var = ig2Var.E1.a;
                    boolean z11 = y24Var.a;
                    wv1 wv1Var = ig2Var.q1;
                    if (z11) {
                        wv1Var.s(null, m4dVar, false, Boolean.valueOf(z10), false);
                    } else {
                        wv1Var.s(y24Var, m4dVar, false, Boolean.valueOf(z10), false);
                    }
                }
                if (nm.S1() && (z0 = ig2.z0(z10)) != null && z0 != yle.I) {
                    ig2Var.b2 = z10 != ig2Var.s1;
                    ig2Var.O0(z0);
                }
                if (gg2Var.d != null) {
                    while (b < gg2Var.d.size()) {
                        ((hg2) gg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    gg2Var.f();
                    return;
                }
                return;
            case 13:
                ((cr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                an3 an3Var = (an3) this.c;
                qk.I(an3Var.getParentActivity(), this.b ? an3Var.getUserConfig().e() : -1L, new fm3(an3Var), an3Var.getResourceProvider());
                return;
            case 16:
                r24 r24Var = (r24) this.c;
                if (this.b) {
                    return;
                }
                r24Var.H.setVisibility(8);
                return;
            case 17:
                pg4 pg4Var = (pg4) this.c;
                boolean z12 = this.b;
                Iterator it = pg4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = pg4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            ii4 ii4Var = (ii4) ((Map.Entry) it2.next()).getValue();
                            if (ii4Var.m == 1) {
                                Utilities.d.b(new s9f(ii4Var, z12, b3));
                                nm.h3(new ei4(ii4Var, b2));
                            }
                        }
                        return;
                    }
                    ii4 ii4Var2 = (ii4) ((Map.Entry) it.next()).getValue();
                    if (ii4Var2.m == 1) {
                        Utilities.d.b(new s9f(ii4Var2, z12, b3));
                        nm.h3(new ei4(ii4Var2, b2));
                    }
                }
            case 18:
                ii4 ii4Var3 = (ii4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = ii4Var3.p;
                if (ii4Var3.i != z13) {
                    ii4Var3.i = z13;
                    if (z21.a) {
                        ug4.b("network changed to slow = " + ii4Var3.i);
                    }
                    for (int i2 = 0; i2 < sparseIntArray.size(); i2++) {
                        ConnectionsManager.getInstance(ii4Var3.a).cancelRequest(sparseIntArray.valueAt(i2), true);
                    }
                    sparseIntArray.clear();
                    ii4Var3.b();
                    ii4Var3.b = false;
                    ii4Var3.c = false;
                    ii4Var3.k = 0;
                    ii4Var3.r = 0;
                    ii4Var3.v = 0L;
                    ii4Var3.w = 0L;
                    ii4Var3.x = 0;
                    ii4Var3.y = null;
                    ii4Var3.z = null;
                    ii4Var3.A = null;
                    ii4Var3.K = 0;
                    Arrays.fill(ii4Var3.g, 0);
                    ii4Var3.N = 0;
                    ii4Var3.P = false;
                    ii4Var3.Q.clear();
                    ii4Var3.d++;
                    int i3 = ii4Var3.i ? 1 : 8;
                    for (int i4 = 0; i4 < i3; i4++) {
                        ii4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                fj4 fj4Var = (fj4) this.c;
                fj4Var.k0(fj4Var.S, this.b);
                return;
            case 20:
                js4 js4Var = (js4) this.c;
                js4Var.V0(js4Var.s2, this.b);
                return;
            case 21:
                zy4 zy4Var = (zy4) this.c;
                if (this.b) {
                    return;
                }
                zy4Var.M.setVisibility(8);
                return;
            case 22:
                kl5 kl5Var = (kl5) this.c;
                if (this.b) {
                    return;
                }
                kl5Var.r.setVisibility(8);
                return;
            case 23:
                ((xg6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                String str2 = (String) this.c;
                boolean z14 = this.b;
                qi6.j.remove(str2);
                ArrayList arrayList = (ArrayList) qi6.k.remove(str2);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ubf) obj).a(Boolean.valueOf(z14));
                    }
                }
                qi6.n();
                return;
            case 25:
                lk6 lk6Var = (lk6) this.c;
                if (this.b) {
                    return;
                }
                lk6Var.b.setVisibility(8);
                return;
            case 26:
                zk6 zk6Var = (zk6) this.c;
                boolean z15 = this.b;
                if (!z15) {
                    zk6Var.O = Boolean.FALSE;
                }
                if (zk6Var.b.isEmpty()) {
                    return;
                }
                if (!z15) {
                    zk6Var.p();
                    return;
                }
                try {
                    ((cl2) a.i()).getLastLocation(new sk6(zk6Var, b));
                    ((cl2) a.i()).requestLocationUpdates(zk6Var.R, zk6Var.r);
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 27:
                kp6 kp6Var = (kp6) this.c;
                if (this.b) {
                    return;
                }
                kp6Var.a0.setVisibility(8);
                return;
            case 28:
                q87 q87Var = (q87) this.c;
                boolean z16 = this.b;
                ArrayList arrayList2 = q87Var.c;
                boolean isEmpty = TextUtils.isEmpty(q87Var.t);
                String str3 = q87Var.t;
                q87Var.w = true;
                q87Var.A = false;
                myb mybVar = (!isEmpty || arrayList2.isEmpty()) ? null : (myb) h50.g(1, arrayList2);
                boolean z17 = mybVar == null;
                if (isEmpty && z17 && z16) {
                    i87Var = new i87(q87Var, r4 ? (byte) 1 : (byte) 0);
                }
                i87 i87Var2 = i87Var;
                if (isEmpty) {
                    nm.i3(i87Var2, 300L);
                }
                h87 h87Var = q87Var.i;
                long j = q87Var.j;
                LongSparseArray longSparseArray = q87Var.d;
                j87 j87Var = new j87(q87Var, isEmpty, i87Var2, str3, z17);
                h87Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str3);
                n0e n0eVar = new n0e();
                n0eVar.peer = mk7.w1(h87Var.currentAccount).n1(-j);
                n0eVar.requested = true;
                n0eVar.limit = 30;
                if (!isEmpty2) {
                    n0eVar.q = str3;
                }
                if (mybVar == null) {
                    n0eVar.offset_user = new ubc();
                } else {
                    n0eVar.offset_user = h87Var.getMessagesController().u1((k2d) longSparseArray.get(mybVar.user_id));
                    n0eVar.offset_date = mybVar.date;
                }
                q87Var.v = h87Var.getConnectionsManager().sendRequest(n0eVar, new ju0((ph0) h87Var, (Object) mybVar, isEmpty2, j, (Object) j87Var, (byte) 2));
                return;
            default:
                mk7 mk7Var = (mk7) this.c;
                boolean z18 = this.b;
                mk7Var.M0 = null;
                mk7Var.N0.clear();
                mk7Var.getNotificationCenter().k(ex7.P2, new Object[0]);
                if (z18) {
                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

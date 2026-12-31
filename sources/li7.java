// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
import org.telegram.ui.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class li7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ li7(wi7 wi7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, bm6 bm6Var, LongSparseIntArray longSparseIntArray3) {
        this.a = (byte) 0;
        this.b = wi7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.f = bm6Var;
        this.e = longSparseIntArray3;
    }

    private final void a() {
        l0b l0bVar = (l0b) this.b;
        jxb jxbVar = (jxb) this.c;
        ly4 ly4Var = (ly4) this.d;
        TLObject tLObject = (TLObject) this.e;
        u2c u2cVar = (u2c) this.f;
        if (jxbVar != null) {
            ly4Var.a(Boolean.FALSE, jxbVar.text);
            return;
        }
        m mVar = null;
        if (tLObject instanceof hqd) {
            hqd hqdVar = (hqd) tLObject;
            hqdVar.invoice.recurring = true;
            gg7.w1(l0bVar.a).o4(hqdVar.users, false);
            mVar = new m(hqdVar, u2cVar, null);
        } else if (tLObject instanceof lqd) {
            mVar = new m((lqd) tLObject);
        }
        if (mVar == null) {
            ly4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
            return;
        }
        mVar.d1 = new uv9(ly4Var, (byte) 20);
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if (!pm.w1(R)) {
            R.presentFragment(mVar);
            return;
        }
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        R.showAsSheet(mVar, uh0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        j63 j63Var;
        long j;
        xb8 xb8Var;
        mfc mfcVar;
        TLRPC.Document document;
        dfb dfbVar;
        int i3;
        ki8 ki8Var;
        String str;
        wue wueVar;
        Object[] objArr;
        int size;
        byte b = 8;
        qvb qvbVar = null;
        m mVar = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((wi7) this.b).b2(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (bm6) this.f, (LongSparseIntArray) this.e);
                break;
            case 1:
                kp7 kp7Var = (kp7) this.b;
                gid gidVar = (gid) this.c;
                x0c x0cVar = (x0c) this.d;
                jxb jxbVar = (jxb) this.e;
                i5e i5eVar = (i5e) this.f;
                e eVar = kp7Var.E1;
                kp7Var.z1 = false;
                if (gidVar != null) {
                    if (gidVar.users.isEmpty()) {
                        if (eVar.getParentActivity() != null) {
                            pm.Y3(kp7Var.P1, true, 0.5f, true, true);
                            pm.Y3(kp7Var.Q1, false, 0.5f, true, true);
                            sk.u(eVar, x0cVar.first_name, x0cVar.last_name, x0cVar.phone);
                            break;
                        }
                    } else {
                        gg7.w1(kp7Var.a).o4(gidVar.users, false);
                        gg7.w1(kp7Var.a).N3(gidVar.users.get(0), null, eVar, 1);
                        kp7Var.dismiss();
                        break;
                    }
                } else {
                    pm.Y3(kp7Var.P1, true, 0.5f, true, true);
                    pm.Y3(kp7Var.Q1, false, 0.5f, true, true);
                    sk.c0(kp7Var.a, jxbVar, eVar, i5eVar, new Object[0]);
                    break;
                }
                break;
            case 2:
                ((vu7) this.b).F((ArrayList) this.c, (bm6) this.f, (ArrayList) this.d, (Collection) this.e);
                break;
            case 3:
                uv5 uv5Var = (uv5) this.b;
                jxb jxbVar2 = (jxb) this.c;
                sr7 sr7Var = (sr7) this.d;
                nw3 nw3Var = (nw3) this.e;
                pzd pzdVar = (pzd) this.f;
                x68 x68Var = (x68) uv5Var.b;
                if (jxbVar2 == null) {
                    x68Var.F1.p(x68Var.I, (String) x68Var.w1.get("email"), null, null, null, null, null, null, null, null, sr7Var, nw3Var);
                    break;
                } else {
                    i = ((e) x68Var).currentAccount;
                    sk.c0(i, jxbVar2, x68Var, pzdVar, new Object[0]);
                    nw3Var.W(null, null);
                    break;
                }
            case 4:
                t68 t68Var = (t68) this.b;
                jxb jxbVar3 = (jxb) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                t0e t0eVar = (t0e) this.f;
                t68Var.N = false;
                x68 x68Var2 = t68Var.U;
                if (jxbVar3 == null) {
                    x68Var2.m1(bundle, (ahd) tLObject, true);
                } else {
                    i2 = ((e) x68Var2).currentAccount;
                    bf bfVar = (bf) sk.c0(i2, jxbVar3, x68Var2, t0eVar, new Object[0]);
                    if (bfVar != null && jxbVar3.text.contains("PHONE_CODE_EXPIRED")) {
                        bfVar.q0 = new p68(t68Var, b2);
                    }
                }
                x68Var2.I1();
                break;
            case 5:
                ((m) this.b).u0((jxb) this.c, (TLObject) this.d, (String) this.e, (twd) this.f);
                break;
            case 6:
                ii3 ii3Var = (ii3) this.b;
                ji3 ji3Var = (ji3) this.c;
                Long l = (Long) this.d;
                neb nebVar = (neb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (ii3Var == null) {
                    ii3Var = ji3Var.e(l.longValue());
                }
                nebVar.Y(jeb.c(ii3Var));
                runnable.run();
                break;
            case 7:
                xb8 xb8Var2 = (xb8) this.b;
                q8b q8bVar = (q8b) this.c;
                jxb jxbVar4 = (jxb) this.d;
                e0d e0dVar = (e0d) this.e;
                rcb rcbVar = (rcb) this.f;
                eb8 eb8Var = xb8Var2.G0;
                j63 j63Var2 = xb8Var2.f0;
                if (q8bVar != null) {
                    q8bVar.run();
                }
                if (jxbVar4 == null || "STORY_NOT_MODIFIED".equals(jxbVar4.text)) {
                    e0dVar.parsedPrivacy = rcbVar;
                    ArrayList arrayList = rcbVar.b;
                    int i4 = rcbVar.a;
                    ArrayList arrayList2 = rcbVar.c;
                    ArrayList<ypc> arrayList3 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        z4c z4cVar = (z4c) arrayList.get(i5);
                        if (z4cVar instanceof a5c) {
                            arrayList3.add(new zpc());
                        } else if (z4cVar instanceof d5c) {
                            arrayList3.add(new cqc());
                        } else if (z4cVar instanceof e5c) {
                            arrayList3.add(new dqc());
                        } else {
                            if (z4cVar instanceof h5c) {
                                h5c h5cVar = (h5c) z4cVar;
                                kqc kqcVar = new kqc();
                                int i6 = 0;
                                while (i6 < h5cVar.users.size()) {
                                    i6 = emg.f(i6, 1, h5cVar.users.get(i6).user_id, kqcVar.users);
                                    h5cVar = h5cVar;
                                    j63Var2 = j63Var2;
                                }
                                j63Var = j63Var2;
                                arrayList3.add(kqcVar);
                            } else {
                                j63Var = j63Var2;
                                if (z4cVar instanceof f5c) {
                                    f5c f5cVar = (f5c) z4cVar;
                                    fqc fqcVar = new fqc();
                                    for (int i7 = 0; i7 < f5cVar.users.size(); i7 = emg.f(i7, 1, f5cVar.users.get(i7).user_id, fqcVar.users)) {
                                    }
                                    arrayList3.add(fqcVar);
                                }
                            }
                            i5++;
                            j63Var2 = j63Var;
                        }
                        j63Var = j63Var2;
                        i5++;
                        j63Var2 = j63Var;
                    }
                    j63 j63Var3 = j63Var2;
                    e0dVar.privacy = arrayList3;
                    e0dVar.close_friends = i4 == 1;
                    e0dVar.contacts = i4 == 2;
                    e0dVar.selected_contacts = i4 == 3;
                    gg7.w1(xb8Var2.g2).S1().s0(e0dVar.dialogId, e0dVar, true);
                    xb8Var2.F3 = true;
                    if (i4 == 4) {
                        new j41(eb8Var, j63Var3).Q(R.raw.contact_check, 36, rf6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new j41(eb8Var, j63Var3).Q(R.raw.contact_check, 36, rf6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList2.isEmpty()) {
                            new j41(eb8Var, j63Var3).Q(R.raw.contact_check, 36, rf6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new j41(eb8Var, j63Var3).Q(R.raw.contact_check, 36, rf6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = rcbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        j41 j41Var = new j41(eb8Var, j63Var3);
                        int size2 = hashSet.size();
                        z = false;
                        j41Var.Q(R.raw.contact_check, 36, rf6.G(size2, "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    os2.v(null, 2131743292, new j41(eb8Var, j63Var2), R.raw.error, 36);
                    z = false;
                }
                xb8Var2.W0(z);
                break;
            case 8:
                sb8 sb8Var = (sb8) this.b;
                Activity activity = (Activity) this.c;
                e0d e0dVar2 = (e0d) this.d;
                efb efbVar = (efb) this.e;
                vb8 vb8Var = (vb8) this.f;
                neb D = neb.D(activity, sb8Var.x.g2);
                y40 y40Var = sb8Var.x.q2;
                long j2 = (y40Var == null || (dfbVar = (dfb) y40Var.c) == null) ? 0L : dfbVar.currentPosition;
                bbb n = bbb.n(sb8Var.x.s1.f(), sb8Var.x.s1.a);
                xb8 xb8Var3 = sb8Var.x;
                n.e = xb8Var3.f1;
                e0d e0dVar3 = xb8Var3.s1.a;
                if (e0dVar3 != null && (mfcVar = e0dVar3.media) != null && (document = mfcVar.document) != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < document.attributes.size()) {
                            if (document.attributes.get(i8) instanceof qvb) {
                                qvbVar = (qvb) document.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (qvbVar != null) {
                        j = (long) (qvbVar.video_start_ts * 1000.0d);
                        n.e0 = j;
                        bbb g = n.g();
                        g.b0 = true;
                        xb8Var = sb8Var.x;
                        e0d e0dVar4 = xb8Var.s1.a;
                        g.c0 = e0dVar4.media.document;
                        g.d0 = new av6((Object) sb8Var, (Object) e0dVar4, (Object) e0dVar2, (byte) 6);
                        if (xb8Var.u0()) {
                            xb8 xb8Var4 = sb8Var.x;
                            g.J0 = xb8Var4.f1;
                            g.L0 = gg7.s5(xb8Var4.s1.a.media);
                            l8b l8bVar = efbVar.R0;
                            if (l8bVar instanceof f8b) {
                                g.K0 = ((f8b) l8bVar).E;
                            }
                        }
                        D.S(jeb.d(efbVar), g, j2);
                        D.U = new jb8(sb8Var, b2);
                        D.V = new kb8(sb8Var, vb8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                bbb g2 = n.g();
                g2.b0 = true;
                xb8Var = sb8Var.x;
                e0d e0dVar42 = xb8Var.s1.a;
                g2.c0 = e0dVar42.media.document;
                g2.d0 = new av6((Object) sb8Var, (Object) e0dVar42, (Object) e0dVar2, (byte) 6);
                if (xb8Var.u0()) {
                }
                D.S(jeb.d(efbVar), g2, j2);
                D.U = new jb8(sb8Var, b2);
                D.V = new kb8(sb8Var, vb8Var, null == true ? 1 : 0);
                break;
            case 9:
                s sVar = (s) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                ki8 ki8Var2 = (ki8) this.f;
                PhotoViewer photoViewer = sVar.r;
                photoViewer.r4 = null;
                gi8 gi8Var = photoViewer.i0;
                if (gi8Var != null && photoViewer.k0 != null) {
                    gi8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.H0();
                    photoViewer.q4 = 0L;
                    photoViewer.K1 = null;
                    photoViewer.I1.a = false;
                    photoViewer.L1 = null;
                    photoViewer.J1.a = false;
                    photoViewer.N1();
                    photoViewer.J1();
                    photoViewer.i0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    li8 li8Var = photoViewer.s4;
                    if (li8Var != null) {
                        li8Var.a.t0(true, true);
                    }
                    li8 li8Var2 = photoViewer.t4;
                    if (li8Var2 != null && !li8Var2.s) {
                        li8Var2.a.t0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.g2) != 3 && i3 != 1 && ((ki8Var = photoViewer.d) == null || !ki8Var.P())) {
                        photoViewer.X0();
                    }
                    bof bofVar = photoViewer.J2;
                    if (bofVar != null && bofVar.c0() && photoViewer.v1 && !photoViewer.j7.isEmpty()) {
                        photoViewer.C1(photoViewer.J2.S());
                        photoViewer.r1(true);
                    }
                    if (photoViewer.v4) {
                        photoViewer.F0(num.intValue());
                    }
                    if (ki8Var2 != null) {
                        ki8Var2.e();
                        break;
                    }
                }
                break;
            case 10:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                jxb jxbVar5 = (jxb) this.c;
                boolean[] zArr = (boolean[]) this.d;
                qyb qybVar = (qyb) this.e;
                lyd lydVar = (lyd) this.f;
                if (jxbVar5 != null) {
                    privacyControlActivity.T0();
                    break;
                } else {
                    zArr[1] = true;
                    if (qybVar != null) {
                        qyb qybVar2 = lydVar.settings;
                        qybVar.new_noncontact_peers_require_premium = qybVar2.new_noncontact_peers_require_premium;
                        int i9 = qybVar2.flags;
                        qybVar.flags = i9;
                        qybVar.disallowed_stargifts = qybVar2.disallowed_stargifts;
                        long j3 = qybVar2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            qybVar.flags = i9 | 32;
                            qybVar.noncontact_peers_paid_stars = j3;
                        } else {
                            qybVar.flags = i9 & (-33);
                            qybVar.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.J0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 11:
                ts8 ts8Var = (ts8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                t8d t8dVar = (t8d) this.d;
                elb elbVar = (elb) this.e;
                jxb jxbVar6 = (jxb) this.f;
                PrivacyControlActivity privacyControlActivity2 = ts8Var.d;
                if (loa.d(flb.b, tLObject2)) {
                    c41 Q = j41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, rf6.M0(2131746389, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (t8dVar != null) {
                        int i10 = t8dVar.flags2;
                        if (elbVar == null) {
                            t8dVar.flags2 = i10 & (-33);
                        } else {
                            t8dVar.flags2 = i10 | 32;
                        }
                        t8dVar.birthday = elbVar;
                        privacyControlActivity2.getMessagesStorage().r2(t8dVar, false);
                    }
                    if (jxbVar6 != null && (str = jxbVar6.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            wueVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, parentActivity);
                            alertDialog$Builder.a.V = rf6.M0(2131746385, null);
                            alertDialog$Builder.a.X = rf6.M0(2131746386, null);
                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        os2.v(null, 2131743292, j41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ksb ksbVar = (ksb) this.d;
                s8d s8dVar = (s8d) this.e;
                hu8 hu8Var = (hu8) this.f;
                RectF rectF = ProfileActivity.o7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(ksbVar instanceof msb)) {
                    hu8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.V = rf6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.X = rf6.a0(null, null, 2131754343, uv2.m(0, s8dVar.first_name, s8dVar.last_name));
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), new kv7(hu8Var, (byte) 28));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 13:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                s8d s8dVar2 = (s8d) this.e;
                jxb jxbVar7 = (jxb) this.f;
                RectF rectF2 = ProfileActivity.o7;
                if (tLObject3 instanceof gjd) {
                    ong.a(profileActivity2.getParentActivity(), 1, str2, s8dVar2, (gjd) tLObject3, profileActivity2.D0);
                    break;
                } else {
                    j41.c0(jxbVar7);
                    break;
                }
            case 14:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                sad sadVar = (sad) this.d;
                v vVar = (v) this.e;
                jxb jxbVar8 = (jxb) this.f;
                RectF rectF3 = ProfileActivity.o7;
                if (tLObject4 instanceof gjd) {
                    gjd gjdVar = (gjd) tLObject4;
                    if (profileActivity3.h1 != 0) {
                        profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1));
                    } else {
                        profileActivity3.getMessagesController().O0(Long.valueOf(profileActivity3.i1));
                    }
                    String str3 = "@" + sadVar.username;
                    String format = rf6.D0().n0().format(new Date(gjdVar.purchase_date * 1000));
                    String e = wj0.h().e(gjdVar.crypto_amount, gjdVar.crypto_currency);
                    String e2 = wj0.h().e(gjdVar.amount, gjdVar.currency);
                    c41 w = new j41(vVar.v1, profileActivity3.D0).w(R.drawable.filled_username, pm.d4(pm.X2(rf6.a0(null, null, 2131750438, str3, format, e, TextUtils.isEmpty(e2) ? "" : zo6.o("(", e2, ")"))), new as8(profileActivity3, gjdVar, (byte) 12)));
                    kx5 kx5Var = new kx5(profileActivity3, gjdVar, (byte) 29);
                    h31 h31Var = w.e;
                    if (h31Var != null) {
                        h31Var.setOnClickListener(kx5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    j41.c0(jxbVar8);
                    break;
                }
            case 15:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                t8d t8dVar2 = (t8d) this.d;
                elb elbVar2 = (elb) this.e;
                jxb jxbVar9 = (jxb) this.f;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity4.Z2(tLObject5, t8dVar2, elbVar2, jxbVar9);
                break;
            case 16:
                gx8 gx8Var = (gx8) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar2 = gx8Var.e;
                if (str4.equals(gx8Var.H)) {
                    if (!gx8Var.x && (eVar2 instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            ((ProfileActivity) eVar2).S.d.setText(rf6.M0(2131744999, null));
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                        }
                    }
                    gx8Var.x = true;
                    gx8Var.r = arrayList4;
                    gx8Var.s = arrayList5;
                    gx8Var.n = arrayList6;
                    gx8Var.f();
                    if (eVar2 instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar2).S.b.getImageReceiver().u0(false);
                            break;
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 17:
                c69 c69Var = (c69) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                b69 b69Var = (b69) this.e;
                z77 z77Var = (z77) this.f;
                int i11 = c69Var.a;
                gg7.w1(i11).o4(arrayList7, true);
                gg7.w1(i11).h4(arrayList8, true);
                b69Var.e = z77Var;
                if (z77Var != null) {
                    z77Var.l(b69Var.a, b69Var.b);
                }
                c69Var.l();
                ws7.f(i11).k(ws7.H1, new Object[0]);
                break;
            case 18:
                c69 c69Var2 = (c69) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList<Integer> arrayList9 = (ArrayList) this.d;
                yee yeeVar = (yee) this.e;
                jxb jxbVar10 = (jxb) this.f;
                if (tLObject6 instanceof rnd) {
                    ArrayList<fac> arrayList10 = ((rnd) tLObject6).messages;
                    arrayList9.clear();
                    int size3 = arrayList10.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        fac facVar = arrayList10.get(i12);
                        i12++;
                        arrayList9.add(Integer.valueOf(facVar.id));
                    }
                    yeeVar.id = arrayList9;
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        yeeVar.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(c69Var2.a).sendRequest(yeeVar, null);
                    break;
                } else {
                    qe4.d("received " + tLObject6 + " " + jxbVar10 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 19:
                c69 c69Var3 = (c69) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                c69Var3.e = false;
                int i14 = c69Var3.a;
                gg7.w1(i14).o4(arrayList11, true);
                gg7.w1(i14).h4(arrayList12, true);
                ArrayList arrayList14 = c69Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    c69Var3.i(null, false);
                }
                ws7.f(i14).k(ws7.H1, new Object[0]);
                break;
            case 20:
                ((q5a) this.b).n((View) this.c, Long.valueOf(((pn) this.d).documentId), (TLRPC.Document) this.e, ((z4a) this.f).s, null);
                break;
            case 21:
                y5a y5aVar = (y5a) this.b;
                jxb jxbVar11 = (jxb) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                s8d s8dVar3 = (s8d) this.f;
                if (jxbVar11 == null) {
                    led ledVar = (led) tLObject7;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    y5aVar.U0(s8dVar3, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                xc9 xc9Var = (xc9) this.b;
                s8d s8dVar4 = (s8d) this.c;
                String str5 = (String) this.d;
                d89 d89Var = (d89) this.e;
                s0d s0dVar = (s0d) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(s8dVar4);
                u7a u7aVar = (u7a) xc9Var.c;
                uv2.r(u7aVar.w).i(arrayList15, false);
                new j41(u7aVar, u7aVar.s).Q(R.raw.ic_ban, 36, rf6.a0(null, null, 2131751389, str5)).j();
                d89Var.a(true, u7aVar.b(s0dVar) ? 1.0f : 0.5f);
                break;
            case 23:
                t8a t8aVar = (t8a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                j7c j7cVar = (j7c) this.d;
                jxb jxbVar12 = (jxb) this.e;
                pge pgeVar = (pge) this.f;
                int i15 = t8aVar.S1;
                e eVar3 = t8aVar.q1;
                if (loa.d(flb.b, tLObject8)) {
                    wj0 h = wj0.h();
                    Activity parentActivity2 = eVar3.getParentActivity();
                    l5 a = l5.a(i15);
                    uh2 uh2Var = new uh2(b, (boolean) (null == true ? 1 : 0));
                    uh2Var.q0(t8aVar.Y1.g);
                    h.k(parentActivity2, a, j7cVar, Collections.singletonList(uh2Var.S()));
                    break;
                } else if (jxbVar12 != null) {
                    sk.c0(i15, jxbVar12, eVar3, pgeVar, new Object[0]);
                    break;
                }
                break;
            case 24:
                hba hbaVar = (hba) this.b;
                File file = (File) this.c;
                pm.h3(new kx9(hbaVar, hbaVar.z(file.toString(), null, false), (z77) this.d, file, (waa) this.e, (String) this.f, (byte) 5));
                break;
            case 25:
                hba hbaVar2 = (hba) this.b;
                cba cbaVar = (cba) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                y6b y6bVar = (y6b) this.f;
                if (((bba) cbaVar.d.get(0)).f != null) {
                    cbaVar.b();
                } else {
                    hbaVar2.I.putAll(hashMap);
                    hbaVar2.J.put(str6, cbaVar);
                    hba hbaVar3 = cbaVar.o;
                    hbaVar3.getNotificationCenter().k(ws7.y1, cbaVar.e);
                    cbaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = cbaVar.d;
                    int size4 = arrayList16.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        hbaVar3.getFileLoader().k0(false, 67108864, ((bba) arrayList16.get(i16)).a, true);
                    }
                    hbaVar2.getNotificationCenter().k(ws7.x1, str6);
                    y6bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return;
                }
            case 26:
                hba hbaVar4 = (hba) this.b;
                waa waaVar = (waa) this.c;
                File file2 = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                z77 z77Var2 = (z77) this.f;
                waaVar.l = null;
                waaVar.m.k.attachPath = file2.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        waaVar.g = photoSize;
                        waaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(z77Var2.k);
                hbaVar4.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, z77Var2.r1 ? 1 : 0, 0L);
                waaVar.p = true;
                hbaVar4.L(waaVar, -1);
                hbaVar4.getNotificationCenter().k(51, waaVar.m.k);
                break;
            case 27:
                joa joaVar = (joa) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                jxb jxbVar13 = (jxb) this.d;
                HashSet hashSet2 = (HashSet) this.e;
                lea leaVar = (lea) this.f;
                ArrayList arrayList18 = joaVar.c;
                joaVar.f = false;
                int i17 = joaVar.a;
                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                if (!(tLObject9 instanceof g8d)) {
                    if (jxbVar13 != null) {
                        joaVar.g("upload error " + jxbVar13.text);
                        String str7 = jxbVar13.text;
                        if (str7 != null && str7.startsWith("FLOOD_WAIT_")) {
                            joaVar.e = Math.max(60, Utilities.A(jxbVar13.text).intValue()) + currentTime;
                        } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(jxbVar13.text)) {
                            joaVar.d = currentTime + 60;
                        }
                    }
                    objArr = false;
                    if (objArr != false && !joaVar.g) {
                        joaVar.h = false;
                        for (size = arrayList18.size() - 1; size >= 0; size--) {
                            if (hashSet2.contains(((ioa) arrayList18.get(size)).b.event_id)) {
                                arrayList18.remove(size);
                            } else {
                                String str8 = ((ioa) arrayList18.get(size)).b.trigger;
                                if (!"foreground".equals(str8) && !"resume".equals(str8) && !"background".equals(str8)) {
                                    joaVar.h = true;
                                }
                            }
                        }
                        joaVar.j();
                    }
                    if (leaVar == null) {
                        leaVar.run();
                        break;
                    } else if (objArr != false) {
                        joaVar.l();
                        break;
                    }
                } else {
                    joaVar.d = 0;
                    gg7.w1(i17).d4((g8d) tLObject9, false);
                }
                objArr = true;
                if (objArr != false) {
                    joaVar.h = false;
                    while (size >= 0) {
                    }
                    joaVar.j();
                }
                if (leaVar == null) {
                }
                break;
            case 28:
                a();
                break;
            default:
                l0b l0bVar = (l0b) this.b;
                jxb jxbVar14 = (jxb) this.c;
                ye2 ye2Var = (ye2) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                u2c u2cVar = (u2c) this.f;
                if (jxbVar14 != null) {
                    ye2Var.a(Boolean.FALSE, jxbVar14.text);
                    break;
                } else {
                    if (tLObject10 instanceof hqd) {
                        hqd hqdVar = (hqd) tLObject10;
                        hqdVar.invoice.recurring = true;
                        gg7.w1(l0bVar.a).o4(hqdVar.users, false);
                        mVar = new m(hqdVar, u2cVar, null);
                    } else if (tLObject10 instanceof lqd) {
                        mVar = new m((lqd) tLObject10);
                    }
                    if (mVar != null) {
                        mVar.d1 = new uv9(ye2Var, (byte) 21);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (pm.w1(R)) {
                                uh0 uh0Var = new uh0();
                                uh0Var.a = true;
                                R.showAsSheet(mVar, uh0Var);
                                break;
                            } else {
                                R.presentFragment(mVar);
                                break;
                            }
                        }
                    } else {
                        ye2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ li7(vu7 vu7Var, ArrayList arrayList, bm6 bm6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 2;
        this.b = vu7Var;
        this.c = arrayList;
        this.f = bm6Var;
        this.d = arrayList2;
        this.e = collection;
    }

    public /* synthetic */ li7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}

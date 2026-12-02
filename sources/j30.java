// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioDeviceInfo;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        s01 s01Var = (s01) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (s01Var.g) {
            z = s01Var.h;
        }
        if (z) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[LOOP:3: B:44:0x00db->B:45:0x00dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019d A[LOOP:7: B:89:0x019b->B:90:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01be  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        g00 g00Var;
        int i;
        int i2;
        cw0 cw0Var;
        gv0 gv0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        j01 j01Var;
        int size4;
        int i6;
        int size5;
        int i7;
        int size6;
        Iterator it2;
        int i8;
        HashMap hashMap;
        boolean z;
        int i9 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                r30 r30Var = (r30) this.b;
                File file = (File) this.c;
                synchronized (r30Var.m) {
                    while (true) {
                        int size7 = r30Var.m.size();
                        ArrayList arrayList = r30Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                r30Var.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 1:
                ni2 ni2Var = (ni2) this.b;
                String str = (String) this.c;
                y30 y30Var = (y30) ni2Var.c;
                String str2 = mhc.a;
                kb3 kb3Var = ((t74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1012, new jb3(U, str, (byte) 1));
                return;
            case 2:
                ni2 ni2Var2 = (ni2) this.b;
                sl2 sl2Var = (sl2) this.c;
                y30 y30Var2 = (y30) ni2Var2.c;
                String str3 = mhc.a;
                ((t74) y30Var2).a.F.M(sl2Var);
                return;
            case 3:
                p40 p40Var = (p40) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (p40Var.d == null || (g00Var = ((w40) p40Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) g00Var.s)) {
                    return;
                }
                g00Var.s = audioDeviceInfo;
                Context context = (Context) g00Var.b;
                a00 a00Var = (a00) g00Var.w;
                List m = g00Var.m();
                de9 de9Var = d00.e;
                g00Var.n(d00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a00Var, audioDeviceInfo, m));
                return;
            case 4:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                g70 g70Var = (g70) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    g70Var.getMessagesController().V4(g70Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (g70Var.Z() > 0) {
                    m00.v(ue6.a0("AutodeleteTimerEnabledForChats", null, 2131753763, ue6.c0(g70Var.Z() * 60), ue6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), p31.b0(g70Var), R.raw.fire_on, 36);
                    return;
                } else {
                    p31.b0(g70Var).Q(R.raw.fire_off, 36, ue6.a0("AutodeleteTimerDisabledForChats", null, 2131753764, ue6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 5:
                ow4 ow4Var = (ow4) this.b;
                Object apply = ((s74) this.c).apply(ow4Var.f);
                ow4Var.f = apply;
                je0 je0Var = new je0(ow4Var, apply, (byte) 1);
                amb ambVar = (amb) ow4Var.c;
                if (ambVar.a.getLooper().getThread().isAlive()) {
                    ambVar.e(je0Var);
                    return;
                }
                return;
            case 6:
                zh0 zh0Var = (zh0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    zh0Var.j = false;
                    or7.e().k(or7.T4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(zh0Var.d)) {
                    try {
                        new File(zh0Var.d).delete();
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                zh0Var.d = file3.getAbsolutePath();
                zh0Var.f();
                zh0Var.k = 1.0f;
                zh0Var.j = false;
                or7.e().k(or7.T4, new Object[0]);
                return;
            case 7:
                ak0 ak0Var = (ak0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = ak0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    ak0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    ak0Var.c = yj0.b(contactbirthdays);
                    fg7.s1(i11).j4(contactbirthdays.users, false);
                    vi7.a0(i11).n1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = fg7.s1(i11).Y3.edit();
                    edit.putLong("bday_check", ak0Var.b);
                    zj0 zj0Var = new zj0();
                    zj0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(zj0Var.getObjectSize());
                    zj0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    or7.f(i11).k(or7.j5, new Object[0]);
                    ak0Var.e = false;
                    return;
                }
                return;
            case 8:
                vi7 vi7Var = (vi7) this.b;
                vhc vhcVar = (vhc) this.c;
                HashMap h0 = vi7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                gl.d3(new yf(vhcVar, h0, (byte) 1));
                return;
            case 9:
                ((m7a) this.b).a((ArrayList) this.c);
                return;
            case 10:
                ((eo0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((z55) this.b).a((ArrayList) this.c);
                return;
            case 12:
                h31 I = p31.b0((ov1) this.b).I(R.raw.stars_send, ue6.M0(2131744736, null), gl.T2(ue6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 13:
                or7.f(dgc.t0).k(or7.W2, ((lo0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 14:
                wo0 wo0Var = (wo0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                wo0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
                }
                wo0Var.i0.animate().cancel();
                wo0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(wo0Var, (byte) 23));
                wo0Var.I0(true);
                wo0Var.J0(true);
                wo0Var.H0(null);
                return;
            case 15:
                vr0 vr0Var = (vr0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = vr0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((rab) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    vr0Var.r.e(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 16:
                tt0 tt0Var = (tt0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = tt0Var.a;
                ArrayList arrayList4 = tt0Var.e;
                tt0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    fg7.s1(i13).j4(connectedstarrefbots.users, false);
                    if (tt0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    tt0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    tt0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= tt0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    tt0Var.h = true;
                    tt0Var.d = true;
                }
                tt0Var.g = false;
                or7 f = or7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(tt0Var.b);
                f.k(or7.N3, objArr);
                return;
            case 17:
                ut0 ut0Var = (ut0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = ut0Var.a;
                ArrayList arrayList5 = ut0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    fg7.s1(i14).j4(suggestedstarrefbots.users, false);
                    if (ut0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    ut0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    ut0Var.j = suggestedstarrefbots.next_offset;
                    ut0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= ut0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    ut0Var.i = true;
                    ut0Var.d = true;
                }
                ut0Var.h = false;
                or7 f2 = or7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(ut0Var.b);
                f2.k(or7.M3, objArr2);
                return;
            case 18:
                cw0 cw0Var2 = (cw0) this.b;
                aw0 aw0Var = (aw0) this.c;
                fp0 fp0Var = cw0Var2.k0;
                fp0Var.f = true;
                fp0Var.i();
                cw0Var2.s(aw0Var);
                return;
            case 19:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (cw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (gv0Var = cw0Var.c) == null) {
                    return;
                }
                gv0Var.f(arrayList6);
                return;
            case 20:
                ix0 ix0Var = (ix0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                ix0Var.g(botappsettings, true);
                return;
            case 21:
                ix0 ix0Var2 = (ix0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ix0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    ix0Var2.m(false);
                    return;
                } else {
                    gl.e3(ix0Var2.v0, 60000L);
                    return;
                }
            case 22:
                ix0 ix0Var3 = (ix0) this.b;
                h31 Q = new p31(ix0Var3.r0, ix0Var3.G).Q(R.raw.contact_check, 36, gl.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 23:
                j01 j01Var2 = (j01) this.b;
                zz0 zz0Var = (zz0) this.c;
                if (j01Var2.d.get(Long.valueOf(zz0Var.a)) == zz0Var && zz0Var.h == null && j01Var2.c == 2) {
                    j01Var2.p(zz0Var);
                    return;
                }
                return;
            case 24:
                j01 j01Var3 = (j01) this.b;
                e01 e01Var = (e01) this.c;
                if (j01Var3.P.contains(e01Var)) {
                    j01Var3.q(e01Var);
                    return;
                }
                return;
            case 25:
                s01 s01Var = (s01) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                q01 q01Var = s01Var.i;
                q01Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new sa((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    g01 g01Var = (g01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((g01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!q01Var.d.contains(str5)) {
                                Long l = (Long) q01Var.g.get(str5);
                                q01Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                q01Var.j.remove(str5);
                            }
                        }
                        q01Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(q01Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = q01Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    q01Var.h.remove(str6);
                                    q01Var.i.remove(str6);
                                    q01Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(q01Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                q01Var.g.remove(str7);
                            }
                        }
                        j01Var = s01Var.d;
                        ArrayList arrayList11 = j01Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = j01Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            g01 g01Var2 = (g01) obj5;
                            hashMap2.put(g01Var2.a, Integer.valueOf(g01Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            g01 g01Var3 = (g01) obj6;
                            Integer num = (Integer) hashMap2.get(g01Var3.a);
                            if (num != null && g01Var3.b > num.intValue()) {
                                String str8 = g01Var3.a;
                                yz0 yz0Var = j01Var.a;
                                int indexOf = arrayList12.indexOf(j01Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = j01Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    d01 d01Var = j01Var.L;
                                    if (d01Var != null && d01Var.b > yz0Var.h()) {
                                        arrayList13.add((f01) j01Var.L.e);
                                    }
                                    arrayList13.addAll(j01Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        f01 f01Var = (f01) obj7;
                                        ArrayList arrayList14 = f01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            i01 i01Var = (i01) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (i01Var.a.equals(str8) && i01Var.c < i16) {
                                                e01 e01Var2 = new e01(f01Var, str8, i01Var.b, i16);
                                                arrayList11.add(e01Var2);
                                                j01Var.q(e01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = zo8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    yz0Var.c(p.toString());
                                    size5 = i8;
                                    z2 = z;
                                    hashMap2 = hashMap;
                                    i9 = 0;
                                }
                            }
                            i8 = size5;
                            hashMap = hashMap2;
                            z = z2;
                            size5 = i8;
                            z2 = z;
                            hashMap2 = hashMap;
                            i9 = 0;
                        }
                        for (size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                            if (j01Var.l(((e01) arrayList11.get(size6)).b) == null) {
                                j01Var.f((e01) arrayList11.remove(size6));
                            }
                        }
                        it2 = j01Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((zz0) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                h01 h01Var = (h01) ((Map.Entry) it3.next()).getValue();
                                if (j01Var.l(h01Var.a) == null) {
                                    j01Var.g(h01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (j01Var.c != 2) {
                            j01Var.j();
                            j01Var.w();
                            return;
                        }
                        return;
                    }
                    if (g01Var.b >= 1 && !q01Var.c.contains(g01Var.a)) {
                        hashSet.add(g01Var.a);
                    }
                }
                HashSet hashSet22 = new HashSet();
                size = arrayList7.size();
                i3 = 0;
                while (i3 < size) {
                }
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                q01Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(q01Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(q01Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                j01Var = s01Var.d;
                ArrayList arrayList112 = j01Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = j01Var.H;
                size4 = arrayList122.size();
                i6 = 0;
                while (i6 < size4) {
                }
                arrayList122.clear();
                arrayList122.addAll(arrayList7);
                size5 = arrayList122.size();
                i7 = 0;
                while (i7 < size5) {
                }
                while (size6 >= 0) {
                }
                it2 = j01Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (j01Var.c != 2) {
                }
                break;
            case 26:
                a();
                return;
            case 27:
                ((b01) this.b).b((a01) this.c);
                return;
            case 28:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                yzd.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    yzd.d.put(longSparseArray.keyAt(i20), (z01) longSparseArray.valueAt(i20));
                }
                yzd.b = true;
                yzd.a = false;
                ArrayList arrayList16 = yzd.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((vhc) obj9).a(arrayList15);
                    }
                    yzd.e = null;
                    return;
                }
                return;
            default:
                h31 h31Var = (h31) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                h31Var.o = true;
                l21 l21Var = h31Var.e;
                if (l21Var instanceof m21) {
                    m21 m21Var = (m21) l21Var;
                    m21Var.b.setText(charSequence);
                    gl.Q3(m21Var.d, false, false);
                    gl.Q3(m21Var.b, true, false);
                }
                h31Var.i(true);
                return;
        }
    }
}

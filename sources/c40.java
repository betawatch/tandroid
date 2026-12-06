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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        k11 k11Var = (k11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (k11Var.g) {
            z = k11Var.h;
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
        z00 z00Var;
        int i;
        int i2;
        uw0 uw0Var;
        yv0 yv0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        b11 b11Var;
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
                k40 k40Var = (k40) this.b;
                File file = (File) this.c;
                synchronized (k40Var.m) {
                    while (true) {
                        int size7 = k40Var.m.size();
                        ArrayList arrayList = k40Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                k40Var.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 1:
                fj2 fj2Var = (fj2) this.b;
                String str = (String) this.c;
                r40 r40Var = (r40) fj2Var.c;
                String str2 = dkc.a;
                ic3 ic3Var = ((s84) r40Var).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1012, new hc3(U, str, (byte) 1));
                return;
            case 2:
                fj2 fj2Var2 = (fj2) this.b;
                km2 km2Var = (km2) this.c;
                r40 r40Var2 = (r40) fj2Var2.c;
                String str3 = dkc.a;
                ((s84) r40Var2).a.F.I(km2Var);
                return;
            case 3:
                i50 i50Var = (i50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (i50Var.d == null || (z00Var = ((p50) i50Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) z00Var.s)) {
                    return;
                }
                z00Var.s = audioDeviceInfo;
                Context context = (Context) z00Var.b;
                t00 t00Var = (t00) z00Var.w;
                List m = z00Var.m();
                ig9 ig9Var = w00.e;
                z00Var.n(w00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), t00Var, audioDeviceInfo, m));
                return;
            case 4:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                z70 z70Var = (z70) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    z70Var.getMessagesController().W4(z70Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (z70Var.Z() > 0) {
                    f10.v(fg6.a0("AutodeleteTimerEnabledForChats", null, 2131753763, fg6.c0(z70Var.Z() * 60), fg6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), h41.b0(z70Var), R.raw.fire_on, 36);
                    return;
                } else {
                    h41.b0(z70Var).Q(R.raw.fire_off, 36, fg6.a0("AutodeleteTimerDisabledForChats", null, 2131753764, fg6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 5:
                yx4 yx4Var = (yx4) this.b;
                Object apply = ((r84) this.c).apply(yx4Var.f);
                yx4Var.f = apply;
                cf0 cf0Var = new cf0(yx4Var, apply, (byte) 1);
                oob oobVar = (oob) yx4Var.c;
                if (oobVar.a.getLooper().getThread().isAlive()) {
                    oobVar.e(cf0Var);
                    return;
                }
                return;
            case 6:
                si0 si0Var = (si0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    si0Var.j = false;
                    yt7.e().k(yt7.V4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(si0Var.d)) {
                    try {
                        new File(si0Var.d).delete();
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                si0Var.d = file3.getAbsolutePath();
                si0Var.f();
                si0Var.k = 1.0f;
                si0Var.j = false;
                yt7.e().k(yt7.V4, new Object[0]);
                return;
            case 7:
                tk0 tk0Var = (tk0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = tk0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    tk0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    tk0Var.c = rk0.b(contactbirthdays);
                    qh7.s1(i11).k4(contactbirthdays.users, false);
                    gk7.a0(i11).o1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = qh7.s1(i11).a4.edit();
                    edit.putLong("bday_check", tk0Var.b);
                    sk0 sk0Var = new sk0();
                    sk0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(sk0Var.getObjectSize());
                    sk0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    yt7.f(i11).k(yt7.l5, new Object[0]);
                    tk0Var.e = false;
                    return;
                }
                return;
            case 8:
                gk7 gk7Var = (gk7) this.b;
                mkc mkcVar = (mkc) this.c;
                HashMap h0 = gk7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                ul.e3(new ng(mkcVar, h0, (byte) 1));
                return;
            case 9:
                ((t9a) this.b).a((ArrayList) this.c);
                return;
            case 10:
                ((wo0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((j75) this.b).a((ArrayList) this.c);
                return;
            case 12:
                z31 I = h41.b0((gw1) this.b).I(R.raw.stars_send, fg6.M0(2131744691, null), ul.U2(fg6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 13:
                yt7.f(uic.t0).k(yt7.Y2, ((dp0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 14:
                op0 op0Var = (op0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                op0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    op0Var.getMessagesController().G0().b(op0Var.S, op0Var.U, new fp0(op0Var, (byte) 0));
                }
                op0Var.i0.animate().cancel();
                op0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(op0Var, (byte) 23));
                op0Var.I0(true);
                op0Var.J0(true);
                op0Var.H0(null);
                return;
            case 15:
                ns0 ns0Var = (ns0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = ns0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((idb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    ns0Var.r.e(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 16:
                lu0 lu0Var = (lu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = lu0Var.a;
                ArrayList arrayList4 = lu0Var.e;
                lu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    qh7.s1(i13).k4(connectedstarrefbots.users, false);
                    if (lu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    lu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    lu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= lu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    lu0Var.h = true;
                    lu0Var.d = true;
                }
                lu0Var.g = false;
                yt7 f = yt7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(lu0Var.b);
                f.k(yt7.P3, objArr);
                return;
            case 17:
                mu0 mu0Var = (mu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = mu0Var.a;
                ArrayList arrayList5 = mu0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    qh7.s1(i14).k4(suggestedstarrefbots.users, false);
                    if (mu0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    mu0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    mu0Var.j = suggestedstarrefbots.next_offset;
                    mu0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= mu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    mu0Var.i = true;
                    mu0Var.d = true;
                }
                mu0Var.h = false;
                yt7 f2 = yt7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(mu0Var.b);
                f2.k(yt7.O3, objArr2);
                return;
            case 18:
                uw0 uw0Var2 = (uw0) this.b;
                sw0 sw0Var = (sw0) this.c;
                xp0 xp0Var = uw0Var2.k0;
                xp0Var.f = true;
                xp0Var.i();
                uw0Var2.s(sw0Var);
                return;
            case 19:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (uw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (yv0Var = uw0Var.c) == null) {
                    return;
                }
                yv0Var.f(arrayList6);
                return;
            case 20:
                ay0 ay0Var = (ay0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                ay0Var.g(botappsettings, true);
                return;
            case 21:
                ay0 ay0Var2 = (ay0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ay0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    ay0Var2.m(false);
                    return;
                } else {
                    ul.f3(ay0Var2.v0, 60000L);
                    return;
                }
            case 22:
                ay0 ay0Var3 = (ay0) this.b;
                z31 Q = new h41(ay0Var3.r0, ay0Var3.G).Q(R.raw.contact_check, 36, ul.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 23:
                b11 b11Var2 = (b11) this.b;
                r01 r01Var = (r01) this.c;
                if (b11Var2.d.get(Long.valueOf(r01Var.a)) == r01Var && r01Var.h == null && b11Var2.c == 2) {
                    b11Var2.p(r01Var);
                    return;
                }
                return;
            case 24:
                b11 b11Var3 = (b11) this.b;
                w01 w01Var = (w01) this.c;
                if (b11Var3.P.contains(w01Var)) {
                    b11Var3.q(w01Var);
                    return;
                }
                return;
            case 25:
                k11 k11Var = (k11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                i11 i11Var = k11Var.i;
                i11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new va((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    y01 y01Var = (y01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((y01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!i11Var.d.contains(str5)) {
                                Long l = (Long) i11Var.g.get(str5);
                                i11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                i11Var.j.remove(str5);
                            }
                        }
                        i11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(i11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = i11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    i11Var.h.remove(str6);
                                    i11Var.i.remove(str6);
                                    i11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(i11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                i11Var.g.remove(str7);
                            }
                        }
                        b11Var = k11Var.d;
                        ArrayList arrayList11 = b11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = b11Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            y01 y01Var2 = (y01) obj5;
                            hashMap2.put(y01Var2.a, Integer.valueOf(y01Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            y01 y01Var3 = (y01) obj6;
                            Integer num = (Integer) hashMap2.get(y01Var3.a);
                            if (num != null && y01Var3.b > num.intValue()) {
                                String str8 = y01Var3.a;
                                q01 q01Var = b11Var.a;
                                int indexOf = arrayList12.indexOf(b11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = b11Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    v01 v01Var = b11Var.L;
                                    if (v01Var != null && v01Var.b > q01Var.h()) {
                                        arrayList13.add((x01) b11Var.L.e);
                                    }
                                    arrayList13.addAll(b11Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        x01 x01Var = (x01) obj7;
                                        ArrayList arrayList14 = x01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            a11 a11Var = (a11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (a11Var.a.equals(str8) && a11Var.c < i16) {
                                                w01 w01Var2 = new w01(x01Var, str8, a11Var.b, i16);
                                                arrayList11.add(w01Var2);
                                                b11Var.q(w01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = er8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    q01Var.a(p.toString());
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
                            if (b11Var.l(((w01) arrayList11.get(size6)).b) == null) {
                                b11Var.f((w01) arrayList11.remove(size6));
                            }
                        }
                        it2 = b11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((r01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                z01 z01Var = (z01) ((Map.Entry) it3.next()).getValue();
                                if (b11Var.l(z01Var.a) == null) {
                                    b11Var.g(z01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (b11Var.c != 2) {
                            b11Var.j();
                            b11Var.w();
                            return;
                        }
                        return;
                    }
                    if (y01Var.b >= 1 && !i11Var.c.contains(y01Var.a)) {
                        hashSet.add(y01Var.a);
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
                i11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(i11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(i11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                b11Var = k11Var.d;
                ArrayList arrayList112 = b11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = b11Var.H;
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
                it2 = b11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (b11Var.c != 2) {
                }
                break;
            case 26:
                a();
                return;
            case 27:
                ((t01) this.b).b((s01) this.c);
                return;
            case 28:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                s2e.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    s2e.d.put(longSparseArray.keyAt(i20), (r11) longSparseArray.valueAt(i20));
                }
                s2e.b = true;
                s2e.a = false;
                ArrayList arrayList16 = s2e.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((mkc) obj9).a(arrayList15);
                    }
                    s2e.e = null;
                    return;
                }
                return;
            default:
                z31 z31Var = (z31) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                z31Var.o = true;
                d31 d31Var = z31Var.e;
                if (d31Var instanceof e31) {
                    e31 e31Var = (e31) d31Var;
                    e31Var.b.setText(charSequence);
                    ul.R3(e31Var.d, false, false);
                    ul.R3(e31Var.b, true, false);
                }
                z31Var.i(true);
                return;
        }
    }
}

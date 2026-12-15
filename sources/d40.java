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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class d40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        p11 p11Var = (p11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (p11Var.g) {
            z = p11Var.h;
        }
        if (z) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8 A[LOOP:3: B:39:0x00b6->B:40:0x00b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0178 A[LOOP:7: B:84:0x0176->B:85:0x0178, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        e10 e10Var;
        int i;
        int i2;
        zw0 zw0Var;
        cw0 cw0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        g11 g11Var;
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
                q40 q40Var = (q40) this.b;
                File file = (File) this.c;
                synchronized (q40Var.m) {
                    while (true) {
                        int size7 = q40Var.m.size();
                        ArrayList arrayList = q40Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                q40Var.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 1:
                q40 q40Var2 = (q40) this.b;
                Throwable th = (Throwable) this.c;
                q40Var2.getClass();
                q40Var2.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 2:
                vj2 vj2Var = (vj2) this.b;
                String str = (String) this.c;
                x40 x40Var = (x40) vj2Var.c;
                String str2 = gmc.a;
                zc3 zc3Var = ((j94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1012, new yc3(U, str, (byte) 1));
                return;
            case 3:
                vj2 vj2Var2 = (vj2) this.b;
                bn2 bn2Var = (bn2) this.c;
                x40 x40Var2 = (x40) vj2Var2.c;
                String str3 = gmc.a;
                ((j94) x40Var2).a.F.J(bn2Var);
                return;
            case 4:
                o50 o50Var = (o50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (o50Var.d == null || (e10Var = ((v50) o50Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) e10Var.s)) {
                    return;
                }
                e10Var.s = audioDeviceInfo;
                Context context = (Context) e10Var.b;
                y00 y00Var = (y00) e10Var.w;
                List m = e10Var.m();
                fi9 fi9Var = b10.e;
                e10Var.n(b10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var, audioDeviceInfo, m));
                return;
            case 5:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                f80 f80Var = (f80) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    f80Var.getMessagesController().W4(f80Var.a0() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (f80Var.a0() > 0) {
                    o40.w(fi6.a0("AutodeleteTimerEnabledForChats", null, 2131753764, fi6.c0(f80Var.a0() * 60), fi6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), m41.b0(f80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    m41.b0(f80Var).Q(R.raw.fire_off, 36, fi6.a0("AutodeleteTimerDisabledForChats", null, 2131753765, fi6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 6:
                oy4 oy4Var = (oy4) this.b;
                Object apply = ((i94) this.c).apply(oy4Var.f);
                oy4Var.f = apply;
                if0 if0Var = new if0(oy4Var, apply, (byte) 1);
                rqb rqbVar = (rqb) oy4Var.c;
                if (rqbVar.a.getLooper().getThread().isAlive()) {
                    rqbVar.e(if0Var);
                    return;
                }
                return;
            case 7:
                yi0 yi0Var = (yi0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    yi0Var.j = false;
                    ov7.e().k(ov7.V4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(yi0Var.d)) {
                    try {
                        new File(yi0Var.d).delete();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                yi0Var.d = file3.getAbsolutePath();
                yi0Var.f();
                yi0Var.k = 1.0f;
                yi0Var.j = false;
                ov7.e().k(ov7.V4, new Object[0]);
                return;
            case 8:
                zk0 zk0Var = (zk0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = zk0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    zk0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    zk0Var.c = xk0.b(contactbirthdays);
                    ij7.s1(i11).k4(contactbirthdays.users, false);
                    wl7.a0(i11).p1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = ij7.s1(i11).a4.edit();
                    edit.putLong("bday_check", zk0Var.b);
                    yk0 yk0Var = new yk0();
                    yk0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(yk0Var.getObjectSize());
                    yk0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    ov7.f(i11).k(ov7.l5, new Object[0]);
                    zk0Var.e = false;
                    return;
                }
                return;
            case 9:
                wl7 wl7Var = (wl7) this.b;
                qmc qmcVar = (qmc) this.c;
                HashMap h0 = wl7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                bm.f3(new tg(qmcVar, h0, (byte) 1));
                return;
            case 10:
                ((lba) this.b).a((ArrayList) this.c);
                return;
            case 11:
                ((cp0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((j85) this.b).a((ArrayList) this.c);
                return;
            case 13:
                e41 I = m41.b0((gw1) this.b).I(R.raw.stars_send, fi6.M0(2131744652, null), bm.V2(fi6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 14:
                ov7.f(wkc.t0).k(ov7.Y2, ((jp0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 15:
                up0 up0Var = (up0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                up0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
                }
                up0Var.i0.animate().cancel();
                up0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(up0Var, (byte) 23));
                up0Var.J0(true);
                up0Var.K0(true);
                up0Var.I0(null);
                return;
            case 16:
                ts0 ts0Var = (ts0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = ts0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((lfb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    ts0Var.r.f(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 17:
                qu0 qu0Var = (qu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = qu0Var.a;
                ArrayList arrayList4 = qu0Var.e;
                qu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    ij7.s1(i13).k4(connectedstarrefbots.users, false);
                    if (qu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    qu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    qu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= qu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    qu0Var.h = true;
                    qu0Var.d = true;
                }
                qu0Var.g = false;
                ov7 f = ov7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(qu0Var.b);
                f.k(ov7.P3, objArr);
                return;
            case 18:
                ru0 ru0Var = (ru0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = ru0Var.a;
                ArrayList arrayList5 = ru0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    ij7.s1(i14).k4(suggestedstarrefbots.users, false);
                    if (ru0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    ru0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    ru0Var.j = suggestedstarrefbots.next_offset;
                    ru0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= ru0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    ru0Var.i = true;
                    ru0Var.d = true;
                }
                ru0Var.h = false;
                ov7 f2 = ov7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(ru0Var.b);
                f2.k(ov7.O3, objArr2);
                return;
            case 19:
                zw0 zw0Var2 = (zw0) this.b;
                ww0 ww0Var = (ww0) this.c;
                dq0 dq0Var = zw0Var2.k0;
                dq0Var.f = true;
                dq0Var.i();
                zw0Var2.s(ww0Var);
                return;
            case 20:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (zw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (cw0Var = zw0Var.c) == null) {
                    return;
                }
                cw0Var.f(arrayList6);
                return;
            case 21:
                fy0 fy0Var = (fy0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                fy0Var.g(botappsettings, true);
                return;
            case 22:
                fy0 fy0Var2 = (fy0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (fy0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    fy0Var2.m(false);
                    return;
                } else {
                    bm.g3(fy0Var2.v0, 60000L);
                    return;
                }
            case 23:
                fy0 fy0Var3 = (fy0) this.b;
                e41 Q = new m41(fy0Var3.r0, fy0Var3.G).Q(R.raw.contact_check, 36, bm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 24:
                g11 g11Var2 = (g11) this.b;
                w01 w01Var = (w01) this.c;
                if (g11Var2.d.get(Long.valueOf(w01Var.a)) == w01Var && w01Var.h == null && g11Var2.c == 2) {
                    g11Var2.p(w01Var);
                    return;
                }
                return;
            case 25:
                g11 g11Var3 = (g11) this.b;
                b11 b11Var = (b11) this.c;
                if (g11Var3.P.contains(b11Var)) {
                    g11Var3.q(b11Var);
                    return;
                }
                return;
            case 26:
                p11 p11Var = (p11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                n11 n11Var = p11Var.i;
                n11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    d11 d11Var = (d11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((d11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!n11Var.d.contains(str5)) {
                                Long l = (Long) n11Var.g.get(str5);
                                n11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                n11Var.j.remove(str5);
                            }
                        }
                        n11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(n11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = n11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    n11Var.h.remove(str6);
                                    n11Var.i.remove(str6);
                                    n11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(n11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                n11Var.g.remove(str7);
                            }
                        }
                        g11Var = p11Var.d;
                        ArrayList arrayList11 = g11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = g11Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            d11 d11Var2 = (d11) obj5;
                            hashMap2.put(d11Var2.a, Integer.valueOf(d11Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            d11 d11Var3 = (d11) obj6;
                            Integer num = (Integer) hashMap2.get(d11Var3.a);
                            if (num != null && d11Var3.b > num.intValue()) {
                                String str8 = d11Var3.a;
                                v01 v01Var = g11Var.a;
                                int indexOf = arrayList12.indexOf(g11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = g11Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    a11 a11Var = g11Var.L;
                                    if (a11Var != null && a11Var.b > v01Var.h()) {
                                        arrayList13.add((c11) g11Var.L.e);
                                    }
                                    arrayList13.addAll(g11Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        c11 c11Var = (c11) obj7;
                                        ArrayList arrayList14 = c11Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            f11 f11Var = (f11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (f11Var.a.equals(str8) && f11Var.c < i16) {
                                                b11 b11Var2 = new b11(c11Var, str8, f11Var.b, i16);
                                                arrayList11.add(b11Var2);
                                                g11Var.q(b11Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = zs8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    v01Var.a(p.toString());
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
                            if (g11Var.l(((b11) arrayList11.get(size6)).b) == null) {
                                g11Var.f((b11) arrayList11.remove(size6));
                            }
                        }
                        it2 = g11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((w01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                e11 e11Var = (e11) ((Map.Entry) it3.next()).getValue();
                                if (g11Var.l(e11Var.a) == null) {
                                    g11Var.g(e11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (g11Var.c != 2) {
                            g11Var.j();
                            g11Var.w();
                            return;
                        }
                        return;
                    }
                    if (d11Var.b >= 1 && !n11Var.c.contains(d11Var.a)) {
                        hashSet.add(d11Var.a);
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
                n11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(n11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(n11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                g11Var = p11Var.d;
                ArrayList arrayList112 = g11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = g11Var.H;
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
                it2 = g11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (g11Var.c != 2) {
                }
                break;
            case 27:
                a();
                return;
            case 28:
                ((y01) this.b).b((x01) this.c);
                return;
            default:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                w4e.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    w4e.d.put(longSparseArray.keyAt(i20), (w11) longSparseArray.valueAt(i20));
                }
                w4e.b = true;
                w4e.a = false;
                ArrayList arrayList16 = w4e.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((qmc) obj9).a(arrayList15);
                    }
                    w4e.e = null;
                    return;
                }
                return;
        }
    }
}

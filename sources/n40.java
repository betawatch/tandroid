// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioDeviceInfo;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n40(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        f21 f21Var = (f21) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (f21Var.g) {
            z = f21Var.h;
        }
        if (z) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[LOOP:1: B:25:0x0072->B:26:0x0074, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0134 A[LOOP:5: B:70:0x0132->B:71:0x0134, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0155  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        k10 k10Var;
        int i;
        int i2;
        nx0 nx0Var;
        qw0 qw0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        w11 w11Var;
        int size4;
        int i6;
        int size5;
        int i7;
        int size6;
        Iterator it2;
        int i8;
        HashMap hashMap;
        boolean z;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                a50 a50Var = (a50) this.b;
                File file = (File) this.c;
                synchronized (a50Var.m) {
                    int i9 = 0;
                    while (true) {
                        int size7 = a50Var.m.size();
                        ArrayList arrayList = a50Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                a50Var.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 1:
                a50 a50Var2 = (a50) this.b;
                Throwable th = (Throwable) this.c;
                a50Var2.getClass();
                a50Var2.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 2:
                yk2 yk2Var = (yk2) this.b;
                String str = (String) this.c;
                h50 h50Var = (h50) yk2Var.c;
                String str2 = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1012, new ie3(U, str, (byte) 5));
                return;
            case 3:
                yk2 yk2Var2 = (yk2) this.b;
                eo2 eo2Var = (eo2) this.c;
                h50 h50Var2 = (h50) yk2Var2.c;
                String str3 = ovc.a;
                ((pc4) h50Var2).a.F.J(eo2Var);
                return;
            case 4:
                z50 z50Var = (z50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (z50Var.d == null || (k10Var = ((g60) z50Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) k10Var.s)) {
                    return;
                }
                k10Var.s = audioDeviceInfo;
                Context context = (Context) k10Var.b;
                e10 e10Var = (e10) k10Var.w;
                List m = k10Var.m();
                hp9 hp9Var = h10.e;
                k10Var.n(h10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e10Var, audioDeviceInfo, m));
                return;
            case 5:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                q80 q80Var = (q80) o1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    q80Var.getMessagesController().W4(q80Var.g0() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (q80Var.g0() > 0) {
                    y40.w(on6.a0("AutodeleteTimerEnabledForChats", null, 2131753764, on6.c0(q80Var.g0() * 60), on6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), d51.b0(q80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    d51.b0(q80Var).Q(R.raw.fire_off, 36, on6.a0("AutodeleteTimerDisabledForChats", null, 2131753765, on6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 6:
                u25 u25Var = (u25) this.b;
                Object apply = ((h05) this.c).apply(u25Var.f);
                u25Var.f = apply;
                tf0 tf0Var = new tf0(u25Var, apply, (byte) 1);
                fzb fzbVar = (fzb) u25Var.c;
                if (fzbVar.a.getLooper().getThread().isAlive()) {
                    fzbVar.f(tf0Var);
                    return;
                }
                return;
            case 7:
                ((ai0) this.b).d.c(kyc.a((Exception) this.c, -9223372036854775807L));
                return;
            case 8:
                kj0 kj0Var = (kj0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    kj0Var.j = false;
                    v18.e().k(v18.V4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(kj0Var.d)) {
                    try {
                        new File(kj0Var.d).delete();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                kj0Var.d = file3.getAbsolutePath();
                kj0Var.f();
                kj0Var.k = 1.0f;
                kj0Var.j = false;
                v18.e().k(v18.V4, new Object[0]);
                return;
            case 9:
                kl0 kl0Var = (kl0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = kl0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    kl0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    kl0Var.c = il0.b(contactbirthdays);
                    ep7.s1(i11).k4(contactbirthdays.users, false);
                    sr7.a0(i11).q1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = ep7.s1(i11).d4.edit();
                    edit.putLong("bday_check", kl0Var.b);
                    jl0 jl0Var = new jl0();
                    jl0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(jl0Var.getObjectSize());
                    jl0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    v18.f(i11).k(v18.l5, new Object[0]);
                    kl0Var.e = false;
                    return;
                }
                return;
            case 10:
                sr7 sr7Var = (sr7) this.b;
                yvc yvcVar = (yvc) this.c;
                HashMap h0 = sr7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                cm.f3(new ug(yvcVar, h0, (byte) 1));
                return;
            case 11:
                ((kja) this.b).a((ArrayList) this.c);
                return;
            case 12:
                ((sp0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 13:
                ((cd5) this.b).a((ArrayList) this.c);
                return;
            case 14:
                w41 I = d51.b0((zw1) this.b).I(R.raw.stars_send, on6.M0(2131744616, null), cm.V2(on6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 15:
                v18.f(ztc.w0).k(v18.Y2, ((zp0) this.b).V1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 16:
                kq0 kq0Var = (kq0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                kq0Var.X = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    kq0Var.getMessagesController().G0().b(kq0Var.V, kq0Var.X, new bq0(kq0Var, (byte) 0));
                }
                kq0Var.l0.animate().cancel();
                kq0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(kq0Var, (byte) 23));
                kq0Var.Q0(true);
                kq0Var.R0(true);
                kq0Var.P0(null);
                return;
            case 17:
                ht0 ht0Var = (ht0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = ht0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((inb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    ht0Var.r.f(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 18:
                ev0 ev0Var = (ev0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = ev0Var.a;
                ArrayList arrayList4 = ev0Var.e;
                ev0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    ep7.s1(i13).k4(connectedstarrefbots.users, false);
                    if (ev0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    ev0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    ev0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= ev0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    ev0Var.h = true;
                    ev0Var.d = true;
                }
                ev0Var.g = false;
                v18 f = v18.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(ev0Var.b);
                f.k(v18.P3, objArr);
                return;
            case 19:
                fv0 fv0Var = (fv0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = fv0Var.a;
                ArrayList arrayList5 = fv0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    ep7.s1(i14).k4(suggestedstarrefbots.users, false);
                    if (fv0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    fv0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    fv0Var.j = suggestedstarrefbots.next_offset;
                    fv0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= fv0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    fv0Var.i = true;
                    fv0Var.d = true;
                }
                fv0Var.h = false;
                v18 f2 = v18.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(fv0Var.b);
                f2.k(240, objArr2);
                return;
            case 20:
                nx0 nx0Var2 = (nx0) this.b;
                kx0 kx0Var = (kx0) this.c;
                tq0 tq0Var = nx0Var2.n0;
                tq0Var.f = true;
                tq0Var.i();
                nx0Var2.s(kx0Var);
                return;
            case 21:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (nx0Var = botWebViewContainer$BotWebViewProxy.a) == null || (qw0Var = nx0Var.c) == null) {
                    return;
                }
                qw0Var.f(arrayList6);
                return;
            case 22:
                ty0 ty0Var = (ty0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                ty0Var.g(botappsettings, true);
                return;
            case 23:
                ty0 ty0Var2 = (ty0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ty0Var2.h0) {
                    return;
                }
                if (tL_error != null) {
                    ty0Var2.m(false);
                    return;
                } else {
                    cm.g3(ty0Var2.y0, 60000L);
                    return;
                }
            case 24:
                ty0 ty0Var3 = (ty0) this.b;
                w41 Q = new d51(ty0Var3.u0, ty0Var3.J).Q(R.raw.contact_check, 36, cm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 25:
                w11 w11Var2 = (w11) this.b;
                m11 m11Var = (m11) this.c;
                if (w11Var2.d.get(Long.valueOf(m11Var.a)) == m11Var && m11Var.h == null && w11Var2.c == 2) {
                    w11Var2.p(m11Var);
                    return;
                }
                return;
            case 26:
                w11 w11Var3 = (w11) this.b;
                r11 r11Var = (r11) this.c;
                if (w11Var3.P.contains(r11Var)) {
                    w11Var3.q(r11Var);
                    return;
                }
                return;
            case 27:
                f21 f21Var = (f21) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                d21 d21Var = f21Var.i;
                d21Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    t11 t11Var = (t11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((t11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!d21Var.d.contains(str5)) {
                                Long l = (Long) d21Var.g.get(str5);
                                d21Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                d21Var.j.remove(str5);
                            }
                        }
                        d21Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(d21Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = d21Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    d21Var.h.remove(str6);
                                    d21Var.i.remove(str6);
                                    d21Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(d21Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                d21Var.g.remove(str7);
                            }
                        }
                        w11Var = f21Var.d;
                        ArrayList arrayList11 = w11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = w11Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            t11 t11Var2 = (t11) obj5;
                            hashMap2.put(t11Var2.a, Integer.valueOf(t11Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            t11 t11Var3 = (t11) obj6;
                            Integer num = (Integer) hashMap2.get(t11Var3.a);
                            if (num != null && t11Var3.b > num.intValue()) {
                                String str8 = t11Var3.a;
                                l11 l11Var = w11Var.a;
                                int indexOf = arrayList12.indexOf(w11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = w11Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    q11 q11Var = w11Var.L;
                                    if (q11Var != null && q11Var.b > l11Var.h()) {
                                        arrayList13.add((s11) w11Var.L.e);
                                    }
                                    arrayList13.addAll(w11Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = 0;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        s11 s11Var = (s11) obj7;
                                        ArrayList arrayList14 = s11Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            v11 v11Var = (v11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (v11Var.a.equals(str8) && v11Var.c < i16) {
                                                r11 r11Var2 = new r11(s11Var, str8, v11Var.b, i16);
                                                arrayList11.add(r11Var2);
                                                w11Var.q(r11Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = wz8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    l11Var.a(p.toString());
                                    size5 = i8;
                                    z2 = z;
                                    hashMap2 = hashMap;
                                }
                            }
                            i8 = size5;
                            hashMap = hashMap2;
                            z = z2;
                            size5 = i8;
                            z2 = z;
                            hashMap2 = hashMap;
                        }
                        for (size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                            if (w11Var.l(((r11) arrayList11.get(size6)).b) == null) {
                                w11Var.f((r11) arrayList11.remove(size6));
                            }
                        }
                        it2 = w11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((m11) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                u11 u11Var = (u11) ((Map.Entry) it3.next()).getValue();
                                if (w11Var.l(u11Var.a) == null) {
                                    w11Var.g(u11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (w11Var.c != 2) {
                            w11Var.j();
                            w11Var.w();
                            return;
                        }
                        return;
                    }
                    if (t11Var.b >= 1 && !d21Var.c.contains(t11Var.a)) {
                        hashSet.add(t11Var.a);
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
                d21Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(d21Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(d21Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                w11Var = f21Var.d;
                ArrayList arrayList112 = w11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = w11Var.H;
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
                it2 = w11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (w11Var.c != 2) {
                }
                break;
            case 28:
                a();
                return;
            default:
                ((o11) this.b).b((n11) this.c);
                return;
        }
    }
}

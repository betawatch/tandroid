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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        m11 m11Var = (m11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (m11Var.g) {
            z = m11Var.h;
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
        f10 f10Var;
        int i;
        int i2;
        vw0 vw0Var;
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
        d11 d11Var;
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
                String str2 = spc.a;
                uc3 uc3Var = ((j94) x40Var).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1012, new tc3(U, str, (byte) 1));
                return;
            case 3:
                vj2 vj2Var2 = (vj2) this.b;
                zm2 zm2Var = (zm2) this.c;
                x40 x40Var2 = (x40) vj2Var2.c;
                String str3 = spc.a;
                ((j94) x40Var2).a.F.H(zm2Var);
                return;
            case 4:
                o50 o50Var = (o50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (o50Var.d == null || (f10Var = ((v50) o50Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) f10Var.s)) {
                    return;
                }
                f10Var.s = audioDeviceInfo;
                Context context = (Context) f10Var.b;
                z00 z00Var = (z00) f10Var.w;
                List m = f10Var.m();
                gk9 gk9Var = c10.e;
                f10Var.n(c10.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), z00Var, audioDeviceInfo, m));
                return;
            case 5:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                f80 f80Var = (f80) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    f80Var.getMessagesController().Y4(f80Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (f80Var.Z() > 0) {
                    o40.w(wi6.a0("AutodeleteTimerEnabledForChats", null, 2131753764, wi6.c0(f80Var.Z() * 60), wi6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), j41.b0(f80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    j41.b0(f80Var).Q(R.raw.fire_off, 36, wi6.a0("AutodeleteTimerDisabledForChats", null, 2131753765, wi6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 6:
                xy4 xy4Var = (xy4) this.b;
                Object apply = ((i94) this.c).apply(xy4Var.f);
                xy4Var.f = apply;
                if0 if0Var = new if0(xy4Var, apply, (byte) 1);
                ktb ktbVar = (ktb) xy4Var.c;
                if (ktbVar.a.getLooper().getThread().isAlive()) {
                    ktbVar.e(if0Var);
                    return;
                }
                return;
            case 7:
                yi0 yi0Var = (yi0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    yi0Var.j = false;
                    xw7.e().k(xw7.Y4, new Object[0]);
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
                xw7.e().k(xw7.Y4, new Object[0]);
                return;
            case 8:
                yk0 yk0Var = (yk0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = yk0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    yk0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    yk0Var.c = wk0.b(contactbirthdays);
                    pk7.u1(i11).m4(contactbirthdays.users, false);
                    en7.a0(i11).q1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = pk7.u1(i11).a4.edit();
                    edit.putLong("bday_check", yk0Var.b);
                    xk0 xk0Var = new xk0();
                    xk0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(xk0Var.getObjectSize());
                    xk0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    xw7.f(i11).k(xw7.o5, new Object[0]);
                    yk0Var.e = false;
                    return;
                }
                return;
            case 9:
                en7 en7Var = (en7) this.b;
                cqc cqcVar = (cqc) this.c;
                HashMap h0 = en7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                bm.g3(new tg(cqcVar, h0, (byte) 1));
                return;
            case 10:
                ((mda) this.b).a((ArrayList) this.c);
                return;
            case 11:
                ((ap0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((w85) this.b).a((ArrayList) this.c);
                return;
            case 13:
                b41 I = j41.b0((zv1) this.b).I(R.raw.stars_send, wi6.M0(2131744573, null), bm.W2(wi6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 14:
                xw7.f(znc.t0).k(xw7.Y2, ((hp0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 15:
                sp0 sp0Var = (sp0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                sp0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    sp0Var.getMessagesController().G0().b(sp0Var.S, sp0Var.U, new jp0(sp0Var, (byte) 0));
                }
                sp0Var.i0.animate().cancel();
                sp0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(sp0Var, (byte) 23));
                sp0Var.J0(true);
                sp0Var.K0(true);
                sp0Var.I0(null);
                return;
            case 16:
                ps0 ps0Var = (ps0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = ps0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((lhb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    ps0Var.r.f(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 17:
                mu0 mu0Var = (mu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = mu0Var.a;
                ArrayList arrayList4 = mu0Var.e;
                mu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    pk7.u1(i13).m4(connectedstarrefbots.users, false);
                    if (mu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    mu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    mu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= mu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    mu0Var.h = true;
                    mu0Var.d = true;
                }
                mu0Var.g = false;
                xw7 f = xw7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(mu0Var.b);
                f.k(xw7.S3, objArr);
                return;
            case 18:
                nu0 nu0Var = (nu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = nu0Var.a;
                ArrayList arrayList5 = nu0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    pk7.u1(i14).m4(suggestedstarrefbots.users, false);
                    if (nu0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    nu0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    nu0Var.j = suggestedstarrefbots.next_offset;
                    nu0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= nu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    nu0Var.i = true;
                    nu0Var.d = true;
                }
                nu0Var.h = false;
                xw7 f2 = xw7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(nu0Var.b);
                f2.k(xw7.R3, objArr2);
                return;
            case 19:
                vw0 vw0Var2 = (vw0) this.b;
                sw0 sw0Var = (sw0) this.c;
                bq0 bq0Var = vw0Var2.k0;
                bq0Var.f = true;
                bq0Var.i();
                vw0Var2.s(sw0Var);
                return;
            case 20:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (vw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (yv0Var = vw0Var.c) == null) {
                    return;
                }
                yv0Var.f(arrayList6);
                return;
            case 21:
                by0 by0Var = (by0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                by0Var.g(botappsettings, true);
                return;
            case 22:
                by0 by0Var2 = (by0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (by0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    by0Var2.m(false);
                    return;
                } else {
                    bm.h3(by0Var2.v0, 60000L);
                    return;
                }
            case 23:
                by0 by0Var3 = (by0) this.b;
                b41 Q = new j41(by0Var3.r0, by0Var3.G).Q(R.raw.contact_check, 36, bm.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 24:
                d11 d11Var2 = (d11) this.b;
                t01 t01Var = (t01) this.c;
                if (d11Var2.d.get(Long.valueOf(t01Var.a)) == t01Var && t01Var.h == null && d11Var2.c == 2) {
                    d11Var2.p(t01Var);
                    return;
                }
                return;
            case 25:
                d11 d11Var3 = (d11) this.b;
                y01 y01Var = (y01) this.c;
                if (d11Var3.P.contains(y01Var)) {
                    d11Var3.q(y01Var);
                    return;
                }
                return;
            case 26:
                m11 m11Var = (m11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                k11 k11Var = m11Var.i;
                k11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    a11 a11Var = (a11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((a11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!k11Var.d.contains(str5)) {
                                Long l = (Long) k11Var.g.get(str5);
                                k11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                k11Var.j.remove(str5);
                            }
                        }
                        k11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(k11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = k11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    k11Var.h.remove(str6);
                                    k11Var.i.remove(str6);
                                    k11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(k11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                k11Var.g.remove(str7);
                            }
                        }
                        d11Var = m11Var.d;
                        ArrayList arrayList11 = d11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = d11Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            a11 a11Var2 = (a11) obj5;
                            hashMap2.put(a11Var2.a, Integer.valueOf(a11Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            a11 a11Var3 = (a11) obj6;
                            Integer num = (Integer) hashMap2.get(a11Var3.a);
                            if (num != null && a11Var3.b > num.intValue()) {
                                String str8 = a11Var3.a;
                                s01 s01Var = d11Var.a;
                                int indexOf = arrayList12.indexOf(d11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = d11Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    x01 x01Var = d11Var.L;
                                    if (x01Var != null && x01Var.b > s01Var.h()) {
                                        arrayList13.add((z01) d11Var.L.e);
                                    }
                                    arrayList13.addAll(d11Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        z01 z01Var = (z01) obj7;
                                        ArrayList arrayList14 = z01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            c11 c11Var = (c11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (c11Var.a.equals(str8) && c11Var.c < i16) {
                                                y01 y01Var2 = new y01(z01Var, str8, c11Var.b, i16);
                                                arrayList11.add(y01Var2);
                                                d11Var.q(y01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = vu8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    s01Var.a(p.toString());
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
                            if (d11Var.l(((y01) arrayList11.get(size6)).b) == null) {
                                d11Var.f((y01) arrayList11.remove(size6));
                            }
                        }
                        it2 = d11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((t01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                b11 b11Var = (b11) ((Map.Entry) it3.next()).getValue();
                                if (d11Var.l(b11Var.a) == null) {
                                    d11Var.g(b11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (d11Var.c != 2) {
                            d11Var.j();
                            d11Var.w();
                            return;
                        }
                        return;
                    }
                    if (a11Var.b >= 1 && !k11Var.c.contains(a11Var.a)) {
                        hashSet.add(a11Var.a);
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
                k11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(k11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(k11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                d11Var = m11Var.d;
                ArrayList arrayList112 = d11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = d11Var.H;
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
                it2 = d11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (d11Var.c != 2) {
                }
                break;
            case 27:
                a();
                return;
            case 28:
                ((v01) this.b).b((u01) this.c);
                return;
            default:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                g8e.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    g8e.d.put(longSparseArray.keyAt(i20), (t11) longSparseArray.valueAt(i20));
                }
                g8e.b = true;
                g8e.a = false;
                ArrayList arrayList16 = g8e.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((cqc) obj9).a(arrayList15);
                    }
                    g8e.e = null;
                    return;
                }
                return;
        }
    }
}

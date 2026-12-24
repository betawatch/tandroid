// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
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
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        a60 a60Var = (a60) this.b;
        File file = (File) this.c;
        synchronized (a60Var.m) {
            int i = 0;
            while (true) {
                int size = a60Var.m.size();
                ArrayList arrayList = a60Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        a60Var.h.b("temporary file deletion failed: " + file2.getName());
                    }
                    i++;
                } else {
                    arrayList.clear();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[LOOP:1: B:34:0x007a->B:35:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c A[LOOP:5: B:79:0x013a->B:80:0x013c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        k20 k20Var;
        int i;
        int i2;
        my0 my0Var;
        px0 px0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        w21 w21Var;
        int size4;
        int i6;
        int size5;
        int i7;
        int size6;
        Iterator it2;
        int i8;
        HashMap hashMap;
        boolean z;
        boolean z2;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                nw2 nw2Var = (nw2) this.c;
                b30.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                nw2Var.e();
                return;
            case 1:
                a();
                return;
            case 2:
                a60 a60Var = (a60) this.b;
                Throwable th = (Throwable) this.c;
                a60Var.getClass();
                a60Var.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 3:
                ab7 ab7Var = (ab7) this.b;
                String str = (String) this.c;
                h60 h60Var = (h60) ab7Var.c;
                String str2 = ayc.a;
                nf3 nf3Var = ((ud4) h60Var).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1012, new mf3(U, str, (byte) 5));
                return;
            case 4:
                ab7 ab7Var2 = (ab7) this.b;
                gp2 gp2Var = (gp2) this.c;
                h60 h60Var2 = (h60) ab7Var2.c;
                String str3 = ayc.a;
                ((ud4) h60Var2).a.F.X(gp2Var);
                return;
            case 5:
                z60 z60Var = (z60) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (z60Var.d == null || (k20Var = ((g70) z60Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) k20Var.s)) {
                    return;
                }
                k20Var.s = audioDeviceInfo;
                Context context2 = (Context) k20Var.b;
                e20 e20Var = (e20) k20Var.w;
                List n = k20Var.n();
                zq9 zq9Var = h20.e;
                k20Var.o(h20.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e20Var, audioDeviceInfo, n));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                q90 q90Var = (q90) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    q90Var.getMessagesController().a5(q90Var.g0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (q90Var.g0() > 0) {
                    y50.w(xo6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, xo6.c0(q90Var.g0() * 60), xo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), d61.b0(q90Var), R.raw.fire_on, 36);
                    return;
                } else {
                    d61.b0(q90Var).Q(R.raw.fire_off, 36, xo6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, xo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                y35 y35Var = (y35) this.b;
                Object apply = ((m15) this.c).apply(y35Var.f);
                y35Var.f = apply;
                tg0 tg0Var = new tg0(y35Var, apply, (byte) 1);
                h1c h1cVar = (h1c) y35Var.c;
                if (h1cVar.a.getLooper().getThread().isAlive()) {
                    h1cVar.f(tg0Var);
                    return;
                }
                return;
            case 8:
                ((aj0) this.b).d.c(v0d.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                kk0 kk0Var = (kk0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    kk0Var.j = false;
                    j38.e().k(j38.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(kk0Var.d)) {
                    try {
                        new File(kk0Var.d).delete();
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                kk0Var.d = file.getAbsolutePath();
                kk0Var.f();
                kk0Var.k = 1.0f;
                kk0Var.j = false;
                j38.e().k(j38.Z4, new Object[0]);
                return;
            case 10:
                km0 km0Var = (km0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = km0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    km0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    km0Var.c = im0.b(contactbirthdays);
                    pq7.v1(i10).o4(contactbirthdays.users, false);
                    et7.a0(i10).q1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = pq7.v1(i10).d4.edit();
                    edit.putLong("bday_check", km0Var.b);
                    jm0 jm0Var = new jm0();
                    jm0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(jm0Var.getObjectSize());
                    jm0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    j38.f(i10).k(j38.p5, new Object[0]);
                    km0Var.e = false;
                    return;
                }
                return;
            case 11:
                et7 et7Var = (et7) this.b;
                kyc kycVar = (kyc) this.c;
                HashMap h0 = et7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                cn.g3(new uh(kycVar, h0, (byte) 1));
                return;
            case 12:
                ((dla) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((sq0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((je5) this.b).a((ArrayList) this.c);
                return;
            case 15:
                w51 I = d61.b0((yx1) this.b).I(R.raw.stars_send, xo6.M0(2131744542, null), cn.W2(xo6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                j38.f(hwc.w0).k(j38.Y2, ((zq0) this.b).V1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 17:
                kr0 kr0Var = (kr0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                kr0Var.X = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    kr0Var.getMessagesController().H0().b(kr0Var.V, kr0Var.X, new br0(kr0Var, (byte) 0));
                }
                kr0Var.l0.animate().cancel();
                kr0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(kr0Var, (byte) 25));
                kr0Var.Q0(true);
                kr0Var.R0(true);
                kr0Var.P0(null);
                return;
            case 18:
                hu0 hu0Var = (hu0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = hu0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((gpb) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    hu0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                dw0 dw0Var = (dw0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = dw0Var.a;
                ArrayList arrayList3 = dw0Var.e;
                dw0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    pq7.v1(i12).o4(connectedstarrefbots.users, false);
                    if (dw0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    dw0Var.c = connectedstarrefbots.count;
                    arrayList3.addAll(connectedstarrefbots.connected_bots);
                    dw0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList3.size() >= dw0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    dw0Var.h = true;
                    dw0Var.d = true;
                }
                dw0Var.g = false;
                j38 f = j38.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(dw0Var.b);
                f.k(j38.S3, objArr);
                return;
            case 20:
                ew0 ew0Var = (ew0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = ew0Var.a;
                ArrayList arrayList4 = ew0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    pq7.v1(i13).o4(suggestedstarrefbots.users, false);
                    if (ew0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    ew0Var.c = suggestedstarrefbots.count;
                    arrayList4.addAll(suggestedstarrefbots.suggested_bots);
                    ew0Var.j = suggestedstarrefbots.next_offset;
                    ew0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList4.size() >= ew0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    ew0Var.i = true;
                    ew0Var.d = true;
                }
                ew0Var.h = false;
                j38 f2 = j38.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(ew0Var.b);
                f2.k(j38.R3, objArr2);
                return;
            case 21:
                my0 my0Var2 = (my0) this.b;
                jy0 jy0Var = (jy0) this.c;
                tr0 tr0Var = my0Var2.n0;
                tr0Var.f = true;
                tr0Var.i();
                my0Var2.s(jy0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (my0Var = botWebViewContainer$BotWebViewProxy.a) == null || (px0Var = my0Var.c) == null) {
                    return;
                }
                px0Var.f(arrayList5);
                return;
            case 23:
                sz0 sz0Var = (sz0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                sz0Var.g(botappsettings, true);
                return;
            case 24:
                sz0 sz0Var2 = (sz0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (sz0Var2.h0) {
                    return;
                }
                if (tL_error != null) {
                    sz0Var2.m(false);
                    return;
                } else {
                    cn.h3(sz0Var2.y0, 60000L);
                    return;
                }
            case 25:
                sz0 sz0Var3 = (sz0) this.b;
                w51 Q = new d61(sz0Var3.u0, sz0Var3.J).Q(R.raw.contact_check, 36, cn.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                w21 w21Var2 = (w21) this.b;
                m21 m21Var = (m21) this.c;
                if (w21Var2.d.get(Long.valueOf(m21Var.a)) == m21Var && m21Var.h == null && w21Var2.c == 2) {
                    w21Var2.p(m21Var);
                    return;
                }
                return;
            case 27:
                w21 w21Var3 = (w21) this.b;
                r21 r21Var = (r21) this.c;
                if (w21Var3.P.contains(r21Var)) {
                    w21Var3.q(r21Var);
                    return;
                }
                return;
            case 28:
                f31 f31Var = (f31) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                d31 d31Var = f31Var.i;
                d31Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    t21 t21Var = (t21) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((t21) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!d31Var.d.contains(str5)) {
                                Long l = (Long) d31Var.g.get(str5);
                                d31Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                d31Var.j.remove(str5);
                            }
                        }
                        d31Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(d31Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = d31Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    d31Var.h.remove(str6);
                                    d31Var.i.remove(str6);
                                    d31Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(d31Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                d31Var.g.remove(str7);
                            }
                        }
                        w21Var = f31Var.d;
                        ArrayList arrayList10 = w21Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = w21Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            t21 t21Var2 = (t21) obj5;
                            hashMap2.put(t21Var2.a, Integer.valueOf(t21Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            t21 t21Var3 = (t21) obj6;
                            Integer num = (Integer) hashMap2.get(t21Var3.a);
                            if (num != null && t21Var3.b > num.intValue()) {
                                String str8 = t21Var3.a;
                                l21 l21Var = w21Var.a;
                                int indexOf = arrayList11.indexOf(w21Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = w21Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    q21 q21Var = w21Var.L;
                                    if (q21Var != null && q21Var.b > l21Var.h()) {
                                        arrayList12.add((s21) w21Var.L.e);
                                    }
                                    arrayList12.addAll(w21Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        s21 s21Var = (s21) obj7;
                                        ArrayList arrayList13 = s21Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            v21 v21Var = (v21) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (v21Var.a.equals(str8) && v21Var.c < i15) {
                                                r21 r21Var2 = new r21(s21Var, str8, v21Var.b, i15);
                                                arrayList10.add(r21Var2);
                                                w21Var.q(r21Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = j19.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    l21Var.a(p.toString());
                                    size5 = i8;
                                    z3 = z;
                                    hashMap2 = hashMap;
                                }
                            }
                            i8 = size5;
                            hashMap = hashMap2;
                            z = z3;
                            size5 = i8;
                            z3 = z;
                            hashMap2 = hashMap;
                        }
                        for (size6 = arrayList10.size() - 1; size6 >= 0; size6--) {
                            if (w21Var.l(((r21) arrayList10.get(size6)).b) == null) {
                                w21Var.f((r21) arrayList10.remove(size6));
                            }
                        }
                        it2 = w21Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((m21) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                u21 u21Var = (u21) ((Map.Entry) it3.next()).getValue();
                                if (w21Var.l(u21Var.a) == null) {
                                    w21Var.g(u21Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (w21Var.c != 2) {
                            w21Var.j();
                            w21Var.w();
                            return;
                        }
                        return;
                    }
                    if (t21Var.b >= 1 && !d31Var.c.contains(t21Var.a)) {
                        hashSet.add(t21Var.a);
                    }
                }
                HashSet hashSet22 = new HashSet();
                size = arrayList6.size();
                i3 = 0;
                while (i3 < size) {
                }
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                d31Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(d31Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(d31Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                w21Var = f31Var.d;
                ArrayList arrayList102 = w21Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = w21Var.H;
                size4 = arrayList112.size();
                i6 = 0;
                while (i6 < size4) {
                }
                arrayList112.clear();
                arrayList112.addAll(arrayList6);
                size5 = arrayList112.size();
                i7 = 0;
                while (i7 < size5) {
                }
                while (size6 >= 0) {
                }
                it2 = w21Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (w21Var.c != 2) {
                }
                break;
            default:
                f31 f31Var2 = (f31) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (f31Var2.g) {
                    z2 = f31Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

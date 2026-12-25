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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        ly0 ly0Var;
        ox0 ox0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        u21 u21Var;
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
                lw2 lw2Var = (lw2) this.c;
                b30.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                lw2Var.e();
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
                la7 la7Var = (la7) this.b;
                String str = (String) this.c;
                h60 h60Var = (h60) la7Var.c;
                String str2 = swc.a;
                lf3 lf3Var = ((sd4) h60Var).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1012, new kf3(U, str, (byte) 5));
                return;
            case 4:
                la7 la7Var2 = (la7) this.b;
                ep2 ep2Var = (ep2) this.c;
                h60 h60Var2 = (h60) la7Var2.c;
                String str3 = swc.a;
                ((sd4) h60Var2).a.F.X(ep2Var);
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
                List o = k20Var.o();
                zp9 zp9Var = h20.e;
                k20Var.p(h20.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e20Var, audioDeviceInfo, o));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                q90 q90Var = (q90) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    q90Var.getMessagesController().b5(q90Var.g0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (q90Var.g0() > 0) {
                    y50.w(uo6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, uo6.c0(q90Var.g0() * 60), uo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), b61.b0(q90Var), R.raw.fire_on, 36);
                    return;
                } else {
                    b61.b0(q90Var).Q(R.raw.fire_off, 36, uo6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, uo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                w35 w35Var = (w35) this.b;
                Object apply = ((k15) this.c).apply(w35Var.f);
                w35Var.f = apply;
                tg0 tg0Var = new tg0(w35Var, apply, (byte) 1);
                a0c a0cVar = (a0c) w35Var.c;
                if (a0cVar.a.getLooper().getThread().isAlive()) {
                    a0cVar.f(tg0Var);
                    return;
                }
                return;
            case 8:
                ((aj0) this.b).d.c(jzc.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                kk0 kk0Var = (kk0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    kk0Var.j = false;
                    v28.e().k(v28.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(kk0Var.d)) {
                    try {
                        new File(kk0Var.d).delete();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                kk0Var.d = file.getAbsolutePath();
                kk0Var.f();
                kk0Var.k = 1.0f;
                kk0Var.j = false;
                v28.e().k(v28.Z4, new Object[0]);
                return;
            case 10:
                km0 km0Var = (km0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = km0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    km0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    km0Var.c = im0.b(contactbirthdays);
                    cq7.w1(i10).p4(contactbirthdays.users, false);
                    qs7.a0(i10).q1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = cq7.w1(i10).d4.edit();
                    edit.putLong("bday_check", km0Var.b);
                    jm0 jm0Var = new jm0();
                    jm0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(jm0Var.getObjectSize());
                    jm0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    v28.f(i10).k(v28.p5, new Object[0]);
                    km0Var.e = false;
                    return;
                }
                return;
            case 11:
                qs7 qs7Var = (qs7) this.b;
                cxc cxcVar = (cxc) this.c;
                HashMap h0 = qs7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                cn.g3(new uh(cxcVar, h0, (byte) 1));
                return;
            case 12:
                ((bka) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((rq0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((fe5) this.b).a((ArrayList) this.c);
                return;
            case 15:
                u51 I = b61.b0((wx1) this.b).I(R.raw.stars_send, uo6.M0(2131744545, null), cn.W2(uo6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                v28.f(yuc.w0).k(v28.Y2, ((yq0) this.b).V1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 17:
                jr0 jr0Var = (jr0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                jr0Var.X = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    jr0Var.getMessagesController().I0().b(jr0Var.V, jr0Var.X, new ar0(jr0Var, (byte) 0));
                }
                jr0Var.l0.animate().cancel();
                jr0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(jr0Var, (byte) 25));
                jr0Var.Q0(true);
                jr0Var.R0(true);
                jr0Var.P0(null);
                return;
            case 18:
                gu0 gu0Var = (gu0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = gu0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((hob) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    gu0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                cw0 cw0Var = (cw0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = cw0Var.a;
                ArrayList arrayList3 = cw0Var.e;
                cw0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    cq7.w1(i12).p4(connectedstarrefbots.users, false);
                    if (cw0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    cw0Var.c = connectedstarrefbots.count;
                    arrayList3.addAll(connectedstarrefbots.connected_bots);
                    cw0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList3.size() >= cw0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    cw0Var.h = true;
                    cw0Var.d = true;
                }
                cw0Var.g = false;
                v28 f = v28.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(cw0Var.b);
                f.k(v28.S3, objArr);
                return;
            case 20:
                dw0 dw0Var = (dw0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = dw0Var.a;
                ArrayList arrayList4 = dw0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    cq7.w1(i13).p4(suggestedstarrefbots.users, false);
                    if (dw0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    dw0Var.c = suggestedstarrefbots.count;
                    arrayList4.addAll(suggestedstarrefbots.suggested_bots);
                    dw0Var.j = suggestedstarrefbots.next_offset;
                    dw0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList4.size() >= dw0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    dw0Var.i = true;
                    dw0Var.d = true;
                }
                dw0Var.h = false;
                v28 f2 = v28.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(dw0Var.b);
                f2.k(v28.R3, objArr2);
                return;
            case 21:
                ly0 ly0Var2 = (ly0) this.b;
                iy0 iy0Var = (iy0) this.c;
                sr0 sr0Var = ly0Var2.n0;
                sr0Var.f = true;
                sr0Var.i();
                ly0Var2.s(iy0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (ly0Var = botWebViewContainer$BotWebViewProxy.a) == null || (ox0Var = ly0Var.c) == null) {
                    return;
                }
                ox0Var.f(arrayList5);
                return;
            case 23:
                rz0 rz0Var = (rz0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                rz0Var.g(botappsettings, true);
                return;
            case 24:
                rz0 rz0Var2 = (rz0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (rz0Var2.h0) {
                    return;
                }
                if (tL_error != null) {
                    rz0Var2.m(false);
                    return;
                } else {
                    cn.h3(rz0Var2.y0, 60000L);
                    return;
                }
            case 25:
                rz0 rz0Var3 = (rz0) this.b;
                u51 Q = new b61(rz0Var3.u0, rz0Var3.J).Q(R.raw.contact_check, 36, cn.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                u21 u21Var2 = (u21) this.b;
                k21 k21Var = (k21) this.c;
                if (u21Var2.d.get(Long.valueOf(k21Var.a)) == k21Var && k21Var.h == null && u21Var2.c == 2) {
                    u21Var2.p(k21Var);
                    return;
                }
                return;
            case 27:
                u21 u21Var3 = (u21) this.b;
                p21 p21Var = (p21) this.c;
                if (u21Var3.P.contains(p21Var)) {
                    u21Var3.q(p21Var);
                    return;
                }
                return;
            case 28:
                d31 d31Var = (d31) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                b31 b31Var = d31Var.i;
                b31Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    r21 r21Var = (r21) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((r21) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!b31Var.d.contains(str5)) {
                                Long l = (Long) b31Var.g.get(str5);
                                b31Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                b31Var.j.remove(str5);
                            }
                        }
                        b31Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(b31Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = b31Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    b31Var.h.remove(str6);
                                    b31Var.i.remove(str6);
                                    b31Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(b31Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                b31Var.g.remove(str7);
                            }
                        }
                        u21Var = d31Var.d;
                        ArrayList arrayList10 = u21Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = u21Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            r21 r21Var2 = (r21) obj5;
                            hashMap2.put(r21Var2.a, Integer.valueOf(r21Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            r21 r21Var3 = (r21) obj6;
                            Integer num = (Integer) hashMap2.get(r21Var3.a);
                            if (num != null && r21Var3.b > num.intValue()) {
                                String str8 = r21Var3.a;
                                j21 j21Var = u21Var.a;
                                int indexOf = arrayList11.indexOf(u21Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = u21Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    o21 o21Var = u21Var.L;
                                    if (o21Var != null && o21Var.b > j21Var.h()) {
                                        arrayList12.add((q21) u21Var.L.e);
                                    }
                                    arrayList12.addAll(u21Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        q21 q21Var = (q21) obj7;
                                        ArrayList arrayList13 = q21Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            t21 t21Var = (t21) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (t21Var.a.equals(str8) && t21Var.c < i15) {
                                                p21 p21Var2 = new p21(q21Var, str8, t21Var.b, i15);
                                                arrayList10.add(p21Var2);
                                                u21Var.q(p21Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = k09.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    j21Var.a(p.toString());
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
                            if (u21Var.l(((p21) arrayList10.get(size6)).b) == null) {
                                u21Var.f((p21) arrayList10.remove(size6));
                            }
                        }
                        it2 = u21Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((k21) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                s21 s21Var = (s21) ((Map.Entry) it3.next()).getValue();
                                if (u21Var.l(s21Var.a) == null) {
                                    u21Var.g(s21Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (u21Var.c != 2) {
                            u21Var.j();
                            u21Var.w();
                            return;
                        }
                        return;
                    }
                    if (r21Var.b >= 1 && !b31Var.c.contains(r21Var.a)) {
                        hashSet.add(r21Var.a);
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
                b31Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(b31Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(b31Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                u21Var = d31Var.d;
                ArrayList arrayList102 = u21Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = u21Var.H;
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
                it2 = u21Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (u21Var.c != 2) {
                }
                break;
            default:
                d31 d31Var2 = (d31) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (d31Var2.g) {
                    z2 = d31Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

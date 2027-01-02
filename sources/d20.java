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
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        d50 d50Var = (d50) this.b;
        File file = (File) this.c;
        synchronized (d50Var.m) {
            int i = 0;
            while (true) {
                int size = d50Var.m.size();
                ArrayList arrayList = d50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        d50Var.h.b("temporary file deletion failed: " + file2.getName());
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
        n10 n10Var;
        int i;
        int i2;
        sw0 sw0Var;
        wv0 wv0Var;
        igb igbVar;
        cgb cgbVar;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        z01 z01Var;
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
                fr2 fr2Var = (fr2) this.c;
                e20.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                fr2Var.e();
                return;
            case 1:
                a();
                return;
            case 2:
                d50 d50Var = (d50) this.b;
                Throwable th = (Throwable) this.c;
                d50Var.getClass();
                d50Var.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 3:
                xy6 xy6Var = (xy6) this.b;
                String str = (String) this.c;
                k50 k50Var = (k50) xy6Var.c;
                String str2 = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1012, new o93(U, str, (byte) 5));
                return;
            case 4:
                xy6 xy6Var2 = (xy6) this.b;
                bk2 bk2Var = (bk2) this.c;
                k50 k50Var2 = (k50) xy6Var2.c;
                String str3 = ojf.a;
                ((g64) k50Var2).a.F.X(bk2Var);
                return;
            case 5:
                c60 c60Var = (c60) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (c60Var.d == null || (n10Var = ((j60) c60Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) n10Var.s)) {
                    return;
                }
                n10Var.s = audioDeviceInfo;
                Context context2 = (Context) n10Var.b;
                h10 h10Var = (h10) n10Var.w;
                List o = n10Var.o();
                da9 da9Var = k10.e;
                n10Var.p(k10.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), h10Var, audioDeviceInfo, o));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                s80 s80Var = (s80) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    s80Var.getMessagesController().a5(s80Var.e0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (s80Var.e0() > 0) {
                    b50.w(md6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, md6.c0(s80Var.e0() * 60), md6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), d41.b0(s80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    d41.b0(s80Var).Q(R.raw.fire_off, 36, md6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, md6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                jv4 jv4Var = (jv4) this.b;
                Object apply = ((f64) this.c).apply(jv4Var.f);
                jv4Var.f = apply;
                qf0 qf0Var = new qf0(jv4Var, apply, (byte) 1);
                reb rebVar = (reb) jv4Var.c;
                if (rebVar.a.getLooper().getThread().isAlive()) {
                    rebVar.f(qf0Var);
                    return;
                }
                return;
            case 8:
                ((xh0) this.b).d.d(kmf.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                hj0 hj0Var = (hj0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    hj0Var.j = false;
                    jq7.e().k(jq7.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(hj0Var.d)) {
                    try {
                        new File(hj0Var.d).delete();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                hj0Var.d = file.getAbsolutePath();
                hj0Var.f();
                hj0Var.k = 1.0f;
                hj0Var.j = false;
                jq7.e().k(jq7.Z4, new Object[0]);
                return;
            case 10:
                el0 el0Var = (el0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = el0Var.a;
                if (tLObject instanceof fid) {
                    el0Var.b = System.currentTimeMillis();
                    fid fidVar = (fid) tLObject;
                    el0Var.c = m7g.D(fidVar);
                    rd7.w1(i10).o4(fidVar.users, false);
                    hg7.c0(i10).s1(fidVar.users, null, true, true);
                    SharedPreferences.Editor edit = rd7.w1(i10).d4.edit();
                    edit.putLong("bday_check", el0Var.b);
                    dl0 dl0Var = new dl0();
                    dl0Var.a = fidVar.contacts;
                    SerializedData serializedData = new SerializedData(dl0Var.getObjectSize());
                    dl0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    jq7.f(i10).k(jq7.p5, new Object[0]);
                    el0Var.e = false;
                    return;
                }
                return;
            case 11:
                hg7 hg7Var = (hg7) this.b;
                xjf xjfVar = (xjf) this.c;
                HashMap j0 = hg7Var.j0();
                if (j0.isEmpty()) {
                    return;
                }
                pm.h3(new uh(xjfVar, j0, (byte) 1));
                return;
            case 12:
                ((b2a) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((hp0) this.b).a((bvb) this.c);
                return;
            case 14:
                ((m55) this.b).a((ArrayList) this.c);
                return;
            case 15:
                w31 I = d41.b0((ku1) this.b).I(R.raw.stars_send, md6.M0(2131744509, null), pm.X2(md6.H(',', "StarsGiveawaySentPopupInfo", (int) ((eyc) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                jq7.f(yhf.w0).k(jq7.Y2, ((op0) this.b).V1, Boolean.TRUE, (dpc) this.c);
                return;
            case 17:
                wp0 wp0Var = (wp0) this.b;
                usd usdVar = (usd) this.c;
                wp0Var.X = usdVar;
                if (usdVar != null) {
                    wp0Var.getMessagesController().I0().W(wp0Var.V, wp0Var.X, new qp0(wp0Var, (byte) 0));
                }
                wp0Var.l0.animate().cancel();
                wp0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(wp0Var, (byte) 24));
                wp0Var.Q0(true);
                wp0Var.R0(true);
                wp0Var.P0(null);
                return;
            case 18:
                rs0 rs0Var = (rs0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = rs0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((a3b) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    rs0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                ku0 ku0Var = (ku0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = ku0Var.a;
                ArrayList arrayList3 = ku0Var.e;
                ku0Var.i = 0;
                if (tLObject2 instanceof hqd) {
                    hqd hqdVar = (hqd) tLObject2;
                    rd7.w1(i12).o4(hqdVar.users, false);
                    if (ku0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    ku0Var.c = hqdVar.count;
                    arrayList3.addAll(hqdVar.connected_bots);
                    ku0Var.d = hqdVar.connected_bots.isEmpty() || arrayList3.size() >= ku0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    ku0Var.h = true;
                    ku0Var.d = true;
                }
                ku0Var.g = false;
                jq7 f = jq7.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(ku0Var.b);
                f.k(jq7.S3, objArr);
                return;
            case 20:
                lu0 lu0Var = (lu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = lu0Var.a;
                ArrayList arrayList4 = lu0Var.e;
                if (tLObject3 instanceof bsd) {
                    bsd bsdVar = (bsd) tLObject3;
                    rd7.w1(i13).o4(bsdVar.users, false);
                    if (lu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    lu0Var.c = bsdVar.count;
                    arrayList4.addAll(bsdVar.suggested_bots);
                    lu0Var.j = bsdVar.next_offset;
                    lu0Var.d = bsdVar.suggested_bots.isEmpty() || arrayList4.size() >= lu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    lu0Var.i = true;
                    lu0Var.d = true;
                }
                lu0Var.h = false;
                jq7 f2 = jq7.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(lu0Var.b);
                f2.k(jq7.R3, objArr2);
                return;
            case 21:
                sw0 sw0Var2 = (sw0) this.b;
                qw0 qw0Var = (qw0) this.c;
                fq0 fq0Var = sw0Var2.n0;
                fq0Var.f = true;
                fq0Var.i();
                sw0Var2.s(qw0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (sw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (wv0Var = sw0Var.c) == null) {
                    return;
                }
                wv0Var.C(arrayList5);
                return;
            case 23:
                xx0 xx0Var = (xx0) this.b;
                x8d x8dVar = (x8d) this.c;
                if (x8dVar == null || (igbVar = x8dVar.bot_info) == null || (cgbVar = igbVar.app_settings) == null) {
                    return;
                }
                xx0Var.h(cgbVar, true);
                return;
            case 24:
                xx0 xx0Var2 = (xx0) this.b;
                bvb bvbVar = (bvb) this.c;
                if (xx0Var2.h0) {
                    return;
                }
                if (bvbVar != null) {
                    xx0Var2.m(false);
                    return;
                } else {
                    pm.i3(xx0Var2.y0, 60000L);
                    return;
                }
            case 25:
                xx0 xx0Var3 = (xx0) this.b;
                w31 Q = new d41(xx0Var3.u0, xx0Var3.J).Q(R.raw.contact_check, 36, pm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                z01 z01Var2 = (z01) this.b;
                p01 p01Var = (p01) this.c;
                if (z01Var2.d.get(Long.valueOf(p01Var.a)) == p01Var && p01Var.h == null && z01Var2.c == 2) {
                    z01Var2.p(p01Var);
                    return;
                }
                return;
            case 27:
                z01 z01Var3 = (z01) this.b;
                u01 u01Var = (u01) this.c;
                if (z01Var3.P.contains(u01Var)) {
                    z01Var3.q(u01Var);
                    return;
                }
                return;
            case 28:
                i11 i11Var = (i11) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                g11 g11Var = i11Var.i;
                g11Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    w01 w01Var = (w01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((w01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!g11Var.d.contains(str5)) {
                                Long l = (Long) g11Var.g.get(str5);
                                g11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                g11Var.j.remove(str5);
                            }
                        }
                        g11Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(g11Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = g11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    g11Var.h.remove(str6);
                                    g11Var.i.remove(str6);
                                    g11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(g11Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                g11Var.g.remove(str7);
                            }
                        }
                        z01Var = i11Var.d;
                        ArrayList arrayList10 = z01Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = z01Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            w01 w01Var2 = (w01) obj5;
                            hashMap2.put(w01Var2.a, Integer.valueOf(w01Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            w01 w01Var3 = (w01) obj6;
                            Integer num = (Integer) hashMap2.get(w01Var3.a);
                            if (num != null && w01Var3.b > num.intValue()) {
                                String str8 = w01Var3.a;
                                o01 o01Var = z01Var.a;
                                int indexOf = arrayList11.indexOf(z01Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = z01Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    t01 t01Var = z01Var.L;
                                    if (t01Var != null && t01Var.b > o01Var.h()) {
                                        arrayList12.add((v01) z01Var.L.e);
                                    }
                                    arrayList12.addAll(z01Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        v01 v01Var = (v01) obj7;
                                        ArrayList arrayList13 = v01Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            y01 y01Var = (y01) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (y01Var.a.equals(str8) && y01Var.c < i15) {
                                                u01 u01Var2 = new u01(v01Var, str8, y01Var.b, i15);
                                                arrayList10.add(u01Var2);
                                                z01Var.q(u01Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = qm8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    o01Var.d(p.toString());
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
                            if (z01Var.l(((u01) arrayList10.get(size6)).b) == null) {
                                z01Var.f((u01) arrayList10.remove(size6));
                            }
                        }
                        it2 = z01Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((p01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                x01 x01Var = (x01) ((Map.Entry) it3.next()).getValue();
                                if (z01Var.l(x01Var.a) == null) {
                                    z01Var.g(x01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (z01Var.c != 2) {
                            z01Var.j();
                            z01Var.w();
                            return;
                        }
                        return;
                    }
                    if (w01Var.b >= 1 && !g11Var.c.contains(w01Var.a)) {
                        hashSet.add(w01Var.a);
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
                g11Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(g11Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(g11Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                z01Var = i11Var.d;
                ArrayList arrayList102 = z01Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = z01Var.H;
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
                it2 = z01Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (z01Var.c != 2) {
                }
                break;
            default:
                i11 i11Var2 = (i11) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (i11Var2.g) {
                    z2 = i11Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

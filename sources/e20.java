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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class e20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        e50 e50Var = (e50) this.b;
        File file = (File) this.c;
        synchronized (e50Var.m) {
            int i = 0;
            while (true) {
                int size = e50Var.m.size();
                ArrayList arrayList = e50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        e50Var.h.b("temporary file deletion failed: " + file2.getName());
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
        o10 o10Var;
        int i;
        int i2;
        ww0 ww0Var;
        aw0 aw0Var;
        qlb qlbVar;
        klb klbVar;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        e11 e11Var;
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
                bs2 bs2Var = (bs2) this.c;
                f20.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                bs2Var.e();
                return;
            case 1:
                a();
                return;
            case 2:
                e50 e50Var = (e50) this.b;
                Throwable th = (Throwable) this.c;
                e50Var.getClass();
                e50Var.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 3:
                e17 e17Var = (e17) this.b;
                String str = (String) this.c;
                l50 l50Var = (l50) e17Var.c;
                String str2 = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1012, new ta3(U, str, (byte) 5));
                return;
            case 4:
                e17 e17Var2 = (e17) this.b;
                xk2 xk2Var = (xk2) this.c;
                l50 l50Var2 = (l50) e17Var2.c;
                String str3 = pjf.a;
                ((y74) l50Var2).a.F.Y(xk2Var);
                return;
            case 5:
                d60 d60Var = (d60) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (d60Var.d == null || (o10Var = ((k60) d60Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) o10Var.s)) {
                    return;
                }
                o10Var.s = audioDeviceInfo;
                Context context2 = (Context) o10Var.b;
                i10 i10Var = (i10) o10Var.w;
                List o = o10Var.o();
                wd9 wd9Var = l10.e;
                o10Var.p(l10.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), i10Var, audioDeviceInfo, o));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                t80 t80Var = (t80) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    t80Var.getMessagesController().a5(t80Var.e0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (t80Var.e0() > 0) {
                    c50.w(rf6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, rf6.c0(t80Var.e0() * 60), rf6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), j41.b0(t80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    j41.b0(t80Var).Q(R.raw.fire_off, 36, rf6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, rf6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                dx4 dx4Var = (dx4) this.b;
                Object apply = ((x74) this.c).apply(dx4Var.f);
                dx4Var.f = apply;
                rf0 rf0Var = new rf0(dx4Var, apply, (byte) 1);
                zjb zjbVar = (zjb) dx4Var.c;
                if (zjbVar.a.getLooper().getThread().isAlive()) {
                    zjbVar.f(rf0Var);
                    return;
                }
                return;
            case 8:
                ((yh0) this.b).d.d(kmf.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                ij0 ij0Var = (ij0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    ij0Var.j = false;
                    ws7.e().k(ws7.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(ij0Var.d)) {
                    try {
                        new File(ij0Var.d).delete();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                ij0Var.d = file.getAbsolutePath();
                ij0Var.f();
                ij0Var.k = 1.0f;
                ij0Var.j = false;
                ws7.e().k(ws7.Z4, new Object[0]);
                return;
            case 10:
                gl0 gl0Var = (gl0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = gl0Var.a;
                if (tLObject instanceof bid) {
                    gl0Var.b = System.currentTimeMillis();
                    bid bidVar = (bid) tLObject;
                    gl0Var.c = r7g.t(bidVar);
                    gg7.w1(i10).o4(bidVar.users, false);
                    wi7.c0(i10).s1(bidVar.users, null, true, true);
                    SharedPreferences.Editor edit = gg7.w1(i10).d4.edit();
                    edit.putLong("bday_check", gl0Var.b);
                    fl0 fl0Var = new fl0();
                    fl0Var.a = bidVar.contacts;
                    SerializedData serializedData = new SerializedData(fl0Var.getObjectSize());
                    fl0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    ws7.f(i10).k(ws7.p5, new Object[0]);
                    gl0Var.e = false;
                    return;
                }
                return;
            case 11:
                wi7 wi7Var = (wi7) this.b;
                yjf yjfVar = (yjf) this.c;
                HashMap j0 = wi7Var.j0();
                if (j0.isEmpty()) {
                    return;
                }
                pm.h3(new sh(yjfVar, j0, (byte) 1));
                return;
            case 12:
                ((m6a) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((kp0) this.b).a((jxb) this.c);
                return;
            case 14:
                ((i75) this.b).a((ArrayList) this.c);
                return;
            case 15:
                c41 I = j41.b0((wu1) this.b).I(R.raw.stars_send, rf6.M0(2131744510, null), pm.X2(rf6.H(',', "StarsGiveawaySentPopupInfo", (int) ((byc) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                ws7.f(zhf.w0).k(ws7.Y2, ((rp0) this.b).V1, Boolean.TRUE, (upc) this.c);
                return;
            case 17:
                zp0 zp0Var = (zp0) this.b;
                osd osdVar = (osd) this.c;
                zp0Var.X = osdVar;
                if (osdVar != null) {
                    zp0Var.getMessagesController().I0().G(zp0Var.V, zp0Var.X, new tp0(zp0Var, (byte) 0));
                }
                zp0Var.l0.animate().cancel();
                zp0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(zp0Var, (byte) 24));
                zp0Var.Q0(true);
                zp0Var.R0(true);
                zp0Var.P0(null);
                return;
            case 18:
                us0 us0Var = (us0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = us0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((f8b) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    us0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                nu0 nu0Var = (nu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = nu0Var.a;
                ArrayList arrayList3 = nu0Var.e;
                nu0Var.i = 0;
                if (tLObject2 instanceof cqd) {
                    cqd cqdVar = (cqd) tLObject2;
                    gg7.w1(i12).o4(cqdVar.users, false);
                    if (nu0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    nu0Var.c = cqdVar.count;
                    arrayList3.addAll(cqdVar.connected_bots);
                    nu0Var.d = cqdVar.connected_bots.isEmpty() || arrayList3.size() >= nu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    nu0Var.h = true;
                    nu0Var.d = true;
                }
                nu0Var.g = false;
                ws7 f = ws7.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(nu0Var.b);
                f.k(ws7.S3, objArr);
                return;
            case 20:
                ou0 ou0Var = (ou0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = ou0Var.a;
                ArrayList arrayList4 = ou0Var.e;
                if (tLObject3 instanceof wrd) {
                    wrd wrdVar = (wrd) tLObject3;
                    gg7.w1(i13).o4(wrdVar.users, false);
                    if (ou0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    ou0Var.c = wrdVar.count;
                    arrayList4.addAll(wrdVar.suggested_bots);
                    ou0Var.j = wrdVar.next_offset;
                    ou0Var.d = wrdVar.suggested_bots.isEmpty() || arrayList4.size() >= ou0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    ou0Var.i = true;
                    ou0Var.d = true;
                }
                ou0Var.h = false;
                ws7 f2 = ws7.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(ou0Var.b);
                f2.k(ws7.R3, objArr2);
                return;
            case 21:
                ww0 ww0Var2 = (ww0) this.b;
                uw0 uw0Var = (uw0) this.c;
                iq0 iq0Var = ww0Var2.n0;
                iq0Var.f = true;
                iq0Var.i();
                ww0Var2.s(uw0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (ww0Var = botWebViewContainer$BotWebViewProxy.a) == null || (aw0Var = ww0Var.c) == null) {
                    return;
                }
                aw0Var.q(arrayList5);
                return;
            case 23:
                cy0 cy0Var = (cy0) this.b;
                t8d t8dVar = (t8d) this.c;
                if (t8dVar == null || (qlbVar = t8dVar.bot_info) == null || (klbVar = qlbVar.app_settings) == null) {
                    return;
                }
                cy0Var.g(klbVar, true);
                return;
            case 24:
                cy0 cy0Var2 = (cy0) this.b;
                jxb jxbVar = (jxb) this.c;
                if (cy0Var2.h0) {
                    return;
                }
                if (jxbVar != null) {
                    cy0Var2.m(false);
                    return;
                } else {
                    pm.i3(cy0Var2.y0, 60000L);
                    return;
                }
            case 25:
                cy0 cy0Var3 = (cy0) this.b;
                c41 Q = new j41(cy0Var3.u0, cy0Var3.J).Q(R.raw.contact_check, 36, pm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                e11 e11Var2 = (e11) this.b;
                u01 u01Var = (u01) this.c;
                if (e11Var2.d.get(Long.valueOf(u01Var.a)) == u01Var && u01Var.h == null && e11Var2.c == 2) {
                    e11Var2.p(u01Var);
                    return;
                }
                return;
            case 27:
                e11 e11Var3 = (e11) this.b;
                z01 z01Var = (z01) this.c;
                if (e11Var3.P.contains(z01Var)) {
                    e11Var3.q(z01Var);
                    return;
                }
                return;
            case 28:
                n11 n11Var = (n11) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                l11 l11Var = n11Var.i;
                l11Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    b11 b11Var = (b11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((b11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!l11Var.d.contains(str5)) {
                                Long l = (Long) l11Var.g.get(str5);
                                l11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                l11Var.j.remove(str5);
                            }
                        }
                        l11Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(l11Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = l11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    l11Var.h.remove(str6);
                                    l11Var.i.remove(str6);
                                    l11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(l11Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                l11Var.g.remove(str7);
                            }
                        }
                        e11Var = n11Var.d;
                        ArrayList arrayList10 = e11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = e11Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            b11 b11Var2 = (b11) obj5;
                            hashMap2.put(b11Var2.a, Integer.valueOf(b11Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            b11 b11Var3 = (b11) obj6;
                            Integer num = (Integer) hashMap2.get(b11Var3.a);
                            if (num != null && b11Var3.b > num.intValue()) {
                                String str8 = b11Var3.a;
                                t01 t01Var = e11Var.a;
                                int indexOf = arrayList11.indexOf(e11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = e11Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    y01 y01Var = e11Var.L;
                                    if (y01Var != null && y01Var.b > t01Var.h()) {
                                        arrayList12.add((a11) e11Var.L.e);
                                    }
                                    arrayList12.addAll(e11Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        a11 a11Var = (a11) obj7;
                                        ArrayList arrayList13 = a11Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            d11 d11Var = (d11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (d11Var.a.equals(str8) && d11Var.c < i15) {
                                                z01 z01Var2 = new z01(a11Var, str8, d11Var.b, i15);
                                                arrayList10.add(z01Var2);
                                                e11Var.q(z01Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = qp8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    t01Var.d(p.toString());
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
                            if (e11Var.l(((z01) arrayList10.get(size6)).b) == null) {
                                e11Var.f((z01) arrayList10.remove(size6));
                            }
                        }
                        it2 = e11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((u01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                c11 c11Var = (c11) ((Map.Entry) it3.next()).getValue();
                                if (e11Var.l(c11Var.a) == null) {
                                    e11Var.g(c11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (e11Var.c != 2) {
                            e11Var.j();
                            e11Var.w();
                            return;
                        }
                        return;
                    }
                    if (b11Var.b >= 1 && !l11Var.c.contains(b11Var.a)) {
                        hashSet.add(b11Var.a);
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
                l11Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(l11Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(l11Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                e11Var = n11Var.d;
                ArrayList arrayList102 = e11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = e11Var.H;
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
                it2 = e11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (e11Var.c != 2) {
                }
                break;
            default:
                n11 n11Var2 = (n11) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (n11Var2.g) {
                    z2 = n11Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

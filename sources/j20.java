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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class j20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        j50 j50Var = (j50) this.b;
        File file = (File) this.c;
        synchronized (j50Var.m) {
            int i = 0;
            while (true) {
                int size = j50Var.m.size();
                ArrayList arrayList = j50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        j50Var.h.b("temporary file deletion failed: " + file2.getName());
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
        t10 t10Var;
        int i;
        int i2;
        hx0 hx0Var;
        kw0 kw0Var;
        oqb oqbVar;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        o11 o11Var;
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
                qt2 qt2Var = (qt2) this.c;
                k20.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                qt2Var.e();
                return;
            case 1:
                a();
                return;
            case 2:
                j50 j50Var = (j50) this.b;
                Throwable th = (Throwable) this.c;
                j50Var.getClass();
                j50Var.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 3:
                v37 v37Var = (v37) this.b;
                String str = (String) this.c;
                q50 q50Var = (q50) v37Var.c;
                String str2 = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1012, new hc3(U, str, (byte) 5));
                return;
            case 4:
                v37 v37Var2 = (v37) this.b;
                jm2 jm2Var = (jm2) this.c;
                q50 q50Var2 = (q50) v37Var2.c;
                String str3 = t7f.a;
                ((y94) q50Var2).a.F.D(jm2Var);
                return;
            case 5:
                i60 i60Var = (i60) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (i60Var.d == null || (t10Var = ((p60) i60Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) t10Var.s)) {
                    return;
                }
                t10Var.s = audioDeviceInfo;
                Context context2 = (Context) t10Var.b;
                n10 n10Var = (n10) t10Var.w;
                List o = t10Var.o();
                oh9 oh9Var = q10.e;
                t10Var.p(q10.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var, audioDeviceInfo, o));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                y80 y80Var = (y80) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    y80Var.getMessagesController().c5(y80Var.h0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (y80Var.h0() > 0) {
                    h50.w(ki6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, ki6.c0(y80Var.h0() * 60), ki6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), u41.b0(y80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    u41.b0(y80Var).Q(R.raw.fire_off, 36, ki6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, ki6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                sz4 sz4Var = (sz4) this.b;
                Object apply = ((x94) this.c).apply(sz4Var.f);
                sz4Var.f = apply;
                xf0 xf0Var = new xf0(sz4Var, apply, (byte) 1);
                cpb cpbVar = (cpb) sz4Var.c;
                if (cpbVar.a.getLooper().getThread().isAlive()) {
                    cpbVar.f(xf0Var);
                    return;
                }
                return;
            case 8:
                ((ei0) this.b).d.d(laf.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                oj0 oj0Var = (oj0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    oj0Var.j = false;
                    yv7.e().k(yv7.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(oj0Var.d)) {
                    try {
                        new File(oj0Var.d).delete();
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                oj0Var.d = file.getAbsolutePath();
                oj0Var.f();
                oj0Var.k = 1.0f;
                oj0Var.j = false;
                yv7.e().k(yv7.Z4, new Object[0]);
                return;
            case 10:
                ml0 ml0Var = (ml0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = ml0Var.a;
                if (tLObject instanceof f7d) {
                    ml0Var.b = System.currentTimeMillis();
                    f7d f7dVar = (f7d) tLObject;
                    ml0Var.c = ewf.o(f7dVar);
                    gj7.w1(i10).q4(f7dVar.users, false);
                    xl7.b0(i10).r1(f7dVar.users, null, true, true);
                    SharedPreferences.Editor edit = gj7.w1(i10).d4.edit();
                    edit.putLong("bday_check", ml0Var.b);
                    ll0 ll0Var = new ll0();
                    ll0Var.a = f7dVar.contacts;
                    SerializedData serializedData = new SerializedData(ll0Var.getObjectSize());
                    ll0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    yv7.f(i10).k(yv7.p5, new Object[0]);
                    ml0Var.e = false;
                    return;
                }
                return;
            case 11:
                xl7 xl7Var = (xl7) this.b;
                d8f d8fVar = (d8f) this.c;
                HashMap i0 = xl7Var.i0();
                if (i0.isEmpty()) {
                    return;
                }
                nm.h3(new qh(d8fVar, i0, (byte) 1));
                return;
            case 12:
                ((raa) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((rp0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((aa5) this.b).a((ArrayList) this.c);
                return;
            case 15:
                n41 I = u41.b0((yv1) this.b).I(R.raw.stars_send, ki6.M0(2131744545, null), nm.X2(ki6.H(',', "StarsGiveawaySentPopupInfo", (int) ((mqc) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                yv7.f(b6f.w0).k(yv7.Y2, ((yp0) this.b).V1, Boolean.TRUE, (gkc) this.c);
                return;
            case 17:
                hq0 hq0Var = (hq0) this.b;
                ahd ahdVar = (ahd) this.c;
                hq0Var.X = ahdVar;
                if (ahdVar != null) {
                    hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
                }
                hq0Var.l0.animate().cancel();
                hq0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(hq0Var, (byte) 24));
                hq0Var.Q0(true);
                hq0Var.R0(true);
                hq0Var.P0(null);
                return;
            case 18:
                ft0 ft0Var = (ft0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = ft0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((qdb) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    ft0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                yu0 yu0Var = (yu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = yu0Var.a;
                ArrayList arrayList3 = yu0Var.e;
                yu0Var.i = 0;
                if (tLObject2 instanceof ted) {
                    ted tedVar = (ted) tLObject2;
                    gj7.w1(i12).q4(tedVar.users, false);
                    if (yu0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    yu0Var.c = tedVar.count;
                    arrayList3.addAll(tedVar.connected_bots);
                    yu0Var.d = tedVar.connected_bots.isEmpty() || arrayList3.size() >= yu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    yu0Var.h = true;
                    yu0Var.d = true;
                }
                yu0Var.g = false;
                yv7 f = yv7.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(yu0Var.b);
                f.k(yv7.S3, objArr);
                return;
            case 20:
                zu0 zu0Var = (zu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = zu0Var.a;
                ArrayList arrayList4 = zu0Var.e;
                if (tLObject3 instanceof igd) {
                    igd igdVar = (igd) tLObject3;
                    gj7.w1(i13).q4(igdVar.users, false);
                    if (zu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    zu0Var.c = igdVar.count;
                    arrayList4.addAll(igdVar.suggested_bots);
                    zu0Var.j = igdVar.next_offset;
                    zu0Var.d = igdVar.suggested_bots.isEmpty() || arrayList4.size() >= zu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    zu0Var.i = true;
                    zu0Var.d = true;
                }
                zu0Var.h = false;
                yv7 f2 = yv7.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(zu0Var.b);
                f2.k(yv7.R3, objArr2);
                return;
            case 21:
                hx0 hx0Var2 = (hx0) this.b;
                ex0 ex0Var = (ex0) this.c;
                qq0 qq0Var = hx0Var2.n0;
                qq0Var.f = true;
                qq0Var.i();
                hx0Var2.s(ex0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (hx0Var = botWebViewContainer$BotWebViewProxy.a) == null || (kw0Var = hx0Var.c) == null) {
                    return;
                }
                kw0Var.s(arrayList5);
                return;
            case 23:
                ny0 ny0Var = (ny0) this.b;
                rzc rzcVar = (rzc) this.c;
                if (rzcVar == null || (oqbVar = rzcVar.bot_info) == null || (botappsettings = oqbVar.app_settings) == null) {
                    return;
                }
                ny0Var.g(botappsettings, true);
                return;
            case 24:
                ny0 ny0Var2 = (ny0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ny0Var2.h0) {
                    return;
                }
                if (tL_error != null) {
                    ny0Var2.m(false);
                    return;
                } else {
                    nm.i3(ny0Var2.y0, 60000L);
                    return;
                }
            case 25:
                ny0 ny0Var3 = (ny0) this.b;
                n41 Q = new u41(ny0Var3.u0, ny0Var3.J).Q(R.raw.contact_check, 36, nm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                o11 o11Var2 = (o11) this.b;
                e11 e11Var = (e11) this.c;
                if (o11Var2.d.get(Long.valueOf(e11Var.a)) == e11Var && e11Var.h == null && o11Var2.c == 2) {
                    o11Var2.p(e11Var);
                    return;
                }
                return;
            case 27:
                o11 o11Var3 = (o11) this.b;
                j11 j11Var = (j11) this.c;
                if (o11Var3.P.contains(j11Var)) {
                    o11Var3.q(j11Var);
                    return;
                }
                return;
            case 28:
                x11 x11Var = (x11) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                v11 v11Var = x11Var.i;
                v11Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new ua((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    l11 l11Var = (l11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((l11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!v11Var.d.contains(str5)) {
                                Long l = (Long) v11Var.g.get(str5);
                                v11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                v11Var.j.remove(str5);
                            }
                        }
                        v11Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(v11Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = v11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    v11Var.h.remove(str6);
                                    v11Var.i.remove(str6);
                                    v11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(v11Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                v11Var.g.remove(str7);
                            }
                        }
                        o11Var = x11Var.d;
                        ArrayList arrayList10 = o11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = o11Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            l11 l11Var2 = (l11) obj5;
                            hashMap2.put(l11Var2.a, Integer.valueOf(l11Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            l11 l11Var3 = (l11) obj6;
                            Integer num = (Integer) hashMap2.get(l11Var3.a);
                            if (num != null && l11Var3.b > num.intValue()) {
                                String str8 = l11Var3.a;
                                d11 d11Var = o11Var.a;
                                int indexOf = arrayList11.indexOf(o11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = o11Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    i11 i11Var = o11Var.L;
                                    if (i11Var != null && i11Var.b > d11Var.h()) {
                                        arrayList12.add((k11) o11Var.L.e);
                                    }
                                    arrayList12.addAll(o11Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        k11 k11Var = (k11) obj7;
                                        ArrayList arrayList13 = k11Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            n11 n11Var = (n11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (n11Var.a.equals(str8) && n11Var.c < i15) {
                                                j11 j11Var2 = new j11(k11Var, str8, n11Var.b, i15);
                                                arrayList10.add(j11Var2);
                                                o11Var.q(j11Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = vs8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    d11Var.a(p.toString());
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
                            if (o11Var.l(((j11) arrayList10.get(size6)).b) == null) {
                                o11Var.f((j11) arrayList10.remove(size6));
                            }
                        }
                        it2 = o11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((e11) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                m11 m11Var = (m11) ((Map.Entry) it3.next()).getValue();
                                if (o11Var.l(m11Var.a) == null) {
                                    o11Var.g(m11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (o11Var.c != 2) {
                            o11Var.j();
                            o11Var.w();
                            return;
                        }
                        return;
                    }
                    if (l11Var.b >= 1 && !v11Var.c.contains(l11Var.a)) {
                        hashSet.add(l11Var.a);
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
                v11Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(v11Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(v11Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                o11Var = x11Var.d;
                ArrayList arrayList102 = o11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = o11Var.H;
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
                it2 = o11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (o11Var.c != 2) {
                }
                break;
            default:
                x11 x11Var2 = (x11) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (x11Var2.g) {
                    z2 = x11Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

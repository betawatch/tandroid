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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        lw0 lw0Var;
        wsb wsbVar;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        p11 p11Var;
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
                rt2 rt2Var = (rt2) this.c;
                k20.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                rt2Var.e();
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
                c57 c57Var = (c57) this.b;
                String str = (String) this.c;
                q50 q50Var = (q50) c57Var.c;
                String str2 = lbf.a;
                jc3 jc3Var = ((z94) q50Var).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1012, new ic3(U, str, (byte) 5));
                return;
            case 4:
                c57 c57Var2 = (c57) this.b;
                km2 km2Var = (km2) this.c;
                q50 q50Var2 = (q50) c57Var2.c;
                String str3 = lbf.a;
                ((z94) q50Var2).a.F.D(km2Var);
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
                gj9 gj9Var = q10.e;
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
                    y80Var.getMessagesController().a5(y80Var.h0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (y80Var.h0() > 0) {
                    h50.w(fj6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, fj6.c0(y80Var.h0() * 60), fj6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), v41.b0(y80Var), R.raw.fire_on, 36);
                    return;
                } else {
                    v41.b0(y80Var).Q(R.raw.fire_off, 36, fj6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, fj6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                tz4 tz4Var = (tz4) this.b;
                Object apply = ((y94) this.c).apply(tz4Var.f);
                tz4Var.f = apply;
                xf0 xf0Var = new xf0(tz4Var, apply, (byte) 1);
                krb krbVar = (krb) tz4Var.c;
                if (krbVar.a.getLooper().getThread().isAlive()) {
                    krbVar.f(xf0Var);
                    return;
                }
                return;
            case 8:
                ((ei0) this.b).d.d(hef.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                oj0 oj0Var = (oj0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    oj0Var.j = false;
                    ex7.e().k(ex7.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(oj0Var.d)) {
                    try {
                        new File(oj0Var.d).delete();
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                oj0Var.d = file.getAbsolutePath();
                oj0Var.f();
                oj0Var.k = 1.0f;
                oj0Var.j = false;
                ex7.e().k(ex7.Z4, new Object[0]);
                return;
            case 10:
                ml0 ml0Var = (ml0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = ml0Var.a;
                if (tLObject instanceof z9d) {
                    ml0Var.b = System.currentTimeMillis();
                    z9d z9dVar = (z9d) tLObject;
                    ml0Var.c = zzf.o(z9dVar);
                    mk7.w1(i10).o4(z9dVar.users, false);
                    cn7.c0(i10).s1(z9dVar.users, null, true, true);
                    SharedPreferences.Editor edit = mk7.w1(i10).d4.edit();
                    edit.putLong("bday_check", ml0Var.b);
                    ll0 ll0Var = new ll0();
                    ll0Var.a = z9dVar.contacts;
                    SerializedData serializedData = new SerializedData(ll0Var.getObjectSize());
                    ll0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    ex7.f(i10).k(ex7.p5, new Object[0]);
                    ml0Var.e = false;
                    return;
                }
                return;
            case 11:
                cn7 cn7Var = (cn7) this.b;
                ubf ubfVar = (ubf) this.c;
                HashMap j0 = cn7Var.j0();
                if (j0.isEmpty()) {
                    return;
                }
                nm.h3(new qh(ubfVar, j0, (byte) 1));
                return;
            case 12:
                ((mca) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((rp0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((ca5) this.b).a((ArrayList) this.c);
                return;
            case 15:
                o41 I = v41.b0((yv1) this.b).I(R.raw.stars_send, fj6.M0(2131744512, null), nm.X2(fj6.H(',', "StarsGiveawaySentPopupInfo", (int) ((etc) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                ex7.f(t9f.w0).k(ex7.Y2, ((yp0) this.b).V1, Boolean.TRUE, (ymc) this.c);
                return;
            case 17:
                hq0 hq0Var = (hq0) this.b;
                ujd ujdVar = (ujd) this.c;
                hq0Var.X = ujdVar;
                if (ujdVar != null) {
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
                    } else if (!TextUtils.equals(((jfb) arrayList2.get(i11)).E, str4)) {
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
                if (tLObject2 instanceof nhd) {
                    nhd nhdVar = (nhd) tLObject2;
                    mk7.w1(i12).o4(nhdVar.users, false);
                    if (yu0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    yu0Var.c = nhdVar.count;
                    arrayList3.addAll(nhdVar.connected_bots);
                    yu0Var.d = nhdVar.connected_bots.isEmpty() || arrayList3.size() >= yu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    yu0Var.h = true;
                    yu0Var.d = true;
                }
                yu0Var.g = false;
                ex7 f = ex7.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(yu0Var.b);
                f.k(ex7.S3, objArr);
                return;
            case 20:
                zu0 zu0Var = (zu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = zu0Var.a;
                ArrayList arrayList4 = zu0Var.e;
                if (tLObject3 instanceof cjd) {
                    cjd cjdVar = (cjd) tLObject3;
                    mk7.w1(i13).o4(cjdVar.users, false);
                    if (zu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    zu0Var.c = cjdVar.count;
                    arrayList4.addAll(cjdVar.suggested_bots);
                    zu0Var.j = cjdVar.next_offset;
                    zu0Var.d = cjdVar.suggested_bots.isEmpty() || arrayList4.size() >= zu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    zu0Var.i = true;
                    zu0Var.d = true;
                }
                zu0Var.h = false;
                ex7 f2 = ex7.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(zu0Var.b);
                f2.k(ex7.R3, objArr2);
                return;
            case 21:
                hx0 hx0Var2 = (hx0) this.b;
                fx0 fx0Var = (fx0) this.c;
                qq0 qq0Var = hx0Var2.n0;
                qq0Var.f = true;
                qq0Var.i();
                hx0Var2.s(fx0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (hx0Var = botWebViewContainer$BotWebViewProxy.a) == null || (lw0Var = hx0Var.c) == null) {
                    return;
                }
                lw0Var.s(arrayList5);
                return;
            case 23:
                ny0 ny0Var = (ny0) this.b;
                l2d l2dVar = (l2d) this.c;
                if (l2dVar == null || (wsbVar = l2dVar.bot_info) == null || (botappsettings = wsbVar.app_settings) == null) {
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
                o41 Q = new v41(ny0Var3.u0, ny0Var3.J).Q(R.raw.contact_check, 36, nm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                p11 p11Var2 = (p11) this.b;
                f11 f11Var = (f11) this.c;
                if (p11Var2.d.get(Long.valueOf(f11Var.a)) == f11Var && f11Var.h == null && p11Var2.c == 2) {
                    p11Var2.p(f11Var);
                    return;
                }
                return;
            case 27:
                p11 p11Var3 = (p11) this.b;
                k11 k11Var = (k11) this.c;
                if (p11Var3.P.contains(k11Var)) {
                    p11Var3.q(k11Var);
                    return;
                }
                return;
            case 28:
                y11 y11Var = (y11) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                w11 w11Var = y11Var.i;
                w11Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new ua((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    m11 m11Var = (m11) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((m11) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!w11Var.d.contains(str5)) {
                                Long l = (Long) w11Var.g.get(str5);
                                w11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                w11Var.j.remove(str5);
                            }
                        }
                        w11Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(w11Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = w11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    w11Var.h.remove(str6);
                                    w11Var.i.remove(str6);
                                    w11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(w11Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                w11Var.g.remove(str7);
                            }
                        }
                        p11Var = y11Var.d;
                        ArrayList arrayList10 = p11Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = p11Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            m11 m11Var2 = (m11) obj5;
                            hashMap2.put(m11Var2.a, Integer.valueOf(m11Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            m11 m11Var3 = (m11) obj6;
                            Integer num = (Integer) hashMap2.get(m11Var3.a);
                            if (num != null && m11Var3.b > num.intValue()) {
                                String str8 = m11Var3.a;
                                e11 e11Var = p11Var.a;
                                int indexOf = arrayList11.indexOf(p11Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = p11Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    j11 j11Var = p11Var.L;
                                    if (j11Var != null && j11Var.b > e11Var.h()) {
                                        arrayList12.add((l11) p11Var.L.e);
                                    }
                                    arrayList12.addAll(p11Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        l11 l11Var = (l11) obj7;
                                        ArrayList arrayList13 = l11Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            o11 o11Var = (o11) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (o11Var.a.equals(str8) && o11Var.c < i15) {
                                                k11 k11Var2 = new k11(l11Var, str8, o11Var.b, i15);
                                                arrayList10.add(k11Var2);
                                                p11Var.q(k11Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = nu8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    e11Var.a(p.toString());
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
                            if (p11Var.l(((k11) arrayList10.get(size6)).b) == null) {
                                p11Var.f((k11) arrayList10.remove(size6));
                            }
                        }
                        it2 = p11Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((f11) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                n11 n11Var = (n11) ((Map.Entry) it3.next()).getValue();
                                if (p11Var.l(n11Var.a) == null) {
                                    p11Var.g(n11Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (p11Var.c != 2) {
                            p11Var.j();
                            p11Var.w();
                            return;
                        }
                        return;
                    }
                    if (m11Var.b >= 1 && !w11Var.c.contains(m11Var.a)) {
                        hashSet.add(m11Var.a);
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
                w11Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(w11Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(w11Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                p11Var = y11Var.d;
                ArrayList arrayList102 = p11Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = p11Var.H;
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
                it2 = p11Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (p11Var.c != 2) {
                }
                break;
            default:
                y11 y11Var2 = (y11) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (y11Var2.g) {
                    z2 = y11Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}

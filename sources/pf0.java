// default package

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pf0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public pf0(ll2 ll2Var, byte[] bArr) {
        this.f = ll2Var;
        this.a = ll2Var.e;
        this.c = ll2Var.d;
        this.d = ll2Var.f;
        vve vveVar = new vve();
        vveVar.a = 0L;
        vveVar.b = 0L;
        vveVar.c = 0;
        if (awe.a == null) {
            synchronized (noe.a) {
                if (awe.a == null) {
                    awe.a = new awe[0];
                }
            }
        }
        vveVar.d = awe.a;
        byte[] bArr2 = cyd.b;
        vveVar.e = bArr2;
        vveVar.f = bArr2;
        vveVar.h = "";
        vveVar.n = "";
        vveVar.r = "";
        vveVar.s = 180000L;
        vveVar.w = bArr2;
        vveVar.x = "";
        vveVar.y = cyd.a;
        vveVar.E = false;
        this.e = vveVar;
        this.b = false;
        vveVar.E = lod.a(ll2Var.a);
        ll2Var.h.getClass();
        vveVar.a = System.currentTimeMillis();
        ll2Var.h.getClass();
        vveVar.b = SystemClock.elapsedRealtime();
        vveVar.s = TimeZone.getDefault().getOffset(vveVar.a) / 1000;
        vveVar.f = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        List e;
        String str;
        String str2;
        int i;
        long parseLong;
        long parseLong2;
        boolean g;
        hue hueVar;
        ll2 ll2Var = (ll2) this.f;
        if (this.b) {
            cub.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        huf hufVar = new huf(ll2Var.b, ll2Var.c, this.a, (String) this.c, (jqe) this.d);
        vve vveVar = (vve) this.e;
        pce pceVar = new pce(hufVar, vveVar);
        Context context = ll2Var.i.a;
        byte b = 0;
        int i2 = vveVar != null ? vveVar.c : 0;
        boolean booleanValue = ((Boolean) rqf.i.a()).booleanValue();
        bld bldVar = null;
        String str3 = hufVar.h;
        int i3 = hufVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = rqf.e;
                    lpd lpdVar = (lpd) concurrentHashMap.get(str3);
                    if (lpdVar == null) {
                        on9 on9Var = rqf.c;
                        iue f = iue.f();
                        on9Var.getClass();
                        frd frdVar = new frd(on9Var, str3, f);
                        lpdVar = (lpd) concurrentHashMap.putIfAbsent(str3, frdVar);
                        if (lpdVar == null) {
                            lpdVar = frdVar;
                        }
                    }
                    e = ((iue) lpdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    hue hueVar2 = (hue) it.next();
                    if (!hueVar2.f() || hueVar2.e() == 0 || hueVar2.e() == i2) {
                        if (!rqf.b(rqf.a(rqf.d(context), hueVar2.g()), hueVar2.h(), hueVar2.i())) {
                            z = false;
                            break;
                        }
                    }
                }
            }
        } else {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null || !rqf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = rqf.f;
                    lpd lpdVar2 = (lpd) hashMap.get(str3);
                    if (lpdVar2 == null) {
                        on9 on9Var2 = rqf.d;
                        on9Var2.getClass();
                        uqd uqdVar = new uqd(on9Var2, str3, bldVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, uqdVar);
                        lpdVar2 = uqdVar;
                    }
                    str = (String) lpdVar2.a();
                }
                if (str != null) {
                    int indexOf = str.indexOf(44);
                    if (indexOf >= 0) {
                        str2 = str.substring(0, indexOf);
                        i = indexOf + 1;
                    } else {
                        str2 = "";
                        i = 0;
                    }
                    int indexOf2 = str.indexOf(47, i);
                    if (indexOf2 <= 0) {
                        Log.e("LogSamplerImpl", str.length() != 0 ? "Failed to parse the rule: ".concat(str) : new String("Failed to parse the rule: "));
                    } else {
                        try {
                            parseLong = Long.parseLong(str.substring(i, indexOf2));
                            parseLong2 = Long.parseLong(str.substring(indexOf2 + 1));
                        } catch (NumberFormatException e2) {
                            Log.e("LogSamplerImpl", str.length() != 0 ? "parseLong() failed while parsing: ".concat(str) : new String("parseLong() failed while parsing: "), e2);
                        }
                        if (parseLong < 0 || parseLong2 < 0) {
                            StringBuilder sb = new StringBuilder(72);
                            sb.append("negative values not supported: ");
                            sb.append(parseLong);
                            sb.append("/");
                            sb.append(parseLong2);
                            Log.e("LogSamplerImpl", sb.toString());
                        } else {
                            gue j = hue.j();
                            j.b();
                            ((hue) j.b).k(str2);
                            j.b();
                            ((hue) j.b).l(parseLong);
                            j.b();
                            ((hue) j.b).m(parseLong2);
                            b2e c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                wce wceVar = wce.c;
                                wceVar.getClass();
                                g = wceVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new is2();
                            }
                            hueVar = (hue) c;
                            if (hueVar != null) {
                                z = rqf.b(rqf.a(rqf.d(context), hueVar.g()), hueVar.h(), hueVar.i());
                            }
                        }
                    }
                }
                hueVar = null;
                if (hueVar != null) {
                }
            }
        }
        if (!z) {
            new xdb(bldVar, b).a(Status.e);
            return;
        }
        ne4 ne4Var = ll2Var.g;
        ne4Var.getClass();
        ne4Var.d(2, new dve(pceVar, ne4Var.i));
    }

    public final Object b() {
        ArrayList arrayList = (ArrayList) this.d;
        if (((ArrayList) this.c).isEmpty()) {
            return null;
        }
        Object obj = this.f;
        if (this.a >= arrayList.size()) {
            if (this.b) {
                Collections.shuffle(arrayList, (Random) this.e);
                this.a = 0;
            } else {
                this.a = 0;
            }
        }
        int i = this.a;
        this.a = i + 1;
        this.f = arrayList.get(i);
        return obj;
    }

    public pf0(ArrayList arrayList) {
        this.b = true;
        ArrayList arrayList2 = new ArrayList(arrayList == null ? new ArrayList() : arrayList);
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.d = arrayList3;
        this.a = 0;
        Random random = new Random();
        this.e = random;
        Collections.shuffle(arrayList3, random);
        this.a = 0;
        b();
    }
}

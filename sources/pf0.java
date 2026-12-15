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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        lse lseVar = new lse();
        lseVar.a = 0L;
        lseVar.b = 0L;
        lseVar.c = 0;
        if (qse.a == null) {
            synchronized (cle.a) {
                if (qse.a == null) {
                    qse.a = new qse[0];
                }
            }
        }
        lseVar.d = qse.a;
        byte[] bArr2 = hxd.b;
        lseVar.e = bArr2;
        lseVar.f = bArr2;
        lseVar.h = "";
        lseVar.n = "";
        lseVar.r = "";
        lseVar.s = 180000L;
        lseVar.w = bArr2;
        lseVar.x = "";
        lseVar.y = hxd.a;
        lseVar.E = false;
        this.e = lseVar;
        this.b = false;
        lseVar.E = bld.a(ll2Var.a);
        ll2Var.h.getClass();
        lseVar.a = System.currentTimeMillis();
        ll2Var.h.getClass();
        lseVar.b = SystemClock.elapsedRealtime();
        lseVar.s = TimeZone.getDefault().getOffset(lseVar.a) / 1000;
        lseVar.f = bArr;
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
        xqe xqeVar;
        ll2 ll2Var = (ll2) this.f;
        if (this.b) {
            trb.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        xqf xqfVar = new xqf(ll2Var.b, ll2Var.c, this.a, (String) this.c, (zme) this.d);
        lse lseVar = (lse) this.e;
        f9e f9eVar = new f9e(xqfVar, lseVar);
        Context context = ll2Var.i.a;
        byte b = 0;
        int i2 = lseVar != null ? lseVar.c : 0;
        boolean booleanValue = ((Boolean) gnf.i.a()).booleanValue();
        phd phdVar = null;
        String str3 = xqfVar.h;
        int i3 = xqfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = gnf.e;
                    bmd bmdVar = (bmd) concurrentHashMap.get(str3);
                    if (bmdVar == null) {
                        cn9 cn9Var = gnf.c;
                        yqe f = yqe.f();
                        cn9Var.getClass();
                        vnd vndVar = new vnd(cn9Var, str3, f);
                        bmdVar = (bmd) concurrentHashMap.putIfAbsent(str3, vndVar);
                        if (bmdVar == null) {
                            bmdVar = vndVar;
                        }
                    }
                    e = ((yqe) bmdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    xqe xqeVar2 = (xqe) it.next();
                    if (!xqeVar2.f() || xqeVar2.e() == 0 || xqeVar2.e() == i2) {
                        if (!gnf.b(gnf.a(gnf.d(context), xqeVar2.g()), xqeVar2.h(), xqeVar2.i())) {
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
                if (context == null || !gnf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = gnf.f;
                    bmd bmdVar2 = (bmd) hashMap.get(str3);
                    if (bmdVar2 == null) {
                        cn9 cn9Var2 = gnf.d;
                        cn9Var2.getClass();
                        knd kndVar = new knd(cn9Var2, str3, phdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, kndVar);
                        bmdVar2 = kndVar;
                    }
                    str = (String) bmdVar2.a();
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
                            wqe j = xqe.j();
                            j.b();
                            ((xqe) j.b).k(str2);
                            j.b();
                            ((xqe) j.b).l(parseLong);
                            j.b();
                            ((xqe) j.b).m(parseLong2);
                            pyd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                m9e m9eVar = m9e.c;
                                m9eVar.getClass();
                                g = m9eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ks2();
                            }
                            xqeVar = (xqe) c;
                            if (xqeVar != null) {
                                z = gnf.b(gnf.a(gnf.d(context), xqeVar.g()), xqeVar.h(), xqeVar.i());
                            }
                        }
                    }
                }
                xqeVar = null;
                if (xqeVar != null) {
                }
            }
        }
        if (!z) {
            new bcb(phdVar, b).a(Status.e);
            return;
        }
        qe4 qe4Var = ll2Var.g;
        qe4Var.getClass();
        qe4Var.d(2, new tre(f9eVar, qe4Var.i));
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

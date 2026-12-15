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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        nse nseVar = new nse();
        nseVar.a = 0L;
        nseVar.b = 0L;
        nseVar.c = 0;
        if (sse.a == null) {
            synchronized (ele.a) {
                if (sse.a == null) {
                    sse.a = new sse[0];
                }
            }
        }
        nseVar.d = sse.a;
        byte[] bArr2 = jxd.b;
        nseVar.e = bArr2;
        nseVar.f = bArr2;
        nseVar.h = "";
        nseVar.n = "";
        nseVar.r = "";
        nseVar.s = 180000L;
        nseVar.w = bArr2;
        nseVar.x = "";
        nseVar.y = jxd.a;
        nseVar.E = false;
        this.e = nseVar;
        this.b = false;
        nseVar.E = dld.a(ll2Var.a);
        ll2Var.h.getClass();
        nseVar.a = System.currentTimeMillis();
        ll2Var.h.getClass();
        nseVar.b = SystemClock.elapsedRealtime();
        nseVar.s = TimeZone.getDefault().getOffset(nseVar.a) / 1000;
        nseVar.f = bArr;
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
        zqe zqeVar;
        ll2 ll2Var = (ll2) this.f;
        if (this.b) {
            vrb.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        zqf zqfVar = new zqf(ll2Var.b, ll2Var.c, this.a, (String) this.c, (bne) this.d);
        nse nseVar = (nse) this.e;
        h9e h9eVar = new h9e(zqfVar, nseVar);
        Context context = ll2Var.i.a;
        byte b = 0;
        int i2 = nseVar != null ? nseVar.c : 0;
        boolean booleanValue = ((Boolean) inf.i.a()).booleanValue();
        rhd rhdVar = null;
        String str3 = zqfVar.h;
        int i3 = zqfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = inf.e;
                    dmd dmdVar = (dmd) concurrentHashMap.get(str3);
                    if (dmdVar == null) {
                        en9 en9Var = inf.c;
                        are f = are.f();
                        en9Var.getClass();
                        xnd xndVar = new xnd(en9Var, str3, f);
                        dmdVar = (dmd) concurrentHashMap.putIfAbsent(str3, xndVar);
                        if (dmdVar == null) {
                            dmdVar = xndVar;
                        }
                    }
                    e = ((are) dmdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    zqe zqeVar2 = (zqe) it.next();
                    if (!zqeVar2.f() || zqeVar2.e() == 0 || zqeVar2.e() == i2) {
                        if (!inf.b(inf.a(inf.d(context), zqeVar2.g()), zqeVar2.h(), zqeVar2.i())) {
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
                if (context == null || !inf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = inf.f;
                    dmd dmdVar2 = (dmd) hashMap.get(str3);
                    if (dmdVar2 == null) {
                        en9 en9Var2 = inf.d;
                        en9Var2.getClass();
                        mnd mndVar = new mnd(en9Var2, str3, rhdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, mndVar);
                        dmdVar2 = mndVar;
                    }
                    str = (String) dmdVar2.a();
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
                            yqe j = zqe.j();
                            j.b();
                            ((zqe) j.b).k(str2);
                            j.b();
                            ((zqe) j.b).l(parseLong);
                            j.b();
                            ((zqe) j.b).m(parseLong2);
                            ryd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                o9e o9eVar = o9e.c;
                                o9eVar.getClass();
                                g = o9eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ks2();
                            }
                            zqeVar = (zqe) c;
                            if (zqeVar != null) {
                                z = inf.b(inf.a(inf.d(context), zqeVar.g()), zqeVar.h(), zqeVar.i());
                            }
                        }
                    }
                }
                zqeVar = null;
                if (zqeVar != null) {
                }
            }
        }
        if (!z) {
            new dcb(rhdVar, b).a(Status.e);
            return;
        }
        qe4 qe4Var = ll2Var.g;
        qe4Var.getClass();
        qe4Var.d(2, new vre(h9eVar, qe4Var.i));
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

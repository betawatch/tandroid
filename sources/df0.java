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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class df0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public df0(qk2 qk2Var, byte[] bArr) {
        this.f = qk2Var;
        this.a = qk2Var.e;
        this.c = qk2Var.d;
        this.d = qk2Var.f;
        boe boeVar = new boe();
        boeVar.a = 0L;
        boeVar.b = 0L;
        boeVar.c = 0;
        if (goe.a == null) {
            synchronized (sge.a) {
                if (goe.a == null) {
                    goe.a = new goe[0];
                }
            }
        }
        boeVar.d = goe.a;
        byte[] bArr2 = ysd.b;
        boeVar.e = bArr2;
        boeVar.f = bArr2;
        boeVar.h = "";
        boeVar.n = "";
        boeVar.r = "";
        boeVar.s = 180000L;
        boeVar.w = bArr2;
        boeVar.x = "";
        boeVar.y = ysd.a;
        boeVar.E = false;
        this.e = boeVar;
        this.b = false;
        boeVar.E = rgd.a(qk2Var.a);
        qk2Var.h.getClass();
        boeVar.a = System.currentTimeMillis();
        qk2Var.h.getClass();
        boeVar.b = SystemClock.elapsedRealtime();
        boeVar.s = TimeZone.getDefault().getOffset(boeVar.a) / 1000;
        boeVar.f = bArr;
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
        nme nmeVar;
        qk2 qk2Var = (qk2) this.f;
        if (this.b) {
            knb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        nmf nmfVar = new nmf(qk2Var.b, qk2Var.c, this.a, (String) this.c, (pie) this.d);
        boe boeVar = (boe) this.e;
        v4e v4eVar = new v4e(nmfVar, boeVar);
        Context context = qk2Var.i.a;
        byte b = 0;
        int i2 = boeVar != null ? boeVar.c : 0;
        boolean booleanValue = ((Boolean) xif.i.a()).booleanValue();
        gdd gddVar = null;
        String str3 = nmfVar.h;
        int i3 = nmfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = xif.e;
                    rhd rhdVar = (rhd) concurrentHashMap.get(str3);
                    if (rhdVar == null) {
                        ys9 ys9Var = xif.c;
                        ome f = ome.f();
                        ys9Var.getClass();
                        ljd ljdVar = new ljd(ys9Var, str3, f);
                        rhdVar = (rhd) concurrentHashMap.putIfAbsent(str3, ljdVar);
                        if (rhdVar == null) {
                            rhdVar = ljdVar;
                        }
                    }
                    e = ((ome) rhdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    nme nmeVar2 = (nme) it.next();
                    if (!nmeVar2.f() || nmeVar2.e() == 0 || nmeVar2.e() == i2) {
                        if (!xif.b(xif.a(xif.d(context), nmeVar2.g()), nmeVar2.h(), nmeVar2.i())) {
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
                if (context == null || !xif.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = xif.f;
                    rhd rhdVar2 = (rhd) hashMap.get(str3);
                    if (rhdVar2 == null) {
                        ys9 ys9Var2 = xif.d;
                        ys9Var2.getClass();
                        ajd ajdVar = new ajd(ys9Var2, str3, gddVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, ajdVar);
                        rhdVar2 = ajdVar;
                    }
                    str = (String) rhdVar2.a();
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
                            mme j = nme.j();
                            j.b();
                            ((nme) j.b).k(str2);
                            j.b();
                            ((nme) j.b).l(parseLong);
                            j.b();
                            ((nme) j.b).m(parseLong2);
                            fud c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                c5e c5eVar = c5e.c;
                                c5eVar.getClass();
                                g = c5eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new pr2();
                            }
                            nmeVar = (nme) c;
                            if (nmeVar != null) {
                                z = xif.b(xif.a(xif.d(context), nmeVar.g()), nmeVar.h(), nmeVar.i());
                            }
                        }
                    }
                }
                nmeVar = null;
                if (nmeVar != null) {
                }
            }
        }
        if (!z) {
            new x7b(gddVar, b).a(Status.e);
            return;
        }
        jd4 jd4Var = qk2Var.g;
        jd4Var.getClass();
        jd4Var.d(2, new jne(v4eVar, jd4Var.i));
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

    public df0(ArrayList arrayList) {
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

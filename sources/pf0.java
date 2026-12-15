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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        zre zreVar = new zre();
        zreVar.a = 0L;
        zreVar.b = 0L;
        zreVar.c = 0;
        if (ese.a == null) {
            synchronized (qke.a) {
                if (ese.a == null) {
                    ese.a = new ese[0];
                }
            }
        }
        zreVar.d = ese.a;
        byte[] bArr2 = vwd.b;
        zreVar.e = bArr2;
        zreVar.f = bArr2;
        zreVar.h = "";
        zreVar.n = "";
        zreVar.r = "";
        zreVar.s = 180000L;
        zreVar.w = bArr2;
        zreVar.x = "";
        zreVar.y = vwd.a;
        zreVar.E = false;
        this.e = zreVar;
        this.b = false;
        zreVar.E = qkd.a(ll2Var.a);
        ll2Var.h.getClass();
        zreVar.a = System.currentTimeMillis();
        ll2Var.h.getClass();
        zreVar.b = SystemClock.elapsedRealtime();
        zreVar.s = TimeZone.getDefault().getOffset(zreVar.a) / 1000;
        zreVar.f = bArr;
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
        lqe lqeVar;
        ll2 ll2Var = (ll2) this.f;
        if (this.b) {
            irb.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        lqf lqfVar = new lqf(ll2Var.b, ll2Var.c, this.a, (String) this.c, (nme) this.d);
        zre zreVar = (zre) this.e;
        t8e t8eVar = new t8e(lqfVar, zreVar);
        Context context = ll2Var.i.a;
        byte b = 0;
        int i2 = zreVar != null ? zreVar.c : 0;
        boolean booleanValue = ((Boolean) umf.i.a()).booleanValue();
        ehd ehdVar = null;
        String str3 = lqfVar.h;
        int i3 = lqfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = umf.e;
                    qld qldVar = (qld) concurrentHashMap.get(str3);
                    if (qldVar == null) {
                        ym9 ym9Var = umf.c;
                        mqe f = mqe.f();
                        ym9Var.getClass();
                        knd kndVar = new knd(ym9Var, str3, f);
                        qldVar = (qld) concurrentHashMap.putIfAbsent(str3, kndVar);
                        if (qldVar == null) {
                            qldVar = kndVar;
                        }
                    }
                    e = ((mqe) qldVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    lqe lqeVar2 = (lqe) it.next();
                    if (!lqeVar2.f() || lqeVar2.e() == 0 || lqeVar2.e() == i2) {
                        if (!umf.b(umf.a(umf.d(context), lqeVar2.g()), lqeVar2.h(), lqeVar2.i())) {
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
                if (context == null || !umf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = umf.f;
                    qld qldVar2 = (qld) hashMap.get(str3);
                    if (qldVar2 == null) {
                        ym9 ym9Var2 = umf.d;
                        ym9Var2.getClass();
                        zmd zmdVar = new zmd(ym9Var2, str3, ehdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, zmdVar);
                        qldVar2 = zmdVar;
                    }
                    str = (String) qldVar2.a();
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
                            kqe j = lqe.j();
                            j.b();
                            ((lqe) j.b).k(str2);
                            j.b();
                            ((lqe) j.b).l(parseLong);
                            j.b();
                            ((lqe) j.b).m(parseLong2);
                            dyd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                a9e a9eVar = a9e.c;
                                a9eVar.getClass();
                                g = a9eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ks2();
                            }
                            lqeVar = (lqe) c;
                            if (lqeVar != null) {
                                z = umf.b(umf.a(umf.d(context), lqeVar.g()), lqeVar.h(), lqeVar.i());
                            }
                        }
                    }
                }
                lqeVar = null;
                if (lqeVar != null) {
                }
            }
        }
        if (!z) {
            new xbb(ehdVar, b).a(Status.e);
            return;
        }
        ne4 ne4Var = ll2Var.g;
        ne4Var.getClass();
        ne4Var.d(2, new hre(t8eVar, ne4Var.i));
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

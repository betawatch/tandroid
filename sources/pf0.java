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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        jse jseVar = new jse();
        jseVar.a = 0L;
        jseVar.b = 0L;
        jseVar.c = 0;
        if (ose.a == null) {
            synchronized (ale.a) {
                if (ose.a == null) {
                    ose.a = new ose[0];
                }
            }
        }
        jseVar.d = ose.a;
        byte[] bArr2 = fxd.b;
        jseVar.e = bArr2;
        jseVar.f = bArr2;
        jseVar.h = "";
        jseVar.n = "";
        jseVar.r = "";
        jseVar.s = 180000L;
        jseVar.w = bArr2;
        jseVar.x = "";
        jseVar.y = fxd.a;
        jseVar.E = false;
        this.e = jseVar;
        this.b = false;
        jseVar.E = zkd.a(ll2Var.a);
        ll2Var.h.getClass();
        jseVar.a = System.currentTimeMillis();
        ll2Var.h.getClass();
        jseVar.b = SystemClock.elapsedRealtime();
        jseVar.s = TimeZone.getDefault().getOffset(jseVar.a) / 1000;
        jseVar.f = bArr;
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
        vqe vqeVar;
        ll2 ll2Var = (ll2) this.f;
        if (this.b) {
            prb.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        vqf vqfVar = new vqf(ll2Var.b, ll2Var.c, this.a, (String) this.c, (xme) this.d);
        jse jseVar = (jse) this.e;
        d9e d9eVar = new d9e(vqfVar, jseVar);
        Context context = ll2Var.i.a;
        byte b = 0;
        int i2 = jseVar != null ? jseVar.c : 0;
        boolean booleanValue = ((Boolean) enf.i.a()).booleanValue();
        nhd nhdVar = null;
        String str3 = vqfVar.h;
        int i3 = vqfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = enf.e;
                    zld zldVar = (zld) concurrentHashMap.get(str3);
                    if (zldVar == null) {
                        bn9 bn9Var = enf.c;
                        wqe f = wqe.f();
                        bn9Var.getClass();
                        tnd tndVar = new tnd(bn9Var, str3, f);
                        zldVar = (zld) concurrentHashMap.putIfAbsent(str3, tndVar);
                        if (zldVar == null) {
                            zldVar = tndVar;
                        }
                    }
                    e = ((wqe) zldVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    vqe vqeVar2 = (vqe) it.next();
                    if (!vqeVar2.f() || vqeVar2.e() == 0 || vqeVar2.e() == i2) {
                        if (!enf.b(enf.a(enf.d(context), vqeVar2.g()), vqeVar2.h(), vqeVar2.i())) {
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
                if (context == null || !enf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = enf.f;
                    zld zldVar2 = (zld) hashMap.get(str3);
                    if (zldVar2 == null) {
                        bn9 bn9Var2 = enf.d;
                        bn9Var2.getClass();
                        ind indVar = new ind(bn9Var2, str3, nhdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, indVar);
                        zldVar2 = indVar;
                    }
                    str = (String) zldVar2.a();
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
                            uqe j = vqe.j();
                            j.b();
                            ((vqe) j.b).k(str2);
                            j.b();
                            ((vqe) j.b).l(parseLong);
                            j.b();
                            ((vqe) j.b).m(parseLong2);
                            nyd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                k9e k9eVar = k9e.c;
                                k9eVar.getClass();
                                g = k9eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ks2();
                            }
                            vqeVar = (vqe) c;
                            if (vqeVar != null) {
                                z = enf.b(enf.a(enf.d(context), vqeVar.g()), vqeVar.h(), vqeVar.i());
                            }
                        }
                    }
                }
                vqeVar = null;
                if (vqeVar != null) {
                }
            }
        }
        if (!z) {
            new acb(nhdVar, b).a(Status.e);
            return;
        }
        pe4 pe4Var = ll2Var.g;
        pe4Var.getClass();
        pe4Var.d(2, new rre(d9eVar, pe4Var.i));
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

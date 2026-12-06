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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jf0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public jf0(vk2 vk2Var, byte[] bArr) {
        this.f = vk2Var;
        this.a = vk2Var.e;
        this.c = vk2Var.d;
        this.d = vk2Var.f;
        vpe vpeVar = new vpe();
        vpeVar.a = 0L;
        vpeVar.b = 0L;
        vpeVar.c = 0;
        if (aqe.a == null) {
            synchronized (mie.a) {
                if (aqe.a == null) {
                    aqe.a = new aqe[0];
                }
            }
        }
        vpeVar.d = aqe.a;
        byte[] bArr2 = sud.b;
        vpeVar.e = bArr2;
        vpeVar.f = bArr2;
        vpeVar.h = "";
        vpeVar.n = "";
        vpeVar.r = "";
        vpeVar.s = 180000L;
        vpeVar.w = bArr2;
        vpeVar.x = "";
        vpeVar.y = sud.a;
        vpeVar.E = false;
        this.e = vpeVar;
        this.b = false;
        vpeVar.E = lid.a(vk2Var.a);
        vk2Var.h.getClass();
        vpeVar.a = System.currentTimeMillis();
        vk2Var.h.getClass();
        vpeVar.b = SystemClock.elapsedRealtime();
        vpeVar.s = TimeZone.getDefault().getOffset(vpeVar.a) / 1000;
        vpeVar.f = bArr;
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
        hoe hoeVar;
        vk2 vk2Var = (vk2) this.f;
        if (this.b) {
            fpb.c("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        hof hofVar = new hof(vk2Var.b, vk2Var.c, this.a, (String) this.c, (jke) this.d);
        vpe vpeVar = (vpe) this.e;
        p6e p6eVar = new p6e(hofVar, vpeVar);
        Context context = vk2Var.i.a;
        byte b = 0;
        int i2 = vpeVar != null ? vpeVar.c : 0;
        boolean booleanValue = ((Boolean) rkf.i.a()).booleanValue();
        afd afdVar = null;
        String str3 = hofVar.h;
        int i3 = hofVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = rkf.e;
                    ljd ljdVar = (ljd) concurrentHashMap.get(str3);
                    if (ljdVar == null) {
                        ou9 ou9Var = rkf.c;
                        ioe f = ioe.f();
                        ou9Var.getClass();
                        fld fldVar = new fld(ou9Var, str3, f);
                        ljdVar = (ljd) concurrentHashMap.putIfAbsent(str3, fldVar);
                        if (ljdVar == null) {
                            ljdVar = fldVar;
                        }
                    }
                    e = ((ioe) ljdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    hoe hoeVar2 = (hoe) it.next();
                    if (!hoeVar2.f() || hoeVar2.e() == 0 || hoeVar2.e() == i2) {
                        if (!rkf.b(rkf.a(rkf.d(context), hoeVar2.g()), hoeVar2.h(), hoeVar2.i())) {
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
                if (context == null || !rkf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = rkf.f;
                    ljd ljdVar2 = (ljd) hashMap.get(str3);
                    if (ljdVar2 == null) {
                        ou9 ou9Var2 = rkf.d;
                        ou9Var2.getClass();
                        ukd ukdVar = new ukd(ou9Var2, str3, afdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, ukdVar);
                        ljdVar2 = ukdVar;
                    }
                    str = (String) ljdVar2.a();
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
                            goe j = hoe.j();
                            j.b();
                            ((hoe) j.b).k(str2);
                            j.b();
                            ((hoe) j.b).l(parseLong);
                            j.b();
                            ((hoe) j.b).m(parseLong2);
                            zvd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                w6e w6eVar = w6e.c;
                                w6eVar.getClass();
                                g = w6eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ur2();
                            }
                            hoeVar = (hoe) c;
                            if (hoeVar != null) {
                                z = rkf.b(rkf.a(rkf.d(context), hoeVar.g()), hoeVar.h(), hoeVar.i());
                            }
                        }
                    }
                }
                hoeVar = null;
                if (hoeVar != null) {
                }
            }
        }
        if (!z) {
            new t9b(afdVar, b).a(Status.e);
            return;
        }
        wd4 wd4Var = vk2Var.g;
        wd4Var.getClass();
        wd4Var.d(2, new dpe(p6eVar, wd4Var.i));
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

    public jf0(ArrayList arrayList) {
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

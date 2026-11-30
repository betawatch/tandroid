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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ge0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public ge0(jj2 jj2Var, byte[] bArr) {
        this.f = jj2Var;
        this.a = jj2Var.e;
        this.c = jj2Var.d;
        this.d = jj2Var.f;
        hke hkeVar = new hke();
        hkeVar.a = 0L;
        hkeVar.b = 0L;
        hkeVar.c = 0;
        if (mke.a == null) {
            synchronized (wce.a) {
                if (mke.a == null) {
                    mke.a = new mke[0];
                }
            }
        }
        hkeVar.d = mke.a;
        byte[] bArr2 = kmd.b;
        hkeVar.e = bArr2;
        hkeVar.f = bArr2;
        hkeVar.h = "";
        hkeVar.n = "";
        hkeVar.r = "";
        hkeVar.s = 180000L;
        hkeVar.w = bArr2;
        hkeVar.x = "";
        hkeVar.y = kmd.a;
        hkeVar.E = false;
        this.e = hkeVar;
        this.b = false;
        hkeVar.E = wcd.a(jj2Var.a);
        jj2Var.h.getClass();
        hkeVar.a = System.currentTimeMillis();
        jj2Var.h.getClass();
        hkeVar.b = SystemClock.elapsedRealtime();
        hkeVar.s = TimeZone.getDefault().getOffset(hkeVar.a) / 1000;
        hkeVar.f = bArr;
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
        sie sieVar;
        jj2 jj2Var = (jj2) this.f;
        if (this.b) {
            wtb.i("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        sif sifVar = new sif(jj2Var.b, jj2Var.c, this.a, (String) this.c, (uee) this.d);
        hke hkeVar = (hke) this.e;
        z0e z0eVar = new z0e(sifVar, hkeVar);
        Context context = jj2Var.i.a;
        byte b = 0;
        int i2 = hkeVar != null ? hkeVar.c : 0;
        boolean booleanValue = ((Boolean) cff.i.a()).booleanValue();
        l9d l9dVar = null;
        String str3 = sifVar.h;
        int i3 = sifVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = cff.e;
                    wdd wddVar = (wdd) concurrentHashMap.get(str3);
                    if (wddVar == null) {
                        uq9 uq9Var = cff.c;
                        tie f = tie.f();
                        uq9Var.getClass();
                        qfd qfdVar = new qfd(uq9Var, str3, f);
                        wddVar = (wdd) concurrentHashMap.putIfAbsent(str3, qfdVar);
                        if (wddVar == null) {
                            wddVar = qfdVar;
                        }
                    }
                    e = ((tie) wddVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    sie sieVar2 = (sie) it.next();
                    if (!sieVar2.f() || sieVar2.e() == 0 || sieVar2.e() == i2) {
                        if (!cff.b(cff.a(cff.d(context), sieVar2.g()), sieVar2.h(), sieVar2.i())) {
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
                if (context == null || !cff.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = cff.f;
                    wdd wddVar2 = (wdd) hashMap.get(str3);
                    if (wddVar2 == null) {
                        uq9 uq9Var2 = cff.d;
                        uq9Var2.getClass();
                        ffd ffdVar = new ffd(uq9Var2, str3, l9dVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, ffdVar);
                        wddVar2 = ffdVar;
                    }
                    str = (String) wddVar2.a();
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
                            rie j = sie.j();
                            j.b();
                            ((sie) j.b).k(str2);
                            j.b();
                            ((sie) j.b).l(parseLong);
                            j.b();
                            ((sie) j.b).m(parseLong2);
                            jqd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                g1e g1eVar = g1e.c;
                                g1eVar.getClass();
                                g = g1eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new iq2();
                            }
                            sieVar = (sie) c;
                            if (sieVar != null) {
                                z = cff.b(cff.a(cff.d(context), sieVar.g()), sieVar.h(), sieVar.i());
                            }
                        }
                    }
                }
                sieVar = null;
                if (sieVar != null) {
                }
            }
        }
        if (!z) {
            new s4b(l9dVar, b).a(Status.e);
            return;
        }
        mb4 mb4Var = jj2Var.g;
        mb4Var.getClass();
        mb4Var.d(2, new oje(z0eVar, mb4Var.i));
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

    public ge0(ArrayList arrayList) {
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

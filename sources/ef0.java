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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ef0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public ef0(rk2 rk2Var, byte[] bArr) {
        this.f = rk2Var;
        this.a = rk2Var.e;
        this.c = rk2Var.d;
        this.d = rk2Var.f;
        aoe aoeVar = new aoe();
        aoeVar.a = 0L;
        aoeVar.b = 0L;
        aoeVar.c = 0;
        if (foe.a == null) {
            synchronized (rge.a) {
                if (foe.a == null) {
                    foe.a = new foe[0];
                }
            }
        }
        aoeVar.d = foe.a;
        byte[] bArr2 = xsd.b;
        aoeVar.e = bArr2;
        aoeVar.f = bArr2;
        aoeVar.h = "";
        aoeVar.n = "";
        aoeVar.r = "";
        aoeVar.s = 180000L;
        aoeVar.w = bArr2;
        aoeVar.x = "";
        aoeVar.y = xsd.a;
        aoeVar.E = false;
        this.e = aoeVar;
        this.b = false;
        aoeVar.E = qgd.a(rk2Var.a);
        rk2Var.h.getClass();
        aoeVar.a = System.currentTimeMillis();
        rk2Var.h.getClass();
        aoeVar.b = SystemClock.elapsedRealtime();
        aoeVar.s = TimeZone.getDefault().getOffset(aoeVar.a) / 1000;
        aoeVar.f = bArr;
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
        mme mmeVar;
        rk2 rk2Var = (rk2) this.f;
        if (this.b) {
            knb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        mmf mmfVar = new mmf(rk2Var.b, rk2Var.c, this.a, (String) this.c, (oie) this.d);
        aoe aoeVar = (aoe) this.e;
        u4e u4eVar = new u4e(mmfVar, aoeVar);
        Context context = rk2Var.i.a;
        byte b = 0;
        int i2 = aoeVar != null ? aoeVar.c : 0;
        boolean booleanValue = ((Boolean) wif.i.a()).booleanValue();
        fdd fddVar = null;
        String str3 = mmfVar.h;
        int i3 = mmfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = wif.e;
                    qhd qhdVar = (qhd) concurrentHashMap.get(str3);
                    if (qhdVar == null) {
                        ys9 ys9Var = wif.c;
                        nme f = nme.f();
                        ys9Var.getClass();
                        kjd kjdVar = new kjd(ys9Var, str3, f);
                        qhdVar = (qhd) concurrentHashMap.putIfAbsent(str3, kjdVar);
                        if (qhdVar == null) {
                            qhdVar = kjdVar;
                        }
                    }
                    e = ((nme) qhdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    mme mmeVar2 = (mme) it.next();
                    if (!mmeVar2.f() || mmeVar2.e() == 0 || mmeVar2.e() == i2) {
                        if (!wif.b(wif.a(wif.d(context), mmeVar2.g()), mmeVar2.h(), mmeVar2.i())) {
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
                if (context == null || !wif.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = wif.f;
                    qhd qhdVar2 = (qhd) hashMap.get(str3);
                    if (qhdVar2 == null) {
                        ys9 ys9Var2 = wif.d;
                        ys9Var2.getClass();
                        zid zidVar = new zid(ys9Var2, str3, fddVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, zidVar);
                        qhdVar2 = zidVar;
                    }
                    str = (String) qhdVar2.a();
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
                            lme j = mme.j();
                            j.b();
                            ((mme) j.b).k(str2);
                            j.b();
                            ((mme) j.b).l(parseLong);
                            j.b();
                            ((mme) j.b).m(parseLong2);
                            eud c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                b5e b5eVar = b5e.c;
                                b5eVar.getClass();
                                g = b5eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new qr2();
                            }
                            mmeVar = (mme) c;
                            if (mmeVar != null) {
                                z = wif.b(wif.a(wif.d(context), mmeVar.g()), mmeVar.h(), mmeVar.i());
                            }
                        }
                    }
                }
                mmeVar = null;
                if (mmeVar != null) {
                }
            }
        }
        if (!z) {
            new x7b(fddVar, b).a(Status.e);
            return;
        }
        jd4 jd4Var = rk2Var.g;
        jd4Var.getClass();
        jd4Var.d(2, new ine(u4eVar, jd4Var.i));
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

    public ef0(ArrayList arrayList) {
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

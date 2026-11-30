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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ge0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public ge0(kj2 kj2Var, byte[] bArr) {
        this.f = kj2Var;
        this.a = kj2Var.e;
        this.c = kj2Var.d;
        this.d = kj2Var.f;
        zle zleVar = new zle();
        zleVar.a = 0L;
        zleVar.b = 0L;
        zleVar.c = 0;
        if (eme.a == null) {
            synchronized (qee.a) {
                if (eme.a == null) {
                    eme.a = new eme[0];
                }
            }
        }
        zleVar.d = eme.a;
        byte[] bArr2 = uqd.b;
        zleVar.e = bArr2;
        zleVar.f = bArr2;
        zleVar.h = "";
        zleVar.n = "";
        zleVar.r = "";
        zleVar.s = 180000L;
        zleVar.w = bArr2;
        zleVar.x = "";
        zleVar.y = uqd.a;
        zleVar.E = false;
        this.e = zleVar;
        this.b = false;
        zleVar.E = oed.a(kj2Var.a);
        kj2Var.h.getClass();
        zleVar.a = System.currentTimeMillis();
        kj2Var.h.getClass();
        zleVar.b = SystemClock.elapsedRealtime();
        zleVar.s = TimeZone.getDefault().getOffset(zleVar.a) / 1000;
        zleVar.f = bArr;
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
        lke lkeVar;
        kj2 kj2Var = (kj2) this.f;
        if (this.b) {
            llb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        kkf kkfVar = new kkf(kj2Var.b, kj2Var.c, this.a, (String) this.c, (nge) this.d);
        zle zleVar = (zle) this.e;
        s2e s2eVar = new s2e(kkfVar, zleVar);
        Context context = kj2Var.i.a;
        byte b = 0;
        int i2 = zleVar != null ? zleVar.c : 0;
        boolean booleanValue = ((Boolean) ugf.i.a()).booleanValue();
        dbd dbdVar = null;
        String str3 = kkfVar.h;
        int i3 = kkfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = ugf.e;
                    ofd ofdVar = (ofd) concurrentHashMap.get(str3);
                    if (ofdVar == null) {
                        er9 er9Var = ugf.c;
                        mke f = mke.f();
                        er9Var.getClass();
                        ihd ihdVar = new ihd(er9Var, str3, f);
                        ofdVar = (ofd) concurrentHashMap.putIfAbsent(str3, ihdVar);
                        if (ofdVar == null) {
                            ofdVar = ihdVar;
                        }
                    }
                    e = ((mke) ofdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    lke lkeVar2 = (lke) it.next();
                    if (!lkeVar2.f() || lkeVar2.e() == 0 || lkeVar2.e() == i2) {
                        if (!ugf.b(ugf.a(ugf.d(context), lkeVar2.g()), lkeVar2.h(), lkeVar2.i())) {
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
                if (context == null || !ugf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = ugf.f;
                    ofd ofdVar2 = (ofd) hashMap.get(str3);
                    if (ofdVar2 == null) {
                        er9 er9Var2 = ugf.d;
                        er9Var2.getClass();
                        xgd xgdVar = new xgd(er9Var2, str3, dbdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, xgdVar);
                        ofdVar2 = xgdVar;
                    }
                    str = (String) ofdVar2.a();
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
                            kke j = lke.j();
                            j.b();
                            ((lke) j.b).k(str2);
                            j.b();
                            ((lke) j.b).l(parseLong);
                            j.b();
                            ((lke) j.b).m(parseLong2);
                            bsd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                z2e z2eVar = z2e.c;
                                z2eVar.getClass();
                                g = z2eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new jq2();
                            }
                            lkeVar = (lke) c;
                            if (lkeVar != null) {
                                z = ugf.b(ugf.a(ugf.d(context), lkeVar.g()), lkeVar.h(), lkeVar.i());
                            }
                        }
                    }
                }
                lkeVar = null;
                if (lkeVar != null) {
                }
            }
        }
        if (!z) {
            new y5b(dbdVar, b).a(Status.e);
            return;
        }
        sb4 sb4Var = kj2Var.g;
        sb4Var.getClass();
        sb4Var.d(2, new hle(s2eVar, sb4Var.i));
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

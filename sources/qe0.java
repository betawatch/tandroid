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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qe0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public qe0(dk2 dk2Var, byte[] bArr) {
        this.f = dk2Var;
        this.a = dk2Var.e;
        this.c = dk2Var.d;
        this.d = dk2Var.f;
        bne bneVar = new bne();
        bneVar.a = 0L;
        bneVar.b = 0L;
        bneVar.c = 0;
        if (gne.a == null) {
            synchronized (sfe.a) {
                if (gne.a == null) {
                    gne.a = new gne[0];
                }
            }
        }
        bneVar.d = gne.a;
        byte[] bArr2 = xrd.b;
        bneVar.e = bArr2;
        bneVar.f = bArr2;
        bneVar.h = "";
        bneVar.n = "";
        bneVar.r = "";
        bneVar.s = 180000L;
        bneVar.w = bArr2;
        bneVar.x = "";
        bneVar.y = xrd.a;
        bneVar.E = false;
        this.e = bneVar;
        this.b = false;
        bneVar.E = rfd.a(dk2Var.a);
        dk2Var.h.getClass();
        bneVar.a = System.currentTimeMillis();
        dk2Var.h.getClass();
        bneVar.b = SystemClock.elapsedRealtime();
        bneVar.s = TimeZone.getDefault().getOffset(bneVar.a) / 1000;
        bneVar.f = bArr;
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
        nle nleVar;
        dk2 dk2Var = (dk2) this.f;
        if (this.b) {
            qmb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        mlf mlfVar = new mlf(dk2Var.b, dk2Var.c, this.a, (String) this.c, (phe) this.d);
        bne bneVar = (bne) this.e;
        v3e v3eVar = new v3e(mlfVar, bneVar);
        Context context = dk2Var.i.a;
        byte b = 0;
        int i2 = bneVar != null ? bneVar.c : 0;
        boolean booleanValue = ((Boolean) whf.i.a()).booleanValue();
        gcd gcdVar = null;
        String str3 = mlfVar.h;
        int i3 = mlfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = whf.e;
                    rgd rgdVar = (rgd) concurrentHashMap.get(str3);
                    if (rgdVar == null) {
                        gs9 gs9Var = whf.c;
                        ole f = ole.f();
                        gs9Var.getClass();
                        lid lidVar = new lid(gs9Var, str3, f);
                        rgdVar = (rgd) concurrentHashMap.putIfAbsent(str3, lidVar);
                        if (rgdVar == null) {
                            rgdVar = lidVar;
                        }
                    }
                    e = ((ole) rgdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    nle nleVar2 = (nle) it.next();
                    if (!nleVar2.f() || nleVar2.e() == 0 || nleVar2.e() == i2) {
                        if (!whf.b(whf.a(whf.d(context), nleVar2.g()), nleVar2.h(), nleVar2.i())) {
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
                if (context == null || !whf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = whf.f;
                    rgd rgdVar2 = (rgd) hashMap.get(str3);
                    if (rgdVar2 == null) {
                        gs9 gs9Var2 = whf.d;
                        gs9Var2.getClass();
                        aid aidVar = new aid(gs9Var2, str3, gcdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, aidVar);
                        rgdVar2 = aidVar;
                    }
                    str = (String) rgdVar2.a();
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
                            mle j = nle.j();
                            j.b();
                            ((nle) j.b).k(str2);
                            j.b();
                            ((nle) j.b).l(parseLong);
                            j.b();
                            ((nle) j.b).m(parseLong2);
                            ftd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                c4e c4eVar = c4e.c;
                                c4eVar.getClass();
                                g = c4eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new cr2();
                            }
                            nleVar = (nle) c;
                            if (nleVar != null) {
                                z = whf.b(whf.a(whf.d(context), nleVar.g()), nleVar.h(), nleVar.i());
                            }
                        }
                    }
                }
                nleVar = null;
                if (nleVar != null) {
                }
            }
        }
        if (!z) {
            new d7b(gcdVar, b).a(Status.e);
            return;
        }
        oc4 oc4Var = dk2Var.g;
        oc4Var.getClass();
        oc4Var.d(2, new jme(v3eVar, oc4Var.i));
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

    public qe0(ArrayList arrayList) {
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

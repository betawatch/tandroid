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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gf0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public gf0(ik2 ik2Var, byte[] bArr) {
        this.f = ik2Var;
        this.a = ik2Var.e;
        this.c = ik2Var.d;
        this.d = ik2Var.f;
        tke tkeVar = new tke();
        tkeVar.a = 0L;
        tkeVar.b = 0L;
        tkeVar.c = 0;
        if (yke.a == null) {
            synchronized (kde.a) {
                if (yke.a == null) {
                    yke.a = new yke[0];
                }
            }
        }
        tkeVar.d = yke.a;
        byte[] bArr2 = xmd.b;
        tkeVar.e = bArr2;
        tkeVar.f = bArr2;
        tkeVar.h = "";
        tkeVar.n = "";
        tkeVar.r = "";
        tkeVar.s = 180000L;
        tkeVar.w = bArr2;
        tkeVar.x = "";
        tkeVar.y = xmd.a;
        tkeVar.E = false;
        this.e = tkeVar;
        this.b = false;
        tkeVar.E = idd.a(ik2Var.a);
        ik2Var.h.getClass();
        tkeVar.a = System.currentTimeMillis();
        ik2Var.h.getClass();
        tkeVar.b = SystemClock.elapsedRealtime();
        tkeVar.s = TimeZone.getDefault().getOffset(tkeVar.a) / 1000;
        tkeVar.f = bArr;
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
        fje fjeVar;
        ik2 ik2Var = (ik2) this.f;
        if (this.b) {
            okb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        ejf ejfVar = new ejf(ik2Var.b, ik2Var.c, this.a, (String) this.c, (hfe) this.d);
        tke tkeVar = (tke) this.e;
        m1e m1eVar = new m1e(ejfVar, tkeVar);
        Context context = ik2Var.i.a;
        byte b = 0;
        int i2 = tkeVar != null ? tkeVar.c : 0;
        boolean booleanValue = ((Boolean) off.i.a()).booleanValue();
        x9d x9dVar = null;
        String str3 = ejfVar.h;
        int i3 = ejfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = off.e;
                    ied iedVar = (ied) concurrentHashMap.get(str3);
                    if (iedVar == null) {
                        gq9 gq9Var = off.c;
                        gje f = gje.f();
                        gq9Var.getClass();
                        cgd cgdVar = new cgd(gq9Var, str3, f);
                        iedVar = (ied) concurrentHashMap.putIfAbsent(str3, cgdVar);
                        if (iedVar == null) {
                            iedVar = cgdVar;
                        }
                    }
                    e = ((gje) iedVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    fje fjeVar2 = (fje) it.next();
                    if (!fjeVar2.f() || fjeVar2.e() == 0 || fjeVar2.e() == i2) {
                        if (!off.b(off.a(off.d(context), fjeVar2.g()), fjeVar2.h(), fjeVar2.i())) {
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
                if (context == null || !off.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = off.f;
                    ied iedVar2 = (ied) hashMap.get(str3);
                    if (iedVar2 == null) {
                        gq9 gq9Var2 = off.d;
                        gq9Var2.getClass();
                        rfd rfdVar = new rfd(gq9Var2, str3, x9dVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, rfdVar);
                        iedVar2 = rfdVar;
                    }
                    str = (String) iedVar2.a();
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
                            eje j = fje.j();
                            j.b();
                            ((fje) j.b).k(str2);
                            j.b();
                            ((fje) j.b).l(parseLong);
                            j.b();
                            ((fje) j.b).m(parseLong2);
                            vqd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                t1e t1eVar = t1e.c;
                                t1eVar.getClass();
                                g = t1eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new fr2();
                            }
                            fjeVar = (fje) c;
                            if (fjeVar != null) {
                                z = off.b(off.a(off.d(context), fjeVar.g()), fjeVar.h(), fjeVar.i());
                            }
                        }
                    }
                }
                fjeVar = null;
                if (fjeVar != null) {
                }
            }
        }
        if (!z) {
            new y4b(x9dVar, b).a(Status.e);
            return;
        }
        tb4 tb4Var = ik2Var.g;
        tb4Var.getClass();
        tb4Var.d(2, new bke(m1eVar, tb4Var.i));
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

    public gf0(ArrayList arrayList) {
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

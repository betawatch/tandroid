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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
        cne cneVar = new cne();
        cneVar.a = 0L;
        cneVar.b = 0L;
        cneVar.c = 0;
        if (hne.a == null) {
            synchronized (tfe.a) {
                if (hne.a == null) {
                    hne.a = new hne[0];
                }
            }
        }
        cneVar.d = hne.a;
        byte[] bArr2 = yrd.b;
        cneVar.e = bArr2;
        cneVar.f = bArr2;
        cneVar.h = "";
        cneVar.n = "";
        cneVar.r = "";
        cneVar.s = 180000L;
        cneVar.w = bArr2;
        cneVar.x = "";
        cneVar.y = yrd.a;
        cneVar.E = false;
        this.e = cneVar;
        this.b = false;
        cneVar.E = sfd.a(dk2Var.a);
        dk2Var.h.getClass();
        cneVar.a = System.currentTimeMillis();
        dk2Var.h.getClass();
        cneVar.b = SystemClock.elapsedRealtime();
        cneVar.s = TimeZone.getDefault().getOffset(cneVar.a) / 1000;
        cneVar.f = bArr;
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
        ole oleVar;
        dk2 dk2Var = (dk2) this.f;
        if (this.b) {
            rmb.g("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        nlf nlfVar = new nlf(dk2Var.b, dk2Var.c, this.a, (String) this.c, (qhe) this.d);
        cne cneVar = (cne) this.e;
        w3e w3eVar = new w3e(nlfVar, cneVar);
        Context context = dk2Var.i.a;
        byte b = 0;
        int i2 = cneVar != null ? cneVar.c : 0;
        boolean booleanValue = ((Boolean) xhf.i.a()).booleanValue();
        hcd hcdVar = null;
        String str3 = nlfVar.h;
        int i3 = nlfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = xhf.e;
                    sgd sgdVar = (sgd) concurrentHashMap.get(str3);
                    if (sgdVar == null) {
                        is9 is9Var = xhf.c;
                        ple f = ple.f();
                        is9Var.getClass();
                        mid midVar = new mid(is9Var, str3, f);
                        sgdVar = (sgd) concurrentHashMap.putIfAbsent(str3, midVar);
                        if (sgdVar == null) {
                            sgdVar = midVar;
                        }
                    }
                    e = ((ple) sgdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ole oleVar2 = (ole) it.next();
                    if (!oleVar2.f() || oleVar2.e() == 0 || oleVar2.e() == i2) {
                        if (!xhf.b(xhf.a(xhf.d(context), oleVar2.g()), oleVar2.h(), oleVar2.i())) {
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
                if (context == null || !xhf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = xhf.f;
                    sgd sgdVar2 = (sgd) hashMap.get(str3);
                    if (sgdVar2 == null) {
                        is9 is9Var2 = xhf.d;
                        is9Var2.getClass();
                        bid bidVar = new bid(is9Var2, str3, hcdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, bidVar);
                        sgdVar2 = bidVar;
                    }
                    str = (String) sgdVar2.a();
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
                            nle j = ole.j();
                            j.b();
                            ((ole) j.b).k(str2);
                            j.b();
                            ((ole) j.b).l(parseLong);
                            j.b();
                            ((ole) j.b).m(parseLong2);
                            gtd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                d4e d4eVar = d4e.c;
                                d4eVar.getClass();
                                g = d4eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new cr2();
                            }
                            oleVar = (ole) c;
                            if (oleVar != null) {
                                z = xhf.b(xhf.a(xhf.d(context), oleVar.g()), oleVar.h(), oleVar.i());
                            }
                        }
                    }
                }
                oleVar = null;
                if (oleVar != null) {
                }
            }
        }
        if (!z) {
            new e7b(hcdVar, b).a(Status.e);
            return;
        }
        nc4 nc4Var = dk2Var.g;
        nc4Var.getClass();
        nc4Var.d(2, new kme(w3eVar, nc4Var.i));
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

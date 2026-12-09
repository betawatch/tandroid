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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class of0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public of0(zk2 zk2Var, byte[] bArr) {
        this.f = zk2Var;
        this.a = zk2Var.e;
        this.c = zk2Var.d;
        this.d = zk2Var.f;
        oqe oqeVar = new oqe();
        oqeVar.a = 0L;
        oqeVar.b = 0L;
        oqeVar.c = 0;
        if (tqe.a == null) {
            synchronized (fje.a) {
                if (tqe.a == null) {
                    tqe.a = new tqe[0];
                }
            }
        }
        oqeVar.d = tqe.a;
        byte[] bArr2 = kvd.b;
        oqeVar.e = bArr2;
        oqeVar.f = bArr2;
        oqeVar.h = "";
        oqeVar.n = "";
        oqeVar.r = "";
        oqeVar.s = 180000L;
        oqeVar.w = bArr2;
        oqeVar.x = "";
        oqeVar.y = kvd.a;
        oqeVar.E = false;
        this.e = oqeVar;
        this.b = false;
        oqeVar.E = ejd.a(zk2Var.a);
        zk2Var.h.getClass();
        oqeVar.a = System.currentTimeMillis();
        zk2Var.h.getClass();
        oqeVar.b = SystemClock.elapsedRealtime();
        oqeVar.s = TimeZone.getDefault().getOffset(oqeVar.a) / 1000;
        oqeVar.f = bArr;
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
        ape apeVar;
        zk2 zk2Var = (zk2) this.f;
        if (this.b) {
            bqb.d("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        apf apfVar = new apf(zk2Var.b, zk2Var.c, this.a, (String) this.c, (cle) this.d);
        oqe oqeVar = (oqe) this.e;
        i7e i7eVar = new i7e(apfVar, oqeVar);
        Context context = zk2Var.i.a;
        byte b = 0;
        int i2 = oqeVar != null ? oqeVar.c : 0;
        boolean booleanValue = ((Boolean) klf.i.a()).booleanValue();
        tfd tfdVar = null;
        String str3 = apfVar.h;
        int i3 = apfVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = klf.e;
                    ekd ekdVar = (ekd) concurrentHashMap.get(str3);
                    if (ekdVar == null) {
                        kv9 kv9Var = klf.c;
                        bpe f = bpe.f();
                        kv9Var.getClass();
                        yld yldVar = new yld(kv9Var, str3, f);
                        ekdVar = (ekd) concurrentHashMap.putIfAbsent(str3, yldVar);
                        if (ekdVar == null) {
                            ekdVar = yldVar;
                        }
                    }
                    e = ((bpe) ekdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ape apeVar2 = (ape) it.next();
                    if (!apeVar2.f() || apeVar2.e() == 0 || apeVar2.e() == i2) {
                        if (!klf.b(klf.a(klf.d(context), apeVar2.g()), apeVar2.h(), apeVar2.i())) {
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
                if (context == null || !klf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = klf.f;
                    ekd ekdVar2 = (ekd) hashMap.get(str3);
                    if (ekdVar2 == null) {
                        kv9 kv9Var2 = klf.d;
                        kv9Var2.getClass();
                        nld nldVar = new nld(kv9Var2, str3, tfdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, nldVar);
                        ekdVar2 = nldVar;
                    }
                    str = (String) ekdVar2.a();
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
                            zoe j = ape.j();
                            j.b();
                            ((ape) j.b).k(str2);
                            j.b();
                            ((ape) j.b).l(parseLong);
                            j.b();
                            ((ape) j.b).m(parseLong2);
                            swd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                p7e p7eVar = p7e.c;
                                p7eVar.getClass();
                                g = p7eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new zr2();
                            }
                            apeVar = (ape) c;
                            if (apeVar != null) {
                                z = klf.b(klf.a(klf.d(context), apeVar.g()), apeVar.h(), apeVar.i());
                            }
                        }
                    }
                }
                apeVar = null;
                if (apeVar != null) {
                }
            }
        }
        if (!z) {
            new pab(tfdVar, b).a(Status.e);
            return;
        }
        ae4 ae4Var = zk2Var.g;
        ae4Var.getClass();
        ae4Var.d(2, new wpe(i7eVar, ae4Var.i));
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

    public of0(ArrayList arrayList) {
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

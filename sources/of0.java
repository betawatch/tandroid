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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        gqe gqeVar = new gqe();
        gqeVar.a = 0L;
        gqeVar.b = 0L;
        gqeVar.c = 0;
        if (lqe.a == null) {
            synchronized (yie.a) {
                if (lqe.a == null) {
                    lqe.a = new lqe[0];
                }
            }
        }
        gqeVar.d = lqe.a;
        byte[] bArr2 = evd.b;
        gqeVar.e = bArr2;
        gqeVar.f = bArr2;
        gqeVar.h = "";
        gqeVar.n = "";
        gqeVar.r = "";
        gqeVar.s = 180000L;
        gqeVar.w = bArr2;
        gqeVar.x = "";
        gqeVar.y = evd.a;
        gqeVar.E = false;
        this.e = gqeVar;
        this.b = false;
        gqeVar.E = wid.a(zk2Var.a);
        zk2Var.h.getClass();
        gqeVar.a = System.currentTimeMillis();
        zk2Var.h.getClass();
        gqeVar.b = SystemClock.elapsedRealtime();
        gqeVar.s = TimeZone.getDefault().getOffset(gqeVar.a) / 1000;
        gqeVar.f = bArr;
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
        soe soeVar;
        zk2 zk2Var = (zk2) this.f;
        if (this.b) {
            xpb.d("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        sof sofVar = new sof(zk2Var.b, zk2Var.c, this.a, (String) this.c, (uke) this.d);
        gqe gqeVar = (gqe) this.e;
        b7e b7eVar = new b7e(sofVar, gqeVar);
        Context context = zk2Var.i.a;
        byte b = 0;
        int i2 = gqeVar != null ? gqeVar.c : 0;
        boolean booleanValue = ((Boolean) clf.i.a()).booleanValue();
        mfd mfdVar = null;
        String str3 = sofVar.h;
        int i3 = sofVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = clf.e;
                    wjd wjdVar = (wjd) concurrentHashMap.get(str3);
                    if (wjdVar == null) {
                        op9 op9Var = clf.c;
                        toe f = toe.f();
                        op9Var.getClass();
                        rld rldVar = new rld(op9Var, str3, f);
                        wjdVar = (wjd) concurrentHashMap.putIfAbsent(str3, rldVar);
                        if (wjdVar == null) {
                            wjdVar = rldVar;
                        }
                    }
                    e = ((toe) wjdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    soe soeVar2 = (soe) it.next();
                    if (!soeVar2.f() || soeVar2.e() == 0 || soeVar2.e() == i2) {
                        if (!clf.b(clf.a(clf.d(context), soeVar2.g()), soeVar2.h(), soeVar2.i())) {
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
                if (context == null || !clf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = clf.f;
                    wjd wjdVar2 = (wjd) hashMap.get(str3);
                    if (wjdVar2 == null) {
                        op9 op9Var2 = clf.d;
                        op9Var2.getClass();
                        gld gldVar = new gld(op9Var2, str3, mfdVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, gldVar);
                        wjdVar2 = gldVar;
                    }
                    str = (String) wjdVar2.a();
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
                            roe j = soe.j();
                            j.b();
                            ((soe) j.b).k(str2);
                            j.b();
                            ((soe) j.b).l(parseLong);
                            j.b();
                            ((soe) j.b).m(parseLong2);
                            lwd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                i7e i7eVar = i7e.c;
                                i7eVar.getClass();
                                g = i7eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new yr2();
                            }
                            soeVar = (soe) c;
                            if (soeVar != null) {
                                z = clf.b(clf.a(clf.d(context), soeVar.g()), soeVar.h(), soeVar.i());
                            }
                        }
                    }
                }
                soeVar = null;
                if (soeVar != null) {
                }
            }
        }
        if (!z) {
            new kab(mfdVar, b).a(Status.e);
            return;
        }
        zd4 zd4Var = zk2Var.g;
        zd4Var.getClass();
        zd4Var.d(2, new ope(b7eVar, zd4Var.i));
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

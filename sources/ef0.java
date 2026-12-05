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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ef0 {
    public int a;
    public boolean b;
    public final Serializable c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public ef0(qk2 qk2Var, byte[] bArr) {
        this.f = qk2Var;
        this.a = qk2Var.e;
        this.c = qk2Var.d;
        this.d = qk2Var.f;
        qpe qpeVar = new qpe();
        qpeVar.a = 0L;
        qpeVar.b = 0L;
        qpeVar.c = 0;
        if (vpe.a == null) {
            synchronized (hie.a) {
                if (vpe.a == null) {
                    vpe.a = new vpe[0];
                }
            }
        }
        qpeVar.d = vpe.a;
        byte[] bArr2 = nud.b;
        qpeVar.e = bArr2;
        qpeVar.f = bArr2;
        qpeVar.h = "";
        qpeVar.n = "";
        qpeVar.r = "";
        qpeVar.s = 180000L;
        qpeVar.w = bArr2;
        qpeVar.x = "";
        qpeVar.y = nud.a;
        qpeVar.E = false;
        this.e = qpeVar;
        this.b = false;
        qpeVar.E = fid.a(qk2Var.a);
        qk2Var.h.getClass();
        qpeVar.a = System.currentTimeMillis();
        qk2Var.h.getClass();
        qpeVar.b = SystemClock.elapsedRealtime();
        qpeVar.s = TimeZone.getDefault().getOffset(qpeVar.a) / 1000;
        qpeVar.f = bArr;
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
        boe boeVar;
        qk2 qk2Var = (qk2) this.f;
        if (this.b) {
            xob.c("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        bof bofVar = new bof(qk2Var.b, qk2Var.c, this.a, (String) this.c, (dke) this.d);
        qpe qpeVar = (qpe) this.e;
        k6e k6eVar = new k6e(bofVar, qpeVar);
        Context context = qk2Var.i.a;
        byte b = 0;
        int i2 = qpeVar != null ? qpeVar.c : 0;
        boolean booleanValue = ((Boolean) lkf.i.a()).booleanValue();
        ued uedVar = null;
        String str3 = bofVar.h;
        int i3 = bofVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = lkf.e;
                    fjd fjdVar = (fjd) concurrentHashMap.get(str3);
                    if (fjdVar == null) {
                        du9 du9Var = lkf.c;
                        coe f = coe.f();
                        du9Var.getClass();
                        ald aldVar = new ald(du9Var, str3, f);
                        fjdVar = (fjd) concurrentHashMap.putIfAbsent(str3, aldVar);
                        if (fjdVar == null) {
                            fjdVar = aldVar;
                        }
                    }
                    e = ((coe) fjdVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    boe boeVar2 = (boe) it.next();
                    if (!boeVar2.f() || boeVar2.e() == 0 || boeVar2.e() == i2) {
                        if (!lkf.b(lkf.a(lkf.d(context), boeVar2.g()), boeVar2.h(), boeVar2.i())) {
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
                if (context == null || !lkf.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = lkf.f;
                    fjd fjdVar2 = (fjd) hashMap.get(str3);
                    if (fjdVar2 == null) {
                        du9 du9Var2 = lkf.d;
                        du9Var2.getClass();
                        pkd pkdVar = new pkd(du9Var2, str3, uedVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, pkdVar);
                        fjdVar2 = pkdVar;
                    }
                    str = (String) fjdVar2.a();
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
                            aoe j = boe.j();
                            j.b();
                            ((boe) j.b).k(str2);
                            j.b();
                            ((boe) j.b).l(parseLong);
                            j.b();
                            ((boe) j.b).m(parseLong2);
                            uvd c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                r6e r6eVar = r6e.c;
                                r6eVar.getClass();
                                g = r6eVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new qr2();
                            }
                            boeVar = (boe) c;
                            if (boeVar != null) {
                                z = lkf.b(lkf.a(lkf.d(context), boeVar.g()), boeVar.h(), boeVar.i());
                            }
                        }
                    }
                }
                boeVar = null;
                if (boeVar != null) {
                }
            }
        }
        if (!z) {
            new k9b(uedVar, b).a(Status.e);
            return;
        }
        sd4 sd4Var = qk2Var.g;
        sd4Var.getClass();
        sd4Var.d(2, new xoe(k6eVar, sd4Var.i));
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

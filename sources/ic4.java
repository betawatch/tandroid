// default package

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ic4 {
    public static final Random g = new Random();
    public final String a;
    public final ac4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ic4(dt3 dt3Var, String str, ac4 ac4Var) {
        this.a = str;
        this.b = ac4Var;
    }

    public final void a(hc4 hc4Var, long j) {
        hc4Var.a(j);
        hc4Var.f = -1L;
        dc4 dc4Var = hc4Var.a;
        this.c.remove(dc4Var.a());
        fc4 fc4Var = null;
        if (!hc4Var.h && hc4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(hc4Var.i);
            arrayList.add(new float[]{hc4Var.l, hc4Var.m});
            float f = hc4Var.j;
            Collections.sort(arrayList, new i13((byte) 16));
            int size = arrayList.size();
            float f2 = 0.0f;
            int i = 0;
            float f3 = 0.0f;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                float[] fArr = (float[]) obj;
                float max = Math.max(fArr[0], f3);
                float min = Math.min(fArr[1], f);
                if (min > max) {
                    f2 = (min - max) + f2;
                }
                f3 = Math.max(f3, min);
            }
            fc4 fc4Var2 = new fc4(dc4Var.c, dc4Var.e, hc4Var.b, (int) Math.min(hc4Var.d, 300000L), (int) Math.min(hc4Var.e, 300000L), Math.round((hc4Var.j / hc4Var.k) * 1000.0f), Math.round((f2 / hc4Var.j) * 1000.0f), dc4Var.j, hc4Var.q.a);
            fc4Var2.a = dc4Var.a;
            fc4Var2.b = dc4Var.b;
            fc4Var = fc4Var2;
        }
        if (fc4Var != null) {
            ac4 ac4Var = this.b;
            fc4Var.l = bc4.g(ac4Var.b);
            ArrayList arrayList2 = ac4Var.d;
            if (arrayList2.isEmpty()) {
                gl.e3(ac4Var.e, 1000L);
            }
            arrayList2.add(fc4Var);
        }
    }

    public final void b(boolean z) {
        if (this.e != z) {
            this.e = z;
            if (z) {
                this.f = SystemClock.uptimeMillis();
                d(this.d);
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            ArrayList arrayList = new ArrayList(this.c.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((hc4) obj, uptimeMillis);
            }
        }
    }

    public final void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hc4 hc4Var = (hc4) obj;
            boolean z = !hc4Var.h && hc4Var.f >= 0 && uptimeMillis - hc4Var.c >= 300000;
            if (z || (hc4Var.f < 0 && uptimeMillis - hc4Var.g >= 300)) {
                a(hc4Var, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    dc4 dc4Var = (dc4) obj2;
                    if (dc4Var.a().equals(hc4Var.a.a())) {
                        hc4Var.h = uptimeMillis - this.f > 15000;
                        hc4Var.f = uptimeMillis;
                        hashMap.put(dc4Var.a(), hc4Var.h ? hc4Var : new hc4(this, dc4Var, uptimeMillis));
                    }
                }
            }
        }
    }

    public final void d(ArrayList arrayList) {
        this.d = arrayList;
        if (this.e) {
            long uptimeMillis = SystemClock.uptimeMillis();
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                hashSet.add(((dc4) obj).a());
            }
            HashMap hashMap = this.c;
            for (hc4 hc4Var : hashMap.values()) {
                if (hc4Var.f >= 0 && !hashSet.contains(hc4Var.a.a())) {
                    hc4Var.a(uptimeMillis);
                    hc4Var.f = -1L;
                    hc4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                dc4 dc4Var = (dc4) obj2;
                hc4 hc4Var2 = (hc4) hashMap.get(dc4Var.a());
                if (hc4Var2 != null && !Objects.equals(hc4Var2.a.j, dc4Var.j)) {
                    a(hc4Var2, uptimeMillis);
                    hc4Var2 = null;
                }
                if (hc4Var2 == null) {
                    hashMap.put(dc4Var.a(), new hc4(this, dc4Var, uptimeMillis));
                } else {
                    if (hc4Var2.f < 0) {
                        hc4Var2.f = uptimeMillis;
                    }
                    hc4Var2.b(dc4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((hc4) it.next()).a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dc4 dc4Var = (dc4) obj;
                if (hashMap.get(dc4Var.a()) != null && ((hc4) hashMap.get(dc4Var.a())).h) {
                    hashMap.put(dc4Var.a(), new hc4(this, dc4Var, uptimeMillis));
                }
            }
        }
    }
}

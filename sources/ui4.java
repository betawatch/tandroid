// default package

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ui4 {
    public static final Random g = new Random();
    public final String a;
    public final li4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public ui4(av3 av3Var, String str, li4 li4Var) {
        this.a = str;
        this.b = li4Var;
    }

    public final void a(ti4 ti4Var, long j) {
        ti4Var.a(j);
        ti4Var.f = -1L;
        oi4 oi4Var = ti4Var.a;
        this.c.remove(oi4Var.a());
        qi4 qi4Var = null;
        if (!ti4Var.h && ti4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(ti4Var.i);
            arrayList.add(new float[]{ti4Var.l, ti4Var.m});
            float f = ti4Var.j;
            Collections.sort(arrayList, new u43((byte) 16));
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
            qi4 qi4Var2 = new qi4(oi4Var.c, oi4Var.e, ti4Var.b, (int) Math.min(ti4Var.d, 300000L), (int) Math.min(ti4Var.e, 300000L), Math.round((ti4Var.j / ti4Var.k) * 1000.0f), Math.round((f2 / ti4Var.j) * 1000.0f), oi4Var.j, ti4Var.q.a);
            qi4Var2.a = oi4Var.a;
            qi4Var2.b = oi4Var.b;
            qi4Var = qi4Var2;
        }
        if (qi4Var != null) {
            li4 li4Var = this.b;
            qi4Var.l = mi4.g(li4Var.b);
            ArrayList arrayList2 = li4Var.d;
            if (arrayList2.isEmpty()) {
                an.i3(li4Var.e, 1000L);
            }
            arrayList2.add(qi4Var);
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
                a((ti4) obj, uptimeMillis);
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
            ti4 ti4Var = (ti4) obj;
            boolean z = !ti4Var.h && ti4Var.f >= 0 && uptimeMillis - ti4Var.c >= 300000;
            if (z || (ti4Var.f < 0 && uptimeMillis - ti4Var.g >= 300)) {
                a(ti4Var, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    oi4 oi4Var = (oi4) obj2;
                    if (oi4Var.a().equals(ti4Var.a.a())) {
                        ti4Var.h = uptimeMillis - this.f > 15000;
                        ti4Var.f = uptimeMillis;
                        hashMap.put(oi4Var.a(), ti4Var.h ? ti4Var : new ti4(this, oi4Var, uptimeMillis));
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
                hashSet.add(((oi4) obj).a());
            }
            HashMap hashMap = this.c;
            for (ti4 ti4Var : hashMap.values()) {
                if (ti4Var.f >= 0 && !hashSet.contains(ti4Var.a.a())) {
                    ti4Var.a(uptimeMillis);
                    ti4Var.f = -1L;
                    ti4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                oi4 oi4Var = (oi4) obj2;
                ti4 ti4Var2 = (ti4) hashMap.get(oi4Var.a());
                if (ti4Var2 != null && !Objects.equals(ti4Var2.a.j, oi4Var.j)) {
                    a(ti4Var2, uptimeMillis);
                    ti4Var2 = null;
                }
                if (ti4Var2 == null) {
                    hashMap.put(oi4Var.a(), new ti4(this, oi4Var, uptimeMillis));
                } else {
                    if (ti4Var2.f < 0) {
                        ti4Var2.f = uptimeMillis;
                    }
                    ti4Var2.b(oi4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((ti4) it.next()).a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oi4 oi4Var = (oi4) obj;
                if (hashMap.get(oi4Var.a()) != null && ((ti4) hashMap.get(oi4Var.a())).h) {
                    hashMap.put(oi4Var.a(), new ti4(this, oi4Var, uptimeMillis));
                }
            }
        }
    }
}

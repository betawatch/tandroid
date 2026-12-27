// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class odb {
    public final Runnable a;
    public ndb b;
    public ndb c;
    public ndb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final ndb h;
    public final ndb i;
    public final float j;
    public final byte k;
    public int l;
    public final go m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public odb(Runnable runnable, ArrayList arrayList, ndb ndbVar, ndb ndbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = ndbVar;
        this.i = ndbVar2;
        this.j = f;
        this.k = i;
        go goVar = new go(runnable, 300L, d93.h);
        this.m = goVar;
        goVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = ndbVar;
        this.c = d(false);
        this.d = d(false);
    }

    public final void a() {
        this.h.a();
        this.i.a();
    }

    public final boolean b(float f) {
        return this.c == this.i && this.f + f >= ((float) this.e) + 0.5f;
    }

    public final boolean c() {
        return this.c == this.i && this.f >= ((float) this.e) + 0.5f;
    }

    public final ndb d(boolean z) {
        ArrayList arrayList;
        if (z) {
            ndb ndbVar = this.i;
            if (ndbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return ndbVar;
                }
                this.l = i - 1;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (i2 != this.n && ((ndb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ndb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = an.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (ndb) arrayList.get(intValue);
    }

    public final void e() {
        this.b = this.c;
        this.c = this.i;
        this.d = null;
        int i = this.e + 1;
        this.e = i;
        this.f = i + 0.5f;
    }

    public final float f(boolean z, float f) {
        long j;
        ndb ndbVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        go goVar = this.m;
        goVar.g = j;
        float V1 = (f * an.V1(b == 3 ? 0.75f : 2.0f, 7.5f, goVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        ndb ndbVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (ndbVar = this.c) != ndbVar2) {
                this.b = ndbVar;
                ndb ndbVar3 = this.d;
                this.c = ndbVar3;
                this.d = ndbVar3 == ndbVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == ndbVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}

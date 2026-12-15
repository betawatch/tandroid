// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a4b {
    public final Runnable a;
    public z3b b;
    public z3b c;
    public z3b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final z3b h;
    public final z3b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public a4b(Runnable runnable, ArrayList arrayList, z3b z3bVar, z3b z3bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = z3bVar;
        this.i = z3bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, f73.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = z3bVar;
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

    public final z3b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            z3b z3bVar = this.i;
            if (z3bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return z3bVar;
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
            if (i2 != this.n && ((z3b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((z3b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = bm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (z3b) arrayList.get(intValue);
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
        z3b z3bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        gn gnVar = this.m;
        gnVar.g = j;
        float U1 = (f * bm.U1(b == 3 ? 0.75f : 2.0f, 7.5f, gnVar.d(i >= b)) * this.j) + this.f;
        this.f = U1;
        z3b z3bVar2 = this.i;
        if (U1 >= 0.0f) {
            double d = U1;
            if (Math.floor(d) + 1.0d > this.e && (z3bVar = this.c) != z3bVar2) {
                this.b = z3bVar;
                z3b z3bVar3 = this.d;
                this.c = z3bVar3;
                this.d = z3bVar3 == z3bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == z3bVar2 ? Math.min(U1, this.e + 0.5f) : U1;
    }
}

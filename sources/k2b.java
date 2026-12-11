// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k2b {
    public final Runnable a;
    public j2b b;
    public j2b c;
    public j2b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final j2b h;
    public final j2b i;
    public final float j;
    public final byte k;
    public int l;
    public final fn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public k2b(Runnable runnable, ArrayList arrayList, j2b j2bVar, j2b j2bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = j2bVar;
        this.i = j2bVar2;
        this.j = f;
        this.k = i;
        fn fnVar = new fn(runnable, 300L, r63.h);
        this.m = fnVar;
        fnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = j2bVar;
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

    public final j2b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            j2b j2bVar = this.i;
            if (j2bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return j2bVar;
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
            if (i2 != this.n && ((j2b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((j2b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = am.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (j2b) arrayList.get(intValue);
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
        j2b j2bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        fn fnVar = this.m;
        fnVar.g = j;
        float U1 = (f * am.U1(b == 3 ? 0.75f : 2.0f, 7.5f, fnVar.d(i >= b)) * this.j) + this.f;
        this.f = U1;
        j2b j2bVar2 = this.i;
        if (U1 >= 0.0f) {
            double d = U1;
            if (Math.floor(d) + 1.0d > this.e && (j2bVar = this.c) != j2bVar2) {
                this.b = j2bVar;
                j2b j2bVar3 = this.d;
                this.c = j2bVar3;
                this.d = j2bVar3 == j2bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == j2bVar2 ? Math.min(U1, this.e + 0.5f) : U1;
    }
}

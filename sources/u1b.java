// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u1b {
    public final Runnable a;
    public t1b b;
    public t1b c;
    public t1b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final t1b h;
    public final t1b i;
    public final float j;
    public final byte k;
    public int l;
    public final zm m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public u1b(Runnable runnable, ArrayList arrayList, t1b t1bVar, t1b t1bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = t1bVar;
        this.i = t1bVar2;
        this.j = f;
        this.k = i;
        zm zmVar = new zm(runnable, 300L, n63.h);
        this.m = zmVar;
        zmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = t1bVar;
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

    public final t1b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            t1b t1bVar = this.i;
            if (t1bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return t1bVar;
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
            if (i2 != this.n && ((t1b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((t1b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = ul.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (t1b) arrayList.get(intValue);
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
        t1b t1bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        zm zmVar = this.m;
        zmVar.g = j;
        float T1 = (f * ul.T1(b == 3 ? 0.75f : 2.0f, 7.5f, zmVar.d(i >= b)) * this.j) + this.f;
        this.f = T1;
        t1b t1bVar2 = this.i;
        if (T1 >= 0.0f) {
            double d = T1;
            if (Math.floor(d) + 1.0d > this.e && (t1bVar = this.c) != t1bVar2) {
                this.b = t1bVar;
                t1b t1bVar3 = this.d;
                this.c = t1bVar3;
                this.d = t1bVar3 == t1bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == t1bVar2 ? Math.min(T1, this.e + 0.5f) : T1;
    }
}

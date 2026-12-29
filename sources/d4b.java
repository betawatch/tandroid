// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d4b {
    public final Runnable a;
    public c4b b;
    public c4b c;
    public c4b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final c4b h;
    public final c4b i;
    public final float j;
    public final byte k;
    public int l;
    public final sn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public d4b(Runnable runnable, ArrayList arrayList, c4b c4bVar, c4b c4bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = c4bVar;
        this.i = c4bVar2;
        this.j = f;
        this.k = i;
        sn snVar = new sn(runnable, 300L, i63.h);
        this.m = snVar;
        snVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = c4bVar;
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

    public final c4b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            c4b c4bVar = this.i;
            if (c4bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return c4bVar;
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
            if (i2 != this.n && ((c4b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((c4b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = nm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (c4b) arrayList.get(intValue);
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
        c4b c4bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        sn snVar = this.m;
        snVar.g = j;
        float V1 = (f * nm.V1(b == 3 ? 0.75f : 2.0f, 7.5f, snVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        c4b c4bVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (c4bVar = this.c) != c4bVar2) {
                this.b = c4bVar;
                c4b c4bVar3 = this.d;
                this.c = c4bVar3;
                this.d = c4bVar3 == c4bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == c4bVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}

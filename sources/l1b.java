// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l1b {
    public final Runnable a;
    public k1b b;
    public k1b c;
    public k1b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final k1b h;
    public final k1b i;
    public final float j;
    public final byte k;
    public int l;
    public final um m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public l1b(Runnable runnable, ArrayList arrayList, k1b k1bVar, k1b k1bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = k1bVar;
        this.i = k1bVar2;
        this.j = f;
        this.k = i;
        um umVar = new um(runnable, 300L, j63.h);
        this.m = umVar;
        umVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = k1bVar;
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

    public final k1b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            k1b k1bVar = this.i;
            if (k1bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return k1bVar;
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
            if (i2 != this.n && ((k1b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((k1b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = pl.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (k1b) arrayList.get(intValue);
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
        k1b k1bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        um umVar = this.m;
        umVar.g = j;
        float T1 = (f * pl.T1(b == 3 ? 0.75f : 2.0f, 7.5f, umVar.d(i >= b)) * this.j) + this.f;
        this.f = T1;
        k1b k1bVar2 = this.i;
        if (T1 >= 0.0f) {
            double d = T1;
            if (Math.floor(d) + 1.0d > this.e && (k1bVar = this.c) != k1bVar2) {
                this.b = k1bVar;
                k1b k1bVar3 = this.d;
                this.c = k1bVar3;
                this.d = k1bVar3 == k1bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == k1bVar2 ? Math.min(T1, this.e + 0.5f) : T1;
    }
}

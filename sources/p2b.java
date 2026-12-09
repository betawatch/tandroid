// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p2b {
    public final Runnable a;
    public o2b b;
    public o2b c;
    public o2b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final o2b h;
    public final o2b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public p2b(Runnable runnable, ArrayList arrayList, o2b o2bVar, o2b o2bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = o2bVar;
        this.i = o2bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, t63.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = o2bVar;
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

    public final o2b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            o2b o2bVar = this.i;
            if (o2bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return o2bVar;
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
            if (i2 != this.n && ((o2b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((o2b) arrayList.get(i3)).b()) {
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
        return (o2b) arrayList.get(intValue);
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
        o2b o2bVar;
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
        o2b o2bVar2 = this.i;
        if (U1 >= 0.0f) {
            double d = U1;
            if (Math.floor(d) + 1.0d > this.e && (o2bVar = this.c) != o2bVar2) {
                this.b = o2bVar;
                o2b o2bVar3 = this.d;
                this.c = o2bVar3;
                this.d = o2bVar3 == o2bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == o2bVar2 ? Math.min(U1, this.e + 0.5f) : U1;
    }
}

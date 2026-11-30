// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class swa {
    public final Runnable a;
    public rwa b;
    public rwa c;
    public rwa d;
    public int e;
    public float f;
    public final ArrayList g;
    public final rwa h;
    public final rwa i;
    public final float j;
    public final byte k;
    public int l;
    public final lm m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public swa(Runnable runnable, ArrayList arrayList, rwa rwaVar, rwa rwaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = rwaVar;
        this.i = rwaVar2;
        this.j = f;
        this.k = i;
        lm lmVar = new lm(runnable, 300L, t43.h);
        this.m = lmVar;
        lmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = rwaVar;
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

    public final rwa d(boolean z) {
        ArrayList arrayList;
        if (z) {
            rwa rwaVar = this.i;
            if (rwaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return rwaVar;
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
            if (i2 != this.n && ((rwa) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((rwa) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = gl.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (rwa) arrayList.get(intValue);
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
        rwa rwaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        lm lmVar = this.m;
        lmVar.g = j;
        float S1 = (f * gl.S1(b == 3 ? 0.75f : 2.0f, 7.5f, lmVar.d(i >= b)) * this.j) + this.f;
        this.f = S1;
        rwa rwaVar2 = this.i;
        if (S1 >= 0.0f) {
            double d = S1;
            if (Math.floor(d) + 1.0d > this.e && (rwaVar = this.c) != rwaVar2) {
                this.b = rwaVar;
                rwa rwaVar3 = this.d;
                this.c = rwaVar3;
                this.d = rwaVar3 == rwaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == rwaVar2 ? Math.min(S1, this.e + 0.5f) : S1;
    }
}

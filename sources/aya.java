// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aya {
    public final Runnable a;
    public zxa b;
    public zxa c;
    public zxa d;
    public int e;
    public float f;
    public final ArrayList g;
    public final zxa h;
    public final zxa i;
    public final float j;
    public final byte k;
    public int l;
    public final mm m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public aya(Runnable runnable, ArrayList arrayList, zxa zxaVar, zxa zxaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = zxaVar;
        this.i = zxaVar2;
        this.j = f;
        this.k = i;
        mm mmVar = new mm(runnable, 300L, v43.h);
        this.m = mmVar;
        mmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = zxaVar;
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

    public final zxa d(boolean z) {
        ArrayList arrayList;
        if (z) {
            zxa zxaVar = this.i;
            if (zxaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return zxaVar;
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
            if (i2 != this.n && ((zxa) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((zxa) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = hl.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (zxa) arrayList.get(intValue);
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
        zxa zxaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        mm mmVar = this.m;
        mmVar.g = j;
        float S1 = (f * hl.S1(b == 3 ? 0.75f : 2.0f, 7.5f, mmVar.d(i >= b)) * this.j) + this.f;
        this.f = S1;
        zxa zxaVar2 = this.i;
        if (S1 >= 0.0f) {
            double d = S1;
            if (Math.floor(d) + 1.0d > this.e && (zxaVar = this.c) != zxaVar2) {
                this.b = zxaVar;
                zxa zxaVar3 = this.d;
                this.c = zxaVar3;
                this.d = zxaVar3 == zxaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == zxaVar2 ? Math.min(S1, this.e + 0.5f) : S1;
    }
}

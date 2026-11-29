// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class axa {
    public final Runnable a;
    public zwa b;
    public zwa c;
    public zwa d;
    public int e;
    public float f;
    public final ArrayList g;
    public final zwa h;
    public final zwa i;
    public final float j;
    public final byte k;
    public int l;
    public final mn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public axa(Runnable runnable, ArrayList arrayList, zwa zwaVar, zwa zwaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = zwaVar;
        this.i = zwaVar2;
        this.j = f;
        this.k = i;
        mn mnVar = new mn(runnable, 300L, r53.h);
        this.m = mnVar;
        mnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = zwaVar;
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

    public final zwa d(boolean z) {
        ArrayList arrayList;
        if (z) {
            zwa zwaVar = this.i;
            if (zwaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return zwaVar;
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
            if (i2 != this.n && ((zwa) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((zwa) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = hm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (zwa) arrayList.get(intValue);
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
        zwa zwaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        mn mnVar = this.m;
        mnVar.g = j;
        float R1 = (f * hm.R1(b == 3 ? 0.75f : 2.0f, 7.5f, mnVar.d(i >= b)) * this.j) + this.f;
        this.f = R1;
        zwa zwaVar2 = this.i;
        if (R1 >= 0.0f) {
            double d = R1;
            if (Math.floor(d) + 1.0d > this.e && (zwaVar = this.c) != zwaVar2) {
                this.b = zwaVar;
                zwa zwaVar3 = this.d;
                this.c = zwaVar3;
                this.d = zwaVar3 == zwaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == zwaVar2 ? Math.min(R1, this.e + 0.5f) : R1;
    }
}

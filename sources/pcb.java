// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pcb {
    public final Runnable a;
    public ocb b;
    public ocb c;
    public ocb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final ocb h;
    public final ocb i;
    public final float j;
    public final byte k;
    public int l;
    public final go m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public pcb(Runnable runnable, ArrayList arrayList, ocb ocbVar, ocb ocbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = ocbVar;
        this.i = ocbVar2;
        this.j = f;
        this.k = i;
        go goVar = new go(runnable, 300L, c93.h);
        this.m = goVar;
        goVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = ocbVar;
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

    public final ocb d(boolean z) {
        ArrayList arrayList;
        if (z) {
            ocb ocbVar = this.i;
            if (ocbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return ocbVar;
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
            if (i2 != this.n && ((ocb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ocb) arrayList.get(i3)).b()) {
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
        return (ocb) arrayList.get(intValue);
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
        ocb ocbVar;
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
        ocb ocbVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (ocbVar = this.c) != ocbVar2) {
                this.b = ocbVar;
                ocb ocbVar3 = this.d;
                this.c = ocbVar3;
                this.d = ocbVar3 == ocbVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == ocbVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}

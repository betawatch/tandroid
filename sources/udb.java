// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class udb {
    public final Runnable a;
    public tdb b;
    public tdb c;
    public tdb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final tdb h;
    public final tdb i;
    public final float j;
    public final byte k;
    public int l;
    public final io m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public udb(Runnable runnable, ArrayList arrayList, tdb tdbVar, tdb tdbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = tdbVar;
        this.i = tdbVar2;
        this.j = f;
        this.k = i;
        io ioVar = new io(runnable, 300L, m93.h);
        this.m = ioVar;
        ioVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = tdbVar;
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

    public final tdb d(boolean z) {
        ArrayList arrayList;
        if (z) {
            tdb tdbVar = this.i;
            if (tdbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return tdbVar;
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
            if (i2 != this.n && ((tdb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((tdb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = cn.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (tdb) arrayList.get(intValue);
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
        tdb tdbVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        io ioVar = this.m;
        ioVar.g = j;
        float V1 = (f * cn.V1(b == 3 ? 0.75f : 2.0f, 7.5f, ioVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        tdb tdbVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (tdbVar = this.c) != tdbVar2) {
                this.b = tdbVar;
                tdb tdbVar3 = this.d;
                this.c = tdbVar3;
                this.d = tdbVar3 == tdbVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == tdbVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}

// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ksa {
    public final Runnable a;
    public jsa b;
    public jsa c;
    public jsa d;
    public int e;
    public float f;
    public final ArrayList g;
    public final jsa h;
    public final jsa i;
    public final float j;
    public final byte k;
    public int l;
    public final un m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public ksa(Runnable runnable, ArrayList arrayList, jsa jsaVar, jsa jsaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = jsaVar;
        this.i = jsaVar2;
        this.j = f;
        this.k = i;
        un unVar = new un(runnable, 300L, q33.h);
        this.m = unVar;
        unVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = jsaVar;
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

    public final jsa d(boolean z) {
        ArrayList arrayList;
        if (z) {
            jsa jsaVar = this.i;
            if (jsaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return jsaVar;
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
            if (i2 != this.n && ((jsa) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((jsa) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = pm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (jsa) arrayList.get(intValue);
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
        jsa jsaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        un unVar = this.m;
        unVar.g = j;
        float V1 = (f * pm.V1(b == 3 ? 0.75f : 2.0f, 7.5f, unVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        jsa jsaVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (jsaVar = this.c) != jsaVar2) {
                this.b = jsaVar;
                jsa jsaVar3 = this.d;
                this.c = jsaVar3;
                this.d = jsaVar3 == jsaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == jsaVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}

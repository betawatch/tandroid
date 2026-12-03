// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b0b {
    public final l0b a;
    public g0b b;
    public g0b c;
    public g0b d;
    public xza h;
    public xza i;
    public xza j;
    public xza k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public axa r;
    public axa s;
    public float t;
    public boolean u;
    public boolean v;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public float n = 0.0f;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;

    public b0b(l0b l0bVar) {
        this.a = l0bVar;
        l0bVar.c.addOnAttachStateChangeListener(new ed(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        xza xzaVar = this.h;
        if (xzaVar != null) {
            xzaVar.a();
        }
        xza xzaVar2 = this.i;
        if (xzaVar2 != null) {
            xzaVar2.a();
        }
        xza xzaVar3 = this.j;
        if (xzaVar3 != null) {
            xzaVar3.a();
        }
        xza xzaVar4 = this.k;
        if (xzaVar4 != null) {
            xzaVar4.a();
        }
        c();
    }

    public final void b() {
        if (!this.o || this.v) {
            return;
        }
        this.v = true;
        ol.d3(new vza(this, (byte) 1));
    }

    public final void c() {
        if (this.o) {
            return;
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zza) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}

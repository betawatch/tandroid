// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class a6b {
    public final k6b a;
    public f6b b;
    public f6b c;
    public f6b d;
    public w5b h;
    public w5b i;
    public w5b j;
    public w5b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public y2b r;
    public y2b s;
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

    public a6b(k6b k6bVar) {
        this.a = k6bVar;
        k6bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        w5b w5bVar = this.h;
        if (w5bVar != null) {
            w5bVar.a();
        }
        w5b w5bVar2 = this.i;
        if (w5bVar2 != null) {
            w5bVar2.a();
        }
        w5b w5bVar3 = this.j;
        if (w5bVar3 != null) {
            w5bVar3.a();
        }
        w5b w5bVar4 = this.k;
        if (w5bVar4 != null) {
            w5bVar4.a();
        }
        c();
    }

    public final void b() {
        if (!this.o || this.v) {
            return;
        }
        this.v = true;
        bm.g3(new u5b(this, (byte) 1));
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
            ((y5b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}

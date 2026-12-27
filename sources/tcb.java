// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tcb {
    public final ddb a;
    public ycb b;
    public ycb c;
    public ycb d;
    public pcb h;
    public pcb i;
    public pcb j;
    public pcb k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public n9b r;
    public n9b s;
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

    public tcb(ddb ddbVar) {
        this.a = ddbVar;
        ddbVar.c.addOnAttachStateChangeListener(new ke(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        pcb pcbVar = this.h;
        if (pcbVar != null) {
            pcbVar.a();
        }
        pcb pcbVar2 = this.i;
        if (pcbVar2 != null) {
            pcbVar2.a();
        }
        pcb pcbVar3 = this.j;
        if (pcbVar3 != null) {
            pcbVar3.a();
        }
        pcb pcbVar4 = this.k;
        if (pcbVar4 != null) {
            pcbVar4.a();
        }
        c();
    }

    public final void b() {
        if (!this.o || this.v) {
            return;
        }
        this.v = true;
        an.h3(new ncb(this, (byte) 1));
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
            ((rcb) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}

// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class osa {
    public final xsa a;
    public tsa b;
    public tsa c;
    public tsa d;
    public ksa h;
    public ksa i;
    public ksa j;
    public ksa k;
    public kxc l;
    public long m;
    public fra r;
    public fra s;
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

    public osa(xsa xsaVar) {
        this.a = xsaVar;
        xsaVar.c.addOnAttachStateChangeListener(new ie(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        ksa ksaVar = this.h;
        if (ksaVar != null) {
            ksaVar.a();
        }
        ksa ksaVar2 = this.i;
        if (ksaVar2 != null) {
            ksaVar2.a();
        }
        ksa ksaVar3 = this.j;
        if (ksaVar3 != null) {
            ksaVar3.a();
        }
        ksa ksaVar4 = this.k;
        if (ksaVar4 != null) {
            ksaVar4.a();
        }
        c();
    }

    public final void b() {
        if (!this.o || this.v) {
            return;
        }
        this.v = true;
        pm.h3(new isa(this, (byte) 1));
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
            ((msa) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}

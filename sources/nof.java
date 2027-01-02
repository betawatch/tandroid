// default package

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nof implements cnf {
    public final dnf a;
    public final Object b = new Object();
    public final d4b c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final /* synthetic */ oof h;

    public nof(oof oofVar, Context context, bnf bnfVar, nl2 nl2Var, kfi kfiVar, List list, d4b d4bVar, long j, boolean z) {
        this.h = oofVar;
        this.c = d4bVar;
        this.d = z;
        this.e = j;
        dnf a = bnfVar.a(context, nl2Var, this, dp3.a, j, z);
        this.a = a;
        a.i(list);
        a.n(kfiVar);
    }

    @Override // cnf
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (j74 e) {
            this.c.accept(e);
        }
    }

    public final void b() {
        boolean z;
        int i;
        synchronized (this.b) {
            int i2 = this.g;
            if (i2 <= 0 || (i = this.f) >= -1) {
                z = false;
            } else {
                z = true;
                this.f = i + 1;
                this.g = i2 - 1;
            }
        }
        if (z) {
            this.a.l(-3L);
        }
    }

    @Override // cnf
    public final void d(kmf kmfVar) {
        this.c.accept(j74.e(kmfVar));
    }

    @Override // cnf
    public final void h(int i, int i2) {
        pdb pdbVar;
        try {
            pdbVar = this.h.f.a(i, i2);
        } catch (j74 e) {
            this.c.accept(e);
            pdbVar = null;
        }
        this.a.q(pdbVar);
    }

    @Override // cnf
    public final void i(long j, boolean z) {
        if (this.d) {
            return;
        }
        synchronized (this.b) {
            this.g++;
        }
        b();
    }

    @Override // cnf
    public final void m(float f) {
    }
}

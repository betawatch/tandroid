// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class huf implements ouf {
    public final erf a;
    public final yuf b;

    public huf(yuf yufVar, jsf jsfVar, erf erfVar) {
        this.b = yufVar;
        this.a = erfVar;
    }

    @Override // ouf
    public final void a(Object obj) {
        this.b.getClass();
        xuf xufVar = ((qsf) obj).zzc;
        if (xufVar.d) {
            xufVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // ouf
    public final boolean b(qsf qsfVar, qsf qsfVar2) {
        this.b.getClass();
        return qsfVar.zzc.equals(qsfVar2.zzc);
    }

    @Override // ouf
    public final void c(Object obj, ehd ehdVar) {
        lu2.t(obj);
        throw null;
    }

    @Override // ouf
    public final void d(Object obj, Object obj2) {
        puf.o(this.b, obj, obj2);
    }

    @Override // ouf
    public final int e(qsf qsfVar) {
        this.b.getClass();
        xuf xufVar = qsfVar.zzc;
        int i = xufVar.c;
        if (i != -1) {
            return i;
        }
        xufVar.c = 0;
        return 0;
    }

    @Override // ouf
    public final int f(qsf qsfVar) {
        this.b.getClass();
        qsfVar.zzc.getClass();
        return 506991;
    }

    @Override // ouf
    public final boolean g(Object obj) {
        lu2.t(obj);
        throw null;
    }

    @Override // ouf
    public final qsf zzc() {
        erf erfVar = this.a;
        return erfVar instanceof qsf ? (qsf) ((qsf) erfVar).h(4, null) : ((psf) ((qsf) erfVar).h(5, null)).b();
    }
}

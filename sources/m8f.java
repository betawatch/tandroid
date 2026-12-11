// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m8f implements kaf {
    public final dre a;
    public final adf b;
    public final jye c;

    public m8f(adf adfVar, jye jyeVar, dre dreVar) {
        this.b = adfVar;
        jyeVar.getClass();
        this.c = jyeVar;
        this.a = dreVar;
    }

    @Override // kaf
    public final boolean a(Object obj) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override // kaf
    public final void b(Object obj) {
        this.b.getClass();
        ((a1f) obj).zzb.e = false;
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override // kaf
    public final void c(Object obj, byte[] bArr, int i, int i2, kod kodVar) {
        a1f a1fVar = (a1f) obj;
        if (a1fVar.zzb == edf.f) {
            a1fVar.zzb = edf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kaf
    public final void d(Object obj, uj9 uj9Var) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override // kaf
    public final void e(a1f a1fVar, a1f a1fVar2) {
        taf.h(this.b, a1fVar, a1fVar2);
    }

    @Override // kaf
    public final boolean f(a1f a1fVar, a1f a1fVar2) {
        this.b.getClass();
        return a1fVar.zzb.equals(a1fVar2.zzb);
    }

    @Override // kaf
    public final int g(a1f a1fVar) {
        this.b.getClass();
        return a1fVar.zzb.hashCode();
    }

    @Override // kaf
    public final Object zza() {
        return ((w0f) ((a1f) this.a).d(5)).e();
    }

    @Override // kaf
    public final int zzb(Object obj) {
        this.b.getClass();
        edf edfVar = ((a1f) obj).zzb;
        int i = edfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < edfVar.a; i3++) {
            int i4 = edfVar.b[i3] >>> 3;
            i2 += ywe.i(3, (fwe) edfVar.c[i3]) + ywe.s(2, i4) + (ywe.t(8) << 1);
        }
        edfVar.d = i2;
        return i2;
    }
}

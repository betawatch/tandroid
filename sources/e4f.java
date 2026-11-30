// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e4f implements d6f {
    public final wme a;
    public final s8f b;
    public final due c;

    public e4f(s8f s8fVar, due dueVar, wme wmeVar) {
        this.b = s8fVar;
        dueVar.getClass();
        this.c = dueVar;
        this.a = wmeVar;
    }

    @Override // d6f
    public final boolean a(Object obj) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // d6f
    public final void b(Object obj) {
        this.b.getClass();
        ((uwe) obj).zzb.e = false;
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // d6f
    public final void c(Object obj, byte[] bArr, int i, int i2, akd akdVar) {
        uwe uweVar = (uwe) obj;
        if (uweVar.zzb == w8f.f) {
            uweVar.zzb = w8f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // d6f
    public final void d(Object obj, vud vudVar) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // d6f
    public final void e(uwe uweVar, uwe uweVar2) {
        l6f.h(this.b, uweVar, uweVar2);
    }

    @Override // d6f
    public final boolean f(uwe uweVar, uwe uweVar2) {
        this.b.getClass();
        return uweVar.zzb.equals(uweVar2.zzb);
    }

    @Override // d6f
    public final int g(uwe uweVar) {
        this.b.getClass();
        return uweVar.zzb.hashCode();
    }

    @Override // d6f
    public final Object zza() {
        return ((qwe) ((uwe) this.a).d(5)).e();
    }

    @Override // d6f
    public final int zzb(Object obj) {
        this.b.getClass();
        w8f w8fVar = ((uwe) obj).zzb;
        int i = w8fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < w8fVar.a; i3++) {
            int i4 = w8fVar.b[i3] >>> 3;
            i2 += sse.i(3, (yre) w8fVar.c[i3]) + sse.s(2, i4) + (sse.t(8) << 1);
        }
        w8fVar.d = i2;
        return i2;
    }
}

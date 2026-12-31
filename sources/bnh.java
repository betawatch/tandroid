// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bnh implements koh {
    public final e5h a;
    public final ntf b;

    public bnh(ntf ntfVar, e5h e5hVar) {
        ulf ulfVar = nbh.a;
        this.b = ntfVar;
        this.a = e5hVar;
    }

    @Override // koh
    public final void a(Object obj, byte[] bArr, int i, int i2, vp6 vp6Var) {
        ofh ofhVar = (ofh) obj;
        if (ofhVar.zzc == rrh.f) {
            ofhVar.zzc = rrh.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // koh
    public final void b(Object obj, w6b w6bVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // koh
    public final boolean c(ofh ofhVar, ofh ofhVar2) {
        return ofhVar.zzc.equals(ofhVar2.zzc);
    }

    @Override // koh
    public final int d(ofh ofhVar) {
        return ofhVar.zzc.hashCode();
    }

    @Override // koh
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // koh
    public final int f(ofh ofhVar) {
        rrh rrhVar = ofhVar.zzc;
        int i = rrhVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rrhVar.a; i3++) {
            int i4 = rrhVar.b[i3] >>> 3;
            l8h l8hVar = (l8h) rrhVar.c[i3];
            int b = o9h.b(8) << 1;
            int b2 = o9h.b(i4) + o9h.b(16);
            int b3 = o9h.b(24);
            int h = l8hVar.h();
            i2 += b + b2 + emg.d(h, h, b3);
        }
        rrhVar.d = i2;
        return i2;
    }

    @Override // koh
    public final ofh zze() {
        e5h e5hVar = this.a;
        if (e5hVar instanceof ofh) {
            return (ofh) ((ofh) e5hVar).d(4);
        }
        qdh qdhVar = (qdh) ((ofh) e5hVar).d(5);
        boolean m = qdhVar.b.m();
        ofh ofhVar = qdhVar.b;
        if (!m) {
            return ofhVar;
        }
        ofhVar.getClass();
        tnh.c.a(ofhVar.getClass()).zzf(ofhVar);
        ofhVar.j();
        return qdhVar.b;
    }

    @Override // koh
    public final void zzf(Object obj) {
        this.b.getClass();
        rrh rrhVar = ((ofh) obj).zzc;
        if (rrhVar.e) {
            rrhVar.e = false;
        }
        ulf ulfVar = nbh.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // koh
    public final void zzg(Object obj, Object obj2) {
        yoh.o(obj, obj2);
    }
}

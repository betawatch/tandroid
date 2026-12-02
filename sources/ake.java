// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ake implements kle {
    public final b2e a;
    public final kgd b;

    public ake(kgd kgdVar, b2e b2eVar) {
        smd smdVar = l8e.a;
        this.b = kgdVar;
        this.a = b2eVar;
    }

    @Override // kle
    public final void a(Object obj, byte[] bArr, int i, int i2, uo6 uo6Var) {
        mce mceVar = (mce) obj;
        if (mceVar.zzc == roe.f) {
            mceVar.zzc = roe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kle
    public final boolean b(mce mceVar, mce mceVar2) {
        return mceVar.zzc.equals(mceVar2.zzc);
    }

    @Override // kle
    public final void c(Object obj, bc9 bc9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kle
    public final int d(mce mceVar) {
        return mceVar.zzc.hashCode();
    }

    @Override // kle
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kle
    public final int f(mce mceVar) {
        roe roeVar = mceVar.zzc;
        int i = roeVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < roeVar.a; i3++) {
            int i4 = roeVar.b[i3] >>> 3;
            j5e j5eVar = (j5e) roeVar.c[i3];
            int b = m6e.b(8) << 1;
            int b2 = m6e.b(i4) + m6e.b(16);
            int b3 = m6e.b(24);
            int j = j5eVar.j();
            i2 += b + b2 + psb.g(j, j, b3);
        }
        roeVar.d = i2;
        return i2;
    }

    @Override // kle
    public final mce zze() {
        b2e b2eVar = this.a;
        if (b2eVar instanceof mce) {
            return (mce) ((mce) b2eVar).d(4);
        }
        oae oaeVar = (oae) ((mce) b2eVar).d(5);
        boolean m = oaeVar.b.m();
        mce mceVar = oaeVar.b;
        if (!m) {
            return mceVar;
        }
        mceVar.getClass();
        ske.c.a(mceVar.getClass()).zzf(mceVar);
        mceVar.j();
        return oaeVar.b;
    }

    @Override // kle
    public final void zzf(Object obj) {
        this.b.getClass();
        roe roeVar = ((mce) obj).zzc;
        if (roeVar.e) {
            roeVar.e = false;
        }
        smd smdVar = l8e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // kle
    public final void zzg(Object obj, Object obj2) {
        yle.o(obj, obj2);
    }
}

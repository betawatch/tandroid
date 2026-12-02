// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class oae implements Cloneable {
    public final mce a;
    public mce b;

    public oae(mce mceVar) {
        this.a = mceVar;
        if (mceVar.m()) {
            te6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (mce) mceVar.d(4);
    }

    public final mce a() {
        boolean m = this.b.m();
        mce mceVar = this.b;
        if (m) {
            mceVar.getClass();
            ske.c.a(mceVar.getClass()).zzf(mceVar);
            mceVar.j();
            mceVar = this.b;
        }
        mceVar.getClass();
        if (mce.c(mceVar, true)) {
            return mceVar;
        }
        throw new eoe();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        mce mceVar = (mce) this.a.d(4);
        ske.c.a(mceVar.getClass()).zzg(mceVar, this.b);
        this.b = mceVar;
    }

    public final Object clone() {
        oae oaeVar = (oae) this.a.d(5);
        boolean m = this.b.m();
        mce mceVar = this.b;
        if (m) {
            mceVar.getClass();
            ske.c.a(mceVar.getClass()).zzf(mceVar);
            mceVar.j();
            mceVar = this.b;
        }
        oaeVar.b = mceVar;
        return oaeVar;
    }
}

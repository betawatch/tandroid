// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class job extends nob {
    public int d;

    @Override // nob
    public final int a(wob wobVar, pob pobVar, iob iobVar, int i, boolean z) {
        return Math.max(0, this.a - iobVar.a(pobVar, i));
    }

    @Override // nob
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // nob
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // nob
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}

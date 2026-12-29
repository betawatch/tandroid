// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dia implements wy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final et4 d;
    public final et4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ fia h;

    public dia(fia fiaVar, long j) {
        this.h = fiaVar;
        this.a = j;
        boolean z = fiaVar.y || fiaVar.b.contains(1);
        this.b = z;
        boolean z2 = fiaVar.z || fiaVar.b.contains(2);
        this.c = z2;
        wyh.q(z || z2);
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("audio/raw");
        this.d = new et4(dt4Var);
        dt4 dt4Var2 = new dt4();
        dt4Var2.s = xn7.n("audio/raw");
        dt4Var2.O = 44100;
        dt4Var2.M = 2;
        dt4Var2.P = 2;
        this.e = new et4(dt4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[Catch: RuntimeException -> 0x007a, cb4 -> 0x0085, TRY_LEAVE, TryCatch #2 {cb4 -> 0x0085, RuntimeException -> 0x007a, blocks: (B:34:0x0028, B:37:0x0032, B:39:0x003c, B:41:0x0042, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006b), top: B:33:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        wyh.q(z3 || z4);
        fia fiaVar = this.h;
        if (z3) {
            try {
                eia d = fiaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    fia fiaVar2 = d.d;
                    if (fiaVar2.k.decrementAndGet() == 0 && !fiaVar2.j()) {
                        fiaVar2.f.f(new l8a(d, (byte) 16));
                    }
                    this.f = true;
                }
            } catch (cb4 e) {
                fiaVar.a(e);
                return;
            } catch (RuntimeException e2) {
                fiaVar.a(cb4.a(1000, e2));
                return;
            }
        }
        if (z4) {
            if (fiaVar.d(fia.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                fiaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            fiaVar.f.g(new l8a(this, (byte) 15), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // wy
    public final int b(i50 i50Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                i50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            i50Var.a = 99;
            return 2;
        }
        i50Var.a = 50;
        return 2;
    }

    @Override // wy
    public final jv5 e() {
        return lj9.h;
    }

    @Override // wy
    public final void start() {
        long j = this.a;
        fia fiaVar = this.h;
        fiaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        fiaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            fiaVar.g(2, this.d);
        }
        if (z) {
            fiaVar.g(2, fia.B);
        }
        a();
    }

    @Override // wy
    public final void release() {
    }
}

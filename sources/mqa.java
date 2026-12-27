// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mqa implements lz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final cx4 d;
    public final cx4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ oqa h;

    public mqa(oqa oqaVar, long j) {
        this.h = oqaVar;
        this.a = j;
        boolean z = oqaVar.y || oqaVar.b.contains(1);
        this.b = z;
        boolean z2 = oqaVar.z || oqaVar.b.contains(2);
        this.c = z2;
        i4h.q(z || z2);
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("audio/raw");
        this.d = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.s = vt7.n("audio/raw");
        bx4Var2.O = 44100;
        bx4Var2.M = 2;
        bx4Var2.P = 2;
        this.e = new cx4(bx4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, qe4 -> 0x0087, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x007c, qe4 -> 0x0087, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        i4h.q(z3 || z4);
        oqa oqaVar = this.h;
        if (z3) {
            try {
                nqa d = oqaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    oqa oqaVar2 = d.d;
                    if (oqaVar2.k.decrementAndGet() == 0 && !oqaVar2.j()) {
                        oqaVar2.f.f(new yja(d, (byte) 11));
                    }
                    this.f = true;
                }
            } catch (RuntimeException e) {
                oqaVar.a(qe4.a(1000, e));
                return;
            } catch (qe4 e2) {
                oqaVar.a(e2);
                return;
            }
        }
        if (z4) {
            if (oqaVar.d(oqa.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                oqaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            oqaVar.f.g(new yja(this, (byte) 10), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // lz
    public final int b(x50 x50Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                x50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            x50Var.a = 99;
            return 2;
        }
        x50Var.a = 50;
        return 2;
    }

    @Override // lz
    public final x06 e() {
        return yq9.h;
    }

    @Override // lz
    public final void start() {
        long j = this.a;
        oqa oqaVar = this.h;
        oqaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        oqaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            oqaVar.g(2, this.d);
        }
        if (z) {
            oqaVar.g(2, oqa.B);
        }
        a();
    }

    @Override // lz
    public final void release() {
    }
}

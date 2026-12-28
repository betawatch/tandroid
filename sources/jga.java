// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jga implements wy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final dt4 d;
    public final dt4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ lga h;

    public jga(lga lgaVar, long j) {
        this.h = lgaVar;
        this.a = j;
        boolean z = lgaVar.y || lgaVar.b.contains(1);
        this.b = z;
        boolean z2 = lgaVar.z || lgaVar.b.contains(2);
        this.c = z2;
        evh.q(z || z2);
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("audio/raw");
        this.d = new dt4(ct4Var);
        ct4 ct4Var2 = new ct4();
        ct4Var2.s = sm7.n("audio/raw");
        ct4Var2.O = 44100;
        ct4Var2.M = 2;
        ct4Var2.P = 2;
        this.e = new dt4(ct4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, bb4 -> 0x0087, TRY_LEAVE, TryCatch #2 {bb4 -> 0x0087, RuntimeException -> 0x007c, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        evh.q(z3 || z4);
        lga lgaVar = this.h;
        if (z3) {
            try {
                kga d = lgaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    lga lgaVar2 = d.d;
                    if (lgaVar2.k.decrementAndGet() == 0 && !lgaVar2.j()) {
                        lgaVar2.f.f(new i7a(d, (byte) 14));
                    }
                    this.f = true;
                }
            } catch (bb4 e) {
                lgaVar.a(e);
                return;
            } catch (RuntimeException e2) {
                lgaVar.a(bb4.a(1000, e2));
                return;
            }
        }
        if (z4) {
            if (lgaVar.d(lga.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                lgaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            lgaVar.f.g(new i7a(this, (byte) 13), 10L);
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
    public final hv5 e() {
        return th9.h;
    }

    @Override // wy
    public final void start() {
        long j = this.a;
        lga lgaVar = this.h;
        lgaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        lgaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            lgaVar.g(2, this.d);
        }
        if (z) {
            lgaVar.g(2, lga.B);
        }
        a();
    }

    @Override // wy
    public final void release() {
    }
}

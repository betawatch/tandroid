// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class npa implements lz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final bx4 d;
    public final bx4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ ppa h;

    public npa(ppa ppaVar, long j) {
        this.h = ppaVar;
        this.a = j;
        boolean z = ppaVar.y || ppaVar.b.contains(1);
        this.b = z;
        boolean z2 = ppaVar.z || ppaVar.b.contains(2);
        this.c = z2;
        v2h.q(z || z2);
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("audio/raw");
        this.d = new bx4(ax4Var);
        ax4 ax4Var2 = new ax4();
        ax4Var2.s = ht7.n("audio/raw");
        ax4Var2.O = 44100;
        ax4Var2.M = 2;
        ax4Var2.P = 2;
        this.e = new bx4(ax4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, pe4 -> 0x0087, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x007c, pe4 -> 0x0087, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        v2h.q(z3 || z4);
        ppa ppaVar = this.h;
        if (z3) {
            try {
                opa d = ppaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    ppa ppaVar2 = d.d;
                    if (ppaVar2.k.decrementAndGet() == 0 && !ppaVar2.j()) {
                        ppaVar2.f.f(new xia(d, (byte) 11));
                    }
                    this.f = true;
                }
            } catch (RuntimeException e) {
                ppaVar.a(pe4.a(1000, e));
                return;
            } catch (pe4 e2) {
                ppaVar.a(e2);
                return;
            }
        }
        if (z4) {
            if (ppaVar.d(ppa.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ppaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            ppaVar.f.g(new xia(this, (byte) 10), 10L);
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
    public final v06 e() {
        return zp9.h;
    }

    @Override // lz
    public final void start() {
        long j = this.a;
        ppa ppaVar = this.h;
        ppaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        ppaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            ppaVar.g(2, this.d);
        }
        if (z) {
            ppaVar.g(2, ppa.B);
        }
        a();
    }

    @Override // lz
    public final void release() {
    }
}

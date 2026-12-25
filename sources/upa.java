// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class upa implements nz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final gx4 d;
    public final gx4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ wpa h;

    public upa(wpa wpaVar, long j) {
        this.h = wpaVar;
        this.a = j;
        boolean z = wpaVar.y || wpaVar.b.contains(1);
        this.b = z;
        boolean z2 = wpaVar.z || wpaVar.b.contains(2);
        this.c = z2;
        tjf.q(z || z2);
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("audio/raw");
        this.d = new gx4(fx4Var);
        fx4 fx4Var2 = new fx4();
        fx4Var2.s = lt7.n("audio/raw");
        fx4Var2.O = 44100;
        fx4Var2.M = 2;
        fx4Var2.P = 2;
        this.e = new gx4(fx4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, ve4 -> 0x0087, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x007c, ve4 -> 0x0087, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        tjf.q(z3 || z4);
        wpa wpaVar = this.h;
        if (z3) {
            try {
                vpa d = wpaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    wpa wpaVar2 = d.d;
                    if (wpaVar2.k.decrementAndGet() == 0 && !wpaVar2.j()) {
                        wpaVar2.f.f(new kia(d, (byte) 13));
                    }
                    this.f = true;
                }
            } catch (RuntimeException e) {
                wpaVar.a(ve4.a(1000, e));
                return;
            } catch (ve4 e2) {
                wpaVar.a(e2);
                return;
            }
        }
        if (z4) {
            if (wpaVar.d(wpa.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                wpaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            wpaVar.f.g(new kia(this, (byte) 12), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // nz
    public final int b(z50 z50Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                z50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            z50Var.a = 99;
            return 2;
        }
        z50Var.a = 50;
        return 2;
    }

    @Override // nz
    public final b16 e() {
        return eq9.h;
    }

    @Override // nz
    public final void start() {
        long j = this.a;
        wpa wpaVar = this.h;
        wpaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        wpaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            wpaVar.g(2, this.d);
        }
        if (z) {
            wpaVar.g(2, wpa.B);
        }
        a();
    }

    @Override // nz
    public final void release() {
    }
}

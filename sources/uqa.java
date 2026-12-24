// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uqa implements nz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final ix4 d;
    public final ix4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ wqa h;

    public uqa(wqa wqaVar, long j) {
        this.h = wqaVar;
        this.a = j;
        boolean z = wqaVar.y || wqaVar.b.contains(1);
        this.b = z;
        boolean z2 = wqaVar.z || wqaVar.b.contains(2);
        this.c = z2;
        alf.q(z || z2);
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("audio/raw");
        this.d = new ix4(hx4Var);
        hx4 hx4Var2 = new hx4();
        hx4Var2.s = zt7.n("audio/raw");
        hx4Var2.O = 44100;
        hx4Var2.M = 2;
        hx4Var2.P = 2;
        this.e = new ix4(hx4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, xe4 -> 0x0087, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x007c, xe4 -> 0x0087, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        alf.q(z3 || z4);
        wqa wqaVar = this.h;
        if (z3) {
            try {
                vqa d = wqaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    wqa wqaVar2 = d.d;
                    if (wqaVar2.k.decrementAndGet() == 0 && !wqaVar2.j()) {
                        wqaVar2.f.f(new fka(d, (byte) 11));
                    }
                    this.f = true;
                }
            } catch (RuntimeException e) {
                wqaVar.a(xe4.a(1000, e));
                return;
            } catch (xe4 e2) {
                wqaVar.a(e2);
                return;
            }
        }
        if (z4) {
            if (wqaVar.d(wqa.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                wqaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            wqaVar.f.g(new fka(this, (byte) 10), 10L);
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
    public final f16 e() {
        return er9.h;
    }

    @Override // nz
    public final void start() {
        long j = this.a;
        wqa wqaVar = this.h;
        wqaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        wqaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            wqaVar.g(2, this.d);
        }
        if (z) {
            wqaVar.g(2, wqa.B);
        }
        a();
    }

    @Override // nz
    public final void release() {
    }
}

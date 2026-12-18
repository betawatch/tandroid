// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dpa implements ny {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final ew4 d;
    public final ew4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ fpa h;

    public dpa(fpa fpaVar, long j) {
        this.h = fpaVar;
        this.a = j;
        boolean z = fpaVar.y || fpaVar.b.contains(1);
        this.b = z;
        boolean z2 = fpaVar.z || fpaVar.b.contains(2);
        this.c = z2;
        nif.q(z || z2);
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("audio/raw");
        this.d = new ew4(dw4Var);
        dw4 dw4Var2 = new dw4();
        dw4Var2.s = ns7.n("audio/raw");
        dw4Var2.O = 44100;
        dw4Var2.M = 2;
        dw4Var2.P = 2;
        this.e = new ew4(dw4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[Catch: RuntimeException -> 0x007a, td4 -> 0x0085, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x007a, td4 -> 0x0085, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004b, B:17:0x004f, B:19:0x0057, B:21:0x006c), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        nif.q(z3 || z4);
        fpa fpaVar = this.h;
        if (z3) {
            try {
                epa d = fpaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    fpa fpaVar2 = d.d;
                    if (fpaVar2.k.decrementAndGet() == 0 && !fpaVar2.j()) {
                        fpaVar2.f.f(new cla(d, (byte) 7));
                    }
                    this.f = true;
                }
            } catch (RuntimeException e) {
                fpaVar.a(td4.a(1000, e));
                return;
            } catch (td4 e2) {
                fpaVar.a(e2);
                return;
            }
        }
        if (z4) {
            if (fpaVar.d(fpa.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                fpaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            fpaVar.f.g(new cla(this, (byte) 6), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // ny
    public final int b(z40 z40Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                z40Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            z40Var.a = 99;
            return 2;
        }
        z40Var.a = 50;
        return 2;
    }

    @Override // ny
    public final yz5 e() {
        return mp9.h;
    }

    @Override // ny
    public final void start() {
        long j = this.a;
        fpa fpaVar = this.h;
        fpaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        fpaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            fpaVar.g(2, this.d);
        }
        if (z) {
            fpaVar.g(2, fpa.B);
        }
        a();
    }

    @Override // ny
    public final void release() {
    }
}

// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j7a implements ry {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final wo4 d;
    public final wo4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ l7a h;

    public j7a(l7a l7aVar, long j) {
        this.h = l7aVar;
        this.a = j;
        boolean z = l7aVar.y || l7aVar.b.contains(1);
        this.b = z;
        boolean z2 = l7aVar.z || l7aVar.b.contains(2);
        this.c = z2;
        d7i.q(z || z2);
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("audio/raw");
        this.d = new wo4(vo4Var);
        vo4 vo4Var2 = new vo4();
        vo4Var2.s = ch7.n("audio/raw");
        vo4Var2.O = 44100;
        vo4Var2.M = 2;
        vo4Var2.P = 2;
        this.e = new wo4(vo4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, j74 -> 0x0087, TRY_LEAVE, TryCatch #2 {j74 -> 0x0087, RuntimeException -> 0x007c, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        d7i.q(z3 || z4);
        l7a l7aVar = this.h;
        if (z3) {
            try {
                k7a d = l7aVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    l7a l7aVar2 = d.d;
                    if (l7aVar2.k.decrementAndGet() == 0 && !l7aVar2.j()) {
                        l7aVar2.f.f(new j1a(d, (byte) 12));
                    }
                    this.f = true;
                }
            } catch (j74 e) {
                l7aVar.a(e);
                return;
            } catch (RuntimeException e2) {
                l7aVar.a(j74.a(1000, e2));
                return;
            }
        }
        if (z4) {
            if (l7aVar.d(l7a.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                l7aVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            l7aVar.f.g(new j1a(this, (byte) 11), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // ry
    public final int b(c50 c50Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                c50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            c50Var.a = 99;
            return 2;
        }
        c50Var.a = 50;
        return 2;
    }

    @Override // ry
    public final bq5 e() {
        return ia9.h;
    }

    @Override // ry
    public final void start() {
        long j = this.a;
        l7a l7aVar = this.h;
        l7aVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        l7aVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            l7aVar.g(2, this.d);
        }
        if (z) {
            l7aVar.g(2, l7a.B);
        }
        a();
    }

    @Override // ry
    public final void release() {
    }
}

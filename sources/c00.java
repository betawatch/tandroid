// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c00 {
    public final cib a;
    public final Handler b;
    public l74 c;
    public nz d;
    public byte f;
    public f00 h;
    public float g = 1.0f;
    public byte e = 0;

    public c00(Context context, Looper looper, l74 l74Var) {
        this.a = n2f.a(new a00(context, (byte) 0));
        this.c = l74Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        i00.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                l74 l74Var = this.c;
                if (l74Var != null) {
                    l74Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        d00 d00Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                f00 f00Var = this.h;
                if (f00Var == null) {
                    if (f00Var == null) {
                        d00Var = new d00();
                        nz nzVar = nz.i;
                        d00Var.a = b;
                    } else {
                        d00 d00Var2 = new d00();
                        d00Var2.a = f00Var.a;
                        d00Var = d00Var2;
                    }
                    nz nzVar2 = this.d;
                    boolean z2 = nzVar2 != null && nzVar2.a == 1;
                    nzVar2.getClass();
                    this.h = new f00(d00Var.a, new zz(this, b2), this.b, nzVar2, z2, true);
                }
                int i2 = i00.i((AudioManager) this.a.get(), this.h);
                if (i2 == 1 || i2 == 2) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (b3 == 1) {
                return -1;
            }
            if (b3 == 3) {
                return 0;
            }
        }
        return 1;
    }
}

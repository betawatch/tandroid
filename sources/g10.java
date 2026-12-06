// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g10 {
    public final dnb a;
    public final Handler b;
    public h94 c;
    public t00 d;
    public byte f;
    public j10 h;
    public float g = 1.0f;
    public byte e = 0;

    public g10(Context context, Looper looper, h94 h94Var) {
        this.a = g8f.a(new e10(context, (byte) 0));
        this.c = h94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        m10.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                h94 h94Var = this.c;
                if (h94Var != null) {
                    h94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        h10 h10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                j10 j10Var = this.h;
                if (j10Var == null) {
                    if (j10Var == null) {
                        h10Var = new h10();
                        t00 t00Var = t00.i;
                        h10Var.a = b;
                    } else {
                        h10 h10Var2 = new h10();
                        h10Var2.a = j10Var.a;
                        h10Var = h10Var2;
                    }
                    t00 t00Var2 = this.d;
                    boolean z2 = t00Var2 != null && t00Var2.a == 1;
                    t00Var2.getClass();
                    this.h = new j10(h10Var.a, new d10(this, b2), this.b, t00Var2, z2, true);
                }
                int i2 = m10.i((AudioManager) this.a.get(), this.h);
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

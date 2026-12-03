// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class a10 {
    public final hlb a;
    public final Handler b;
    public d94 c;
    public n00 d;
    public byte f;
    public d10 h;
    public float g = 1.0f;
    public byte e = 0;

    public a10(Context context, Looper looper, d94 d94Var) {
        this.a = i6f.a(new y00(context, (byte) 0));
        this.c = d94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        g10.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                d94 d94Var = this.c;
                if (d94Var != null) {
                    d94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        b10 b10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                d10 d10Var = this.h;
                if (d10Var == null) {
                    if (d10Var == null) {
                        b10Var = new b10();
                        n00 n00Var = n00.i;
                        b10Var.a = b;
                    } else {
                        b10 b10Var2 = new b10();
                        b10Var2.a = d10Var.a;
                        b10Var = b10Var2;
                    }
                    n00 n00Var2 = this.d;
                    boolean z2 = n00Var2 != null && n00Var2.a == 1;
                    n00Var2.getClass();
                    this.h = new d10(b10Var.a, new x00(this, b2), this.b, n00Var2, z2, true);
                }
                int i2 = g10.i((AudioManager) this.a.get(), this.h);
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

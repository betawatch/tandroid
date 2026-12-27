// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n20 {
    public final ozb a;
    public final Handler b;
    public de4 c;
    public c20 d;
    public byte f;
    public q20 h;
    public float g = 1.0f;
    public byte e = 0;

    public n20(Context context, Looper looper, de4 de4Var) {
        this.a = q7h.a(new m20(context, (byte) 0));
        this.c = de4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        z20.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                de4 de4Var = this.c;
                if (de4Var != null) {
                    de4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        o20 o20Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                q20 q20Var = this.h;
                if (q20Var == null) {
                    if (q20Var == null) {
                        o20Var = new o20();
                        c20 c20Var = c20.i;
                        o20Var.a = b;
                    } else {
                        o20 o20Var2 = new o20();
                        o20Var2.a = q20Var.a;
                        o20Var = o20Var2;
                    }
                    c20 c20Var2 = this.d;
                    boolean z2 = c20Var2 != null && c20Var2.a == 1;
                    c20Var2.getClass();
                    this.h = new q20(o20Var.a, new l20(this, b2), this.b, c20Var2, z2, true);
                }
                int i2 = z20.i((AudioManager) this.a.get(), this.h);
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

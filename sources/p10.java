// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p10 {
    public final sxb a;
    public final Handler b;
    public fd4 c;
    public e10 d;
    public byte f;
    public s10 h;
    public float g = 1.0f;
    public byte e = 0;

    public p10(Context context, Looper looper, fd4 fd4Var) {
        this.a = rlf.a(new o10(context, (byte) 0));
        this.c = fd4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        a20.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                fd4 fd4Var = this.c;
                if (fd4Var != null) {
                    fd4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        q10 q10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                s10 s10Var = this.h;
                if (s10Var == null) {
                    if (s10Var == null) {
                        q10Var = new q10();
                        e10 e10Var = e10.i;
                        q10Var.a = b;
                    } else {
                        q10 q10Var2 = new q10();
                        q10Var2.a = s10Var.a;
                        q10Var = q10Var2;
                    }
                    e10 e10Var2 = this.d;
                    boolean z2 = e10Var2 != null && e10Var2.a == 1;
                    e10Var2.getClass();
                    this.h = new s10(q10Var.a, new n10(this, b2), this.b, e10Var2, z2, true);
                }
                int i2 = a20.i((AudioManager) this.a.get(), this.h);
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

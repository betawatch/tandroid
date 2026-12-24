// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p20 {
    public final vzb a;
    public final Handler b;
    public ke4 c;
    public e20 d;
    public byte f;
    public s20 h;
    public float g = 1.0f;
    public byte e = 0;

    public p20(Context context, Looper looper, ke4 ke4Var) {
        this.a = eof.a(new o20(context, (byte) 0));
        this.c = ke4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        b30.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                ke4 ke4Var = this.c;
                if (ke4Var != null) {
                    ke4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        q20 q20Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                s20 s20Var = this.h;
                if (s20Var == null) {
                    if (s20Var == null) {
                        q20Var = new q20();
                        e20 e20Var = e20.i;
                        q20Var.a = b;
                    } else {
                        q20 q20Var2 = new q20();
                        q20Var2.a = s20Var.a;
                        q20Var = q20Var2;
                    }
                    e20 e20Var2 = this.d;
                    boolean z2 = e20Var2 != null && e20Var2.a == 1;
                    e20Var2.getClass();
                    this.h = new s20(q20Var.a, new n20(this, b2), this.b, e20Var2, z2, true);
                }
                int i2 = b30.i((AudioManager) this.a.get(), this.h);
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

// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t10 {
    public final nib a;
    public final Handler b;
    public o84 c;
    public i10 d;
    public byte f;
    public w10 h;
    public float g = 1.0f;
    public byte e = 0;

    public t10(Context context, Looper looper, o84 o84Var) {
        this.a = cbi.a(new s10(context, (byte) 0));
        this.c = o84Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        f20.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                o84 o84Var = this.c;
                if (o84Var != null) {
                    o84Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        u10 u10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                w10 w10Var = this.h;
                if (w10Var == null) {
                    if (w10Var == null) {
                        u10Var = new u10();
                        i10 i10Var = i10.i;
                        u10Var.a = b;
                    } else {
                        u10 u10Var2 = new u10();
                        u10Var2.a = w10Var.a;
                        u10Var = u10Var2;
                    }
                    i10 i10Var2 = this.d;
                    boolean z2 = i10Var2 != null && i10Var2.a == 1;
                    i10Var2.getClass();
                    this.h = new w10(u10Var.a, new r10(this, b2), this.b, i10Var2, z2, true);
                }
                int i2 = f20.i((AudioManager) this.a.get(), this.h);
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

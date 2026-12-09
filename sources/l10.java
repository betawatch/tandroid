// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l10 {
    public final znb a;
    public final Handler b;
    public l94 c;
    public y00 d;
    public byte f;
    public o10 h;
    public float g = 1.0f;
    public byte e = 0;

    public l10(Context context, Looper looper, l94 l94Var) {
        this.a = b9f.a(new j10(context, (byte) 0));
        this.c = l94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        r10.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                l94 l94Var = this.c;
                if (l94Var != null) {
                    l94Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        m10 m10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                o10 o10Var = this.h;
                if (o10Var == null) {
                    if (o10Var == null) {
                        m10Var = new m10();
                        y00 y00Var = y00.i;
                        m10Var.a = b;
                    } else {
                        m10 m10Var2 = new m10();
                        m10Var2.a = o10Var.a;
                        m10Var = m10Var2;
                    }
                    y00 y00Var2 = this.d;
                    boolean z2 = y00Var2 != null && y00Var2.a == 1;
                    y00Var2.getClass();
                    this.h = new o10(m10Var.a, new i10(this, b2), this.b, y00Var2, z2, true);
                }
                int i2 = r10.i((AudioManager) this.a.get(), this.h);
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

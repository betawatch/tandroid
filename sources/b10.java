// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b10 {
    public final vmb a;
    public final Handler b;
    public d94 c;
    public o00 d;
    public byte f;
    public e10 h;
    public float g = 1.0f;
    public byte e = 0;

    public b10(Context context, Looper looper, d94 d94Var) {
        this.a = b8f.a(new z00(context, (byte) 0));
        this.c = d94Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        h10.a((AudioManager) this.a.get(), this.h);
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
        c10 c10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                e10 e10Var = this.h;
                if (e10Var == null) {
                    if (e10Var == null) {
                        c10Var = new c10();
                        o00 o00Var = o00.i;
                        c10Var.a = b;
                    } else {
                        c10 c10Var2 = new c10();
                        c10Var2.a = e10Var.a;
                        c10Var = c10Var2;
                    }
                    o00 o00Var2 = this.d;
                    boolean z2 = o00Var2 != null && o00Var2.a == 1;
                    o00Var2.getClass();
                    this.h = new e10(c10Var.a, new y00(this, b2), this.b, o00Var2, z2, true);
                }
                int i2 = h10.i((AudioManager) this.a.get(), this.h);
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

// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n00 {
    public final okb a;
    public final Handler b;
    public j84 c;
    public a00 d;
    public byte f;
    public q00 h;
    public float g = 1.0f;
    public byte e = 0;

    public n00(Context context, Looper looper, j84 j84Var) {
        this.a = j5f.a(new l00(context, (byte) 0));
        this.c = j84Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        t00.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                j84 j84Var = this.c;
                if (j84Var != null) {
                    j84Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        o00 o00Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                q00 q00Var = this.h;
                if (q00Var == null) {
                    if (q00Var == null) {
                        o00Var = new o00();
                        a00 a00Var = a00.i;
                        o00Var.a = b;
                    } else {
                        o00 o00Var2 = new o00();
                        o00Var2.a = q00Var.a;
                        o00Var = o00Var2;
                    }
                    a00 a00Var2 = this.d;
                    boolean z2 = a00Var2 != null && a00Var2.a == 1;
                    a00Var2.getClass();
                    this.h = new q00(o00Var.a, new k00(this, b2), this.b, a00Var2, z2, true);
                }
                int i2 = t00.i((AudioManager) this.a.get(), this.h);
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

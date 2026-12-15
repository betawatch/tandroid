// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k10 {
    public final rpb a;
    public final Handler b;
    public ba4 c;
    public y00 d;
    public byte f;
    public n10 h;
    public float g = 1.0f;
    public byte e = 0;

    public k10(Context context, Looper looper, ba4 ba4Var) {
        this.a = zaf.a(new j10(context, (byte) 0));
        this.c = ba4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        q10.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                ba4 ba4Var = this.c;
                if (ba4Var != null) {
                    ba4Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        l10 l10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                n10 n10Var = this.h;
                if (n10Var == null) {
                    if (n10Var == null) {
                        l10Var = new l10();
                        y00 y00Var = y00.i;
                        l10Var.a = b;
                    } else {
                        l10 l10Var2 = new l10();
                        l10Var2.a = n10Var.a;
                        l10Var = l10Var2;
                    }
                    y00 y00Var2 = this.d;
                    boolean z2 = y00Var2 != null && y00Var2.a == 1;
                    y00Var2.getClass();
                    this.h = new n10(l10Var.a, new i10(this, b2), this.b, y00Var2, z2, true);
                }
                int i2 = q10.i((AudioManager) this.a.get(), this.h);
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

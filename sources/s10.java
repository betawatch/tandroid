// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s10 {
    public final fdb a;
    public final Handler b;
    public w64 c;
    public h10 d;
    public byte f;
    public v10 h;
    public float g = 1.0f;
    public byte e = 0;

    public s10(Context context, Looper looper, w64 w64Var) {
        this.a = wbi.a(new r10(context, (byte) 0));
        this.c = w64Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        e20.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                w64 w64Var = this.c;
                if (w64Var != null) {
                    w64Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        t10 t10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                v10 v10Var = this.h;
                if (v10Var == null) {
                    if (v10Var == null) {
                        t10Var = new t10();
                        h10 h10Var = h10.i;
                        t10Var.a = b;
                    } else {
                        t10 t10Var2 = new t10();
                        t10Var2.a = v10Var.a;
                        t10Var = t10Var2;
                    }
                    h10 h10Var2 = this.d;
                    boolean z2 = h10Var2 != null && h10Var2.a == 1;
                    h10Var2.getClass();
                    this.h = new v10(t10Var.a, new q10(this, b2), this.b, h10Var2, z2, true);
                }
                int i2 = e20.i((AudioManager) this.a.get(), this.h);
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

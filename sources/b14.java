// default package

import android.media.VolumeProvider;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b14 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public b14(xo3 xo3Var, int i, int i2, int i3, String str) {
        this.f = xo3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        dm7 dm7Var = (dm7) ((dm7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (dm7Var != null) {
                this.e = dm7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                dm7 dm7Var2 = (dm7) this.e;
                if (dm7Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = dm7Var2;
                        c();
                    } else if (d()) {
                        this.f = (dm7) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (dm7Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = dm7Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        b14 b14Var;
        if (((VolumeProvider) this.e) != null) {
            b14Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            b14Var = this;
            b14Var.e = new axc(b14Var, this.a, this.b, this.c, (String) this.d);
        } else {
            b14Var = this;
            b14Var.e = new bxc(b14Var, b14Var.a, b14Var.b, b14Var.c);
        }
        return (VolumeProvider) b14Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (dm7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        am7 b = ((dm7) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public b14(dm7 dm7Var) {
        this.a = (byte) 1;
        this.d = dm7Var;
        this.e = dm7Var;
    }
}

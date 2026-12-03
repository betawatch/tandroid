// default package

import android.media.VolumeProvider;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r04 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public r04(no3 no3Var, int i, int i2, int i3, String str) {
        this.f = no3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        fk7 fk7Var = (fk7) ((fk7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (fk7Var != null) {
                this.e = fk7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                fk7 fk7Var2 = (fk7) this.e;
                if (fk7Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = fk7Var2;
                        c();
                    } else if (d()) {
                        this.f = (fk7) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (fk7Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = fk7Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        r04 r04Var;
        if (((VolumeProvider) this.e) != null) {
            r04Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            r04Var = this;
            r04Var.e = new juc(r04Var, this.a, this.b, this.c, (String) this.d);
        } else {
            r04Var = this;
            r04Var.e = new kuc(r04Var, r04Var.a, r04Var.b, r04Var.c);
        }
        return (VolumeProvider) r04Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (fk7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        ck7 b = ((fk7) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public r04(fk7 fk7Var) {
        this.a = (byte) 1;
        this.d = fk7Var;
        this.e = fk7Var;
    }
}

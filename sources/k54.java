// default package

import android.media.VolumeProvider;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k54 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public k54(s63 s63Var, int i, int i2, int i3, String str) {
        this.f = s63Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        et7 et7Var = (et7) ((et7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (et7Var != null) {
                this.e = et7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                et7 et7Var2 = (et7) this.e;
                if (et7Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = et7Var2;
                        c();
                    } else if (d()) {
                        this.f = (et7) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (et7Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = et7Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        k54 k54Var;
        if (((VolumeProvider) this.e) != null) {
            k54Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            k54Var = this;
            k54Var.e = new lte(k54Var, this.a, this.b, this.c, (String) this.d);
        } else {
            k54Var = this;
            k54Var.e = new mte(k54Var, k54Var.a, k54Var.b, k54Var.c);
        }
        return (VolumeProvider) k54Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (et7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        bt7 b = ((et7) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public k54(et7 et7Var) {
        this.a = (byte) 1;
        this.d = et7Var;
        this.e = et7Var;
    }
}

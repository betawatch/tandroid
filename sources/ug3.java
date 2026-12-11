// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ug3 {
    public final byte a;
    public String b;
    public final ArrayList c;
    public final boolean[] d;
    public boolean[] e;
    public boolean f;
    public final int g;
    public int h;
    public int i;
    public final /* synthetic */ vg3 j;

    /* JADX WARN: Multi-variable type inference failed */
    public ug3(vg3 vg3Var, int i, ArrayList arrayList) {
        this.j = vg3Var;
        this.a = i;
        int size = arrayList.size();
        this.g = size;
        this.i = 0;
        if (size > 0) {
            this.c = arrayList;
            this.d = new boolean[size];
            this.f = true;
            i();
        }
    }

    public final boolean a() {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (!this.d[i] || ((zArr = this.e) != null && !zArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void b(alc alcVar) {
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            if (zArr == null || zArr[i]) {
                alcVar.b(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final void c(alc alcVar) {
        boolean[] zArr;
        for (int i = 0; i < this.g; i++) {
            if (this.d[i] && ((zArr = this.e) == null || zArr[i])) {
                alcVar.b(i, (TLObject) this.c.get(i));
            }
        }
    }

    public final boolean d() {
        return (this.e != null ? this.h : this.g) > 1;
    }

    public final boolean e() {
        return (this.e != null ? this.h : this.g) > 0;
    }

    public final void f() {
        boolean[] zArr;
        boolean[] zArr2;
        boolean z = false;
        int i = 0;
        while (true) {
            int i2 = this.g;
            zArr = this.d;
            if (i >= i2) {
                break;
            }
            if (!zArr[i] || ((zArr2 = this.e) != null && !zArr2[i])) {
                i++;
            }
        }
        z = true;
        Arrays.fill(zArr, !z);
        h();
        this.j.O1.O(true);
    }

    public final void g(int i) {
        boolean[] zArr = this.e;
        if (zArr == null || zArr[i]) {
            boolean[] zArr2 = this.d;
            boolean z = zArr2[i];
            zArr2[i] = !z;
            int i2 = this.i;
            if (z) {
                this.i = i2 - 1;
            } else {
                this.i = i2 + 1;
            }
            this.j.O1.O(true);
        }
    }

    public final void h() {
        this.i = 0;
        this.h = 0;
        for (int i = 0; i < this.g; i++) {
            boolean[] zArr = this.e;
            boolean[] zArr2 = this.d;
            if (zArr == null) {
                if (zArr2[i]) {
                    this.i++;
                }
            } else if (zArr[i]) {
                this.h++;
                if (zArr2[i]) {
                    this.i++;
                }
            }
        }
    }

    public final void i() {
        TLObject tLObject;
        int i = this.g;
        if (i != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                boolean[] zArr = this.e;
                if (zArr == null || zArr[i2]) {
                    tLObject = (TLObject) this.c.get(i2);
                    break;
                }
            }
            tLObject = null;
            String l = tLObject instanceof TLRPC.User ? rjc.l((TLRPC.User) tLObject) : px2.o(tLObject);
            byte b = this.a;
            if (b == 0) {
                this.b = jh6.M0(2131751461, null);
                return;
            }
            if (b == 1) {
                this.b = d() ? jh6.M0(2131751541, null) : jh6.a0(null, null, 2131751546, l);
                return;
            }
            if (b == 3) {
                this.b = d() ? jh6.M0(2131751536, null) : jh6.a0(null, null, 2131751537, l);
            } else if (b == 2) {
                if (this.j.X1) {
                    this.b = d() ? jh6.M0(2131751459, null) : jh6.a0(null, null, 2131751460, l);
                } else {
                    this.b = d() ? jh6.M0(2131751526, null) : jh6.a0(null, null, 2131751527, l);
                }
            }
        }
    }
}

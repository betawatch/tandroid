// default package

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fpd {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public fpd(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(g95 g95Var, int i, int i2) {
        int i3;
        g95 g95Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        v2h.q(arrayDeque.isEmpty());
        v2h.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                qkf.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                qkf.d();
                i3 = iArr[0];
                qkf.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                qkf.d();
                g95Var2 = g95Var;
            } else {
                qkf.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                qkf.d();
                i3 = iArr2[0];
                qkf.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                qkf.d();
                g95Var2 = g95Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(g95Var2.u(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            h76 h76Var = (h76) e;
            if (!h76Var.hasNext()) {
                this.a.clear();
                this.b.clear();
                return;
            }
            ((n95) h76Var.next()).a();
        }
    }

    public final void c(g95 g95Var, int i, int i2) {
        if (!((h76) e()).hasNext()) {
            a(g95Var, i, i2);
            return;
        }
        n95 n95Var = (n95) ((h76) e()).next();
        if (n95Var.c == i && n95Var.d == i2) {
            return;
        }
        b();
        a(g95Var, i, i2);
    }

    public final int d() {
        return !((h76) e()).hasNext() ? this.c : this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new vv4(iterableArr).iterator();
    }

    public final n95 f() {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            ujd.b("Textures are all in use. Please release in-use textures before calling useTexture.");
            return null;
        }
        n95 n95Var = (n95) arrayDeque.remove();
        this.b.add(n95Var);
        return n95Var;
    }
}

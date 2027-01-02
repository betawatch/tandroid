// default package

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eue {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public eue(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(q05 q05Var, int i, int i2) {
        int i3;
        q05 q05Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        d7i.q(arrayDeque.isEmpty());
        d7i.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                kng.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                kng.d();
                i3 = iArr[0];
                kng.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                kng.d();
                q05Var2 = q05Var;
            } else {
                kng.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                kng.d();
                i3 = iArr2[0];
                kng.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                kng.d();
                q05Var2 = q05Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(q05Var2.v(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            ew5 ew5Var = (ew5) e;
            if (!ew5Var.hasNext()) {
                this.a.clear();
                this.b.clear();
                return;
            }
            ((x05) ew5Var.next()).a();
        }
    }

    public final void c(q05 q05Var, int i, int i2) {
        if (!((ew5) e()).hasNext()) {
            a(q05Var, i, i2);
            return;
        }
        x05 x05Var = (x05) ((ew5) e()).next();
        if (x05Var.c == i && x05Var.d == i2) {
            return;
        }
        b();
        a(q05Var, i, i2);
    }

    public final int d() {
        return !((ew5) e()).hasNext() ? this.c : this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        sn4 sn4Var = new sn4(iterableArr.length, iterableArr);
        ew5 ew5Var = new ew5();
        ew5Var.b = dw5.e;
        ew5Var.c = sn4Var;
        return ew5Var;
    }

    public final x05 f() {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            fce.b("Textures are all in use. Please release in-use textures before calling useTexture.");
            return null;
        }
        x05 x05Var = (x05) arrayDeque.remove();
        this.b.add(x05Var);
        return x05Var;
    }
}

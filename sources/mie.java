// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mie extends nie {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    /* JADX WARN: Multi-variable type inference failed */
    public mie(mie mieVar, pu puVar) {
        kie kieVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = mieVar.c;
        this.d = mieVar.d;
        this.e = mieVar.e;
        this.f = mieVar.f;
        this.g = mieVar.g;
        this.h = mieVar.h;
        this.i = mieVar.i;
        String str = mieVar.k;
        this.k = str;
        if (str != null) {
            puVar.put(str, this);
        }
        matrix.set(mieVar.j);
        ArrayList arrayList = mieVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof mie) {
                this.b.add(new mie((mie) obj, puVar));
            } else {
                if (obj instanceof lie) {
                    lie lieVar = (lie) obj;
                    lie lieVar2 = new lie(lieVar);
                    lieVar2.e = 0.0f;
                    lieVar2.g = 1.0f;
                    lieVar2.h = 1.0f;
                    lieVar2.i = 0.0f;
                    lieVar2.j = 1.0f;
                    lieVar2.k = 0.0f;
                    lieVar2.l = Paint.Cap.BUTT;
                    lieVar2.m = Paint.Join.MITER;
                    lieVar2.n = 4.0f;
                    lieVar2.d = lieVar.d;
                    lieVar2.e = lieVar.e;
                    lieVar2.g = lieVar.g;
                    lieVar2.f = lieVar.f;
                    lieVar2.c = lieVar.c;
                    lieVar2.h = lieVar.h;
                    lieVar2.i = lieVar.i;
                    lieVar2.j = lieVar.j;
                    lieVar2.k = lieVar.k;
                    lieVar2.l = lieVar.l;
                    lieVar2.m = lieVar.m;
                    lieVar2.n = lieVar.n;
                    kieVar = lieVar2;
                } else {
                    if (!(obj instanceof kie)) {
                        dld.b("Unknown object in the tree!");
                        throw null;
                    }
                    kieVar = new kie((kie) obj);
                }
                this.b.add(kieVar);
                Object obj2 = kieVar.b;
                if (obj2 != null) {
                    puVar.put(obj2, kieVar);
                }
            }
        }
    }

    @Override // nie
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((nie) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // nie
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((nie) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public mie() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
